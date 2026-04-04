package dijon.jamieGamies.eye;

import com.destroystokyo.paper.ParticleBuilder;
import dijon.jamieGamies.egg.EggManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;
import org.joml.Quaternionf;

public class EyeRunnable extends BukkitRunnable {

    ItemDisplay eyePupilDisplay;
    ItemDisplay eyeLidDisplay;
    TextDisplay textDisplay;
    TextDisplay pitchDisplay;
    private Quaternionf currentPupilRotation = new Quaternionf();
    private Quaternionf currentLidRotation = new Quaternionf();
    private static final double MAX_DETECTION_RANGE = 30.0;
    private static final Quaternionf NEUTRAL_ROTATION = new Quaternionf();

    private double fairyTick = 0;
    private double fairyRadius = 4;

    public boolean timmyOn = true;

    public EyeRunnable(ItemDisplay eyePupilDisplay, ItemDisplay eyeLidDisplay, TextDisplay textDisplay, TextDisplay pitchDisplay){
        this.eyePupilDisplay = eyePupilDisplay;
        this.eyeLidDisplay = eyeLidDisplay;
        this.textDisplay = textDisplay;
        this.pitchDisplay = pitchDisplay;
    }

    public void toggle() {
        timmyOn = !timmyOn;
        eyePupilDisplay.setVisibleByDefault(timmyOn);
        eyeLidDisplay.setVisibleByDefault(timmyOn);
        if(timmyOn){
            for(Player player : Bukkit.getOnlinePlayers()){
                player.playSound(player, Sound.BLOCK_CREAKING_HEART_SPAWN, 1, 0.5f);
                player.playSound(player, Sound.ENTITY_WARDEN_EMERGE, 1, 0.75f);
                player.playSound(player, Sound.BLOCK_END_PORTAL_SPAWN, 1, 0.2F);
            }
        }else{
            for(Player player : Bukkit.getOnlinePlayers()){
                player.playSound(player, Sound.BLOCK_CREAKING_HEART_SPAWN, 1, 1.3f);
                player.playSound(player, Sound.ENTITY_WARDEN_DIG, 1, 1.5f);
            }
        }
    }

    @Override
    public void run() {
        if(!timmyOn) return;
        transform(eyePupilDisplay, 0.2f, currentPupilRotation);
        transform(eyeLidDisplay, 0.1f, currentLidRotation);
        particles();
        arrowChecker();
    }

    private void arrowChecker() {

        for(Projectile arrow : eyePupilDisplay.getLocation().getNearbyEntitiesByType(Projectile.class, 6, 6, 6)){
            arrow.setVelocity(arrow.getVelocity().multiply(-1));
        }

    }

    private void transform(ItemDisplay eyeDisplay, float lerp, Quaternionf currentRotation){
        eyeDisplay.setInterpolationDelay(0);
        eyeDisplay.setInterpolationDuration(1);

        Player nearestPlayer = EggManager.getEggHolder();

        Transformation transformation = eyeDisplay.getTransformation();
        Quaternionf targetRotation;

        if (nearestPlayer != null) {
            Location displayLoc = eyeDisplay.getLocation();
            Location playerLoc = nearestPlayer.getEyeLocation();

            Vector direction = playerLoc.toVector().subtract(displayLoc.toVector()).normalize();

            double yaw = -Math.atan2(direction.getZ(), direction.getX());
            double pitch = Math.asin(-direction.getY());

            setUpText("Yaw: " + String.format("%.2f", rotateBy90(Math.toDegrees(-yaw))));
            setBottomText("Pitch: " + String.format("%.2f", rotateBy90(Math.toDegrees(pitch)) + 90));
            setColor(Color.fromRGB(0x5D3FD3));

            targetRotation = new Quaternionf()
                    .rotationY((float) (yaw + Math.PI / 2))
                    .rotateX((float) (pitch));
        } else {
            targetRotation = new Quaternionf(NEUTRAL_ROTATION);
            setUpText("");
            setBottomText("");
            setColor(Color.fromRGB(0xffffff));
        }

        currentRotation.slerp(targetRotation, lerp);

        Transformation newTransformation = new Transformation(
                transformation.getTranslation(),
                new Quaternionf(currentRotation),
                transformation.getScale(),
                transformation.getRightRotation()
        );

        eyeDisplay.setTransformation(newTransformation);
    }

    private void setColor(Color color) {
        ItemStack itemStack = eyePupilDisplay.getItemStack();
        LeatherArmorMeta meta = (LeatherArmorMeta) itemStack.getItemMeta();
        meta.setColor(color);
        itemStack.setItemMeta(meta);
        eyePupilDisplay.setItemStack(itemStack);
    }

    private void particles(){

        new ParticleBuilder(Particle.DUST_COLOR_TRANSITION)
                .colorTransition(Color.BLACK, Color.fromRGB(0x111111), 4)
                .location(eyeLidDisplay.getLocation())
                .offset(1, 1, 1)
                .count(50)
                .extra(1)
                .spawn();

        spawnFairyParticles(eyeLidDisplay.getLocation());

    }

    private void setUpText(String string){
        textDisplay.text(Component.text(string).color(TextColor.color(188, 87, 255)));
    }

    private void setBottomText(String string){
        pitchDisplay.text(Component.text(string).color(TextColor.color(188, 87, 255)));
    }

    private void spawnFairyParticles(Location center) {
        fairyTick += 0.15;

        World world = center.getWorld();
        if (world == null) return;

        double theta = fairyTick * 1.0;
        double phi = (Math.PI / 2) + Math.sin(fairyTick * 0.37) * 0.9;

        double x = fairyRadius * Math.sin(phi) * Math.cos(theta);
        double y = fairyRadius * Math.cos(phi);
        double z = fairyRadius * Math.sin(phi) * Math.sin(theta);

        Location particleLoc = center.clone().add(x, y, z);
        Particle.DustOptions dust = new Particle.DustOptions(Color.fromRGB(74, 253, 233), 2f);
        world.spawnParticle(Particle.DUST, particleLoc, 1, 0, 0, 0, 0, dust);

        double thetaT = (fairyTick - 0.15) * 1.0;
        double phiT = (Math.PI / 2) + Math.sin((fairyTick - 0.15) * 0.37) * 0.9;

        double trailX = fairyRadius * Math.sin(phiT) * Math.cos(thetaT);
        double trailY = fairyRadius * Math.cos(phiT);
        double trailZ = fairyRadius * Math.sin(phiT) * Math.sin(thetaT);

        Location trailLoc = center.clone().add(trailX, trailY, trailZ);
        Particle.DustOptions trailDust = new Particle.DustOptions(Color.fromRGB(104, 253, 193), 1f);
        world.spawnParticle(Particle.DUST, trailLoc, 1, 0, 0, 0, 0, trailDust);
    }

    private double rotateBy90(double angle) {
        double rotated = angle - 90;

        if (rotated > 180) {
            rotated -= 360;
        } else if (rotated < -180) {
            rotated += 360;
        }

        return rotated;
    }
}