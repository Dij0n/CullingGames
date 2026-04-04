package dijon.jamieGamies.placeholders;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;
import java.util.Random;
import java.util.UUID;

public class ScaryRunnable extends BukkitRunnable {

    private static final UUID TARGET_UUID =
            UUID.fromString("9b860891-2c2c-44fc-a9b0-ca287848dcda");

    /**
     * Chance (0.0 – 1.0) that a sound plays on any given tick cycle.
     * 0.05 = 5 % chance each time the runnable fires.
     * Pair this with the period you pass to runTaskTimer() for full control.
     */
    private static final double PLAY_CHANCE = 1;

    private static final List<Sound> SCARY_SOUNDS = List.of(
            // Creeper hisses & explosions
            Sound.ENTITY_CREEPER_PRIMED,
            Sound.ENTITY_CREEPER_HURT,
            Sound.ENTITY_GENERIC_EXPLODE,

            // Cave / ambient dread
            Sound.AMBIENT_CAVE,
            Sound.BLOCK_SCULK_SENSOR_CLICKING,
            Sound.BLOCK_SCULK_SHRIEKER_SHRIEK,

            // Warden — the ultimate "you are being hunted" sound
            Sound.ENTITY_WARDEN_NEARBY_CLOSER,
            Sound.ENTITY_WARDEN_HEARTBEAT,
            Sound.ENTITY_WARDEN_LISTENING,
            Sound.ENTITY_WARDEN_SNIFF,

            // Footsteps & block breaking
            Sound.BLOCK_STONE_BREAK,
            Sound.BLOCK_GRAVEL_BREAK,
            Sound.BLOCK_WOOD_BREAK,
            Sound.BLOCK_SAND_BREAK,

            // Mob sounds (something is OUT THERE)
            Sound.ENTITY_ZOMBIE_AMBIENT,
            Sound.ENTITY_ZOMBIE_STEP,
            Sound.ENTITY_SKELETON_AMBIENT,
            Sound.ENTITY_SPIDER_AMBIENT,
            Sound.ENTITY_ENDERMAN_AMBIENT,
            Sound.ENTITY_ENDERMAN_STARE,
            Sound.ENTITY_PHANTOM_AMBIENT,
            Sound.ENTITY_PHANTOM_FLAP,

            // Heartbeat-style dread
            Sound.ENTITY_ELDER_GUARDIAN_AMBIENT,
            Sound.ENTITY_ELDER_GUARDIAN_AMBIENT_LAND,

            // Random environment pops
            Sound.BLOCK_CHEST_OPEN,
            Sound.BLOCK_FENCE_GATE_OPEN,
            Sound.BLOCK_WOODEN_DOOR_OPEN,
            Sound.BLOCK_TRIPWIRE_CLICK_ON
    );

    // -------------------------------------------------------
    //  Internals
    // -------------------------------------------------------

    private final Random random = new Random();

    @Override
    public void run() {
        // Only bother if the chance roll passes
        if (random.nextDouble() >= PLAY_CHANCE) return;

        Player target = Bukkit.getPlayer(TARGET_UUID);
        if (target == null || !target.isOnline()) return; // they're offline, spare them (for now)

        Sound sound = SCARY_SOUNDS.get(random.nextInt(SCARY_SOUNDS.size()));

        float volume = 0.6f + random.nextFloat() * 0.6f; // 0.6 – 1.2

        target.playSound(target.getLocation(), sound, volume, 1.0f);
    }
}
