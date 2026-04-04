package dijon.jamieGamies.egg;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.time.LocalTime;

public class ClockAlignedTask {

    public static void start(JavaPlugin plugin, Runnable action) {
        final boolean[] fired = {false};

        new BukkitRunnable() {
            @Override
            public void run() {
                LocalTime now = LocalTime.now();
                boolean onMark = now.getMinute() % 20 == 0 && now.getSecond() <= 1;

                if (onMark && !fired[0]) {
                    fired[0] = true;
                    action.run();
                } else if (!onMark) {
                    fired[0] = false;
                }
            }
        }.runTaskTimer(plugin, 0L, 20L);
    }
}
