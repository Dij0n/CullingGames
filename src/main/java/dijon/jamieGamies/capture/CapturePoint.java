package dijon.jamieGamies.capture;

import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.data.team.CTeam;
import dijon.jamieGamies.data.team.TeamManager;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

import java.util.*;

public class CapturePoint {

    public static final double CAPTURE_RATE_PER_TICK   = 1.0 / (20 * 30);
    public static final double DECAY_RATE_PER_TICK     = 1.0 / (20 * 30);

    public static final int    POINTS_PER_INTERVAL     = 10;
    public static final long   POINTS_INTERVAL_TICKS   = 20L * 60;

    public static final long   BLOCK_DECAY_TICKS        = 20L * 30;

    public static final double PARTICLE_RADIUS          = 3.5;
    public static final int    PARTICLE_COUNT           = 12;
    public static final double PARTICLE_HEIGHT_OFFSET   = 1.5;

    private final Location center;
    private final BoundingBox boundingBox;
    private final BoundingBox protectedBoundingBox;
    private final HashMap<CTeam, Double> capturePercentages = new HashMap<>();

    private CTeam owningTeam = null;

    private boolean enabled = true;

    private final Map<Location, Long> decayBlocks = new LinkedHashMap<>();
    private final Set<Location> originalBlockLocations = new HashSet<>();

    private long ticksSinceLastPoints = 0;

    private final ProgressDisplay progressDisplay;

    public CapturePoint(Location center, double halfWidth, double halfDepth) {
        this.center = center.clone();

        Vector min = new Vector(center.getX() - halfWidth, center.getY() - 1, center.getZ() - halfDepth);
        Vector max = new Vector(center.getX() + halfWidth, center.getY() + 2, center.getZ() + halfDepth);
        this.boundingBox = new BoundingBox(min.getX(), min.getY(), min.getZ(), max.getX(), max.getY(), max.getZ());
        this.protectedBoundingBox = new BoundingBox(min.getX() - 11, min.getY() - 50, min.getZ() - 11, max.getX() + 11, max.getY() + 50, max.getZ() + 11);

        capturePercentages.put(TeamManager.GREEN_TEAM,  0.0);
        capturePercentages.put(TeamManager.RED_TEAM,    0.0);
        capturePercentages.put(TeamManager.YELLOW_TEAM, 0.0);

        recordOriginalBlocks();

        progressDisplay = new ProgressDisplay(this.center.clone().add(0, 5, 0), 18, TextColor.color(0xffffff));
    }

    public void tick() {
        if (!enabled) return;

        Set<Player> playersOnPoint = getPlayersOnPoint();

        Map<CTeam, Boolean> teamPresent = new HashMap<>();
        for (CTeam team : capturePercentages.keySet()) {
            teamPresent.put(team, false);
        }
        for (Player player : playersOnPoint) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 10, 0));
            CTeam team = TeamManager.getTeamOfPlayer(player.getUniqueId());
            if (team != null && teamPresent.containsKey(team)) {
                teamPresent.put(team, true);
            }
        }

        long teamsOnPoint = teamPresent.values().stream().filter(Boolean::booleanValue).count();
        boolean contested = teamsOnPoint >= 2;

        for (CTeam team : capturePercentages.keySet()) {
            boolean present = teamPresent.get(team);

            if (present && !contested) {
                capturePercentages.merge(team, CAPTURE_RATE_PER_TICK, (old, delta) -> Math.min(1, old + delta));

                if (capturePercentages.get(team) >= 1 && !team.equals(owningTeam)) {
                    handleCapture(team);
                }
            } else if (!present) {
                capturePercentages.merge(team, DECAY_RATE_PER_TICK, (old, delta) -> Math.max(0.0, old - delta));
            }
        }

        if (owningTeam != null) {
            ticksSinceLastPoints++;
            if (ticksSinceLastPoints >= POINTS_INTERVAL_TICKS) {
                TeamManager.addPointsToTeam(owningTeam, POINTS_PER_INTERVAL);
                ticksSinceLastPoints = 0;
            }
        }

        spawnParticles();

        processBlockDecay();

        progressDisplay.updateHelper(capturePercentages);
    }

    public void remove(){
        progressDisplay.kill();
        this.setEnabled(false);
    }

    private void handleCapture(CTeam capturingTeam) {
        owningTeam = capturingTeam;
        ticksSinceLastPoints = 0;

        String teamName  = capturingTeam.getDisplayName();

        for(Player player : Bukkit.getOnlinePlayers()){
            TextHelper.sendColoredMessage(player, "⚑ " + teamName + " has captured the point!", TextColor.color(capturingTeam.getColor()));
        }

        progressDisplay.setRestColor(TextColor.color(capturingTeam.getColor()));
    }

    private void spawnParticles() {
        if (center.getWorld() == null) return;

        Color particleColor = (owningTeam != null) ? Color.fromRGB(owningTeam.getColor()) : Color.WHITE;
        Particle.DustOptions dust = new Particle.DustOptions(particleColor, 1.2f);

        double y = center.getY() + PARTICLE_HEIGHT_OFFSET;

        for (int i = 0; i < PARTICLE_COUNT; i++) {
            double angle = (2 * Math.PI / PARTICLE_COUNT) * i
                    + (System.currentTimeMillis() / 500.0);
            double x = center.getX() + PARTICLE_RADIUS * Math.cos(angle);
            double z = center.getZ() + PARTICLE_RADIUS * Math.sin(angle);

            center.getWorld().spawnParticle(
                    Particle.DUST,
                    x, y, z,
                    1, 0, 0, 0, 0,
                    dust,
                    true
            );
        }
    }


    private void recordOriginalBlocks() {
        if (center.getWorld() == null) return;

        int minX = (int) protectedBoundingBox.getMinX();
        int minY = (int) protectedBoundingBox.getMinY();
        int minZ = (int) protectedBoundingBox.getMinZ();
        int maxX = (int) protectedBoundingBox.getMaxX();
        int maxY = (int) protectedBoundingBox.getMaxY();
        int maxZ = (int) protectedBoundingBox.getMaxZ();

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    Block block = center.getWorld().getBlockAt(x, y, z);
                    if (block.getType() != Material.AIR) {
                        originalBlockLocations.add(block.getLocation());
                    }
                }
            }
        }
    }


    public boolean isOriginalBlock(Location loc) {
        return originalBlockLocations.contains(loc.toBlockLocation());
    }


    public boolean containsLocation(Location loc) {
        return protectedBoundingBox.contains(loc.toVector());
    }


    public void registerDecayBlock(Block block) {
        long removeAt = getCurrentTick() + BLOCK_DECAY_TICKS;
        decayBlocks.put(block.getLocation().toBlockLocation(), removeAt);
    }

    private void processBlockDecay() {
        if (center.getWorld() == null) return;

        long now = getCurrentTick();
        Iterator<Map.Entry<Location, Long>> it = decayBlocks.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<Location, Long> entry = it.next();
            if (now >= entry.getValue()) {
                Block block = center.getWorld().getBlockAt(entry.getKey());

                if (block.getType() != Material.AIR) {
                    World world = block.getWorld();
                    Location location = block.getLocation();
                    BlockData blockData = block.getBlockData();

                    block.breakNaturally();
                    block.setType(Material.AIR);

                    world.spawnParticle(
                            org.bukkit.Particle.BLOCK,
                            location.add(0.5, 0.5, 0.5),
                            20,
                            0.25, 0.25, 0.25,
                            blockData
                    );

                    world.playSound(
                            location,
                            blockData.getSoundGroup().getBreakSound(),
                            1.0f,
                            1.0f
                    );
                }

                originalBlockLocations.remove(entry.getKey());
                it.remove();
            }
        }
    }

    private long getCurrentTick() {
        return center.getWorld() != null ? center.getWorld().getGameTime() : 0L;
    }

    public Set<Player> getPlayersOnPoint() {
        Set<Player> result = new HashSet<>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (boundingBox.contains(player.getLocation().toVector())) {
                result.add(player);
            }
        }
        return result;
    }


    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if (!enabled) {
            capturePercentages.replaceAll((team, pct) -> 0.0);
            owningTeam = null;
            ticksSinceLastPoints = 0;
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    public double getCapturePercentage(CTeam team) {
        return capturePercentages.getOrDefault(team, 0.0);
    }

    public CTeam getOwningTeam() {
        return owningTeam;
    }

    public BoundingBox getBoundingBox() {
        return boundingBox;
    }

    public Location getCenter() {
        return center.clone();
    }
}