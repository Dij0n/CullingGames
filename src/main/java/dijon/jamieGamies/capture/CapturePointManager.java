package dijon.jamieGamies.capture;

import dijon.jamieGamies.JamieGamies;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class CapturePointManager {

    private static final long TICK_PERIOD = 1L;

    private static final List<CapturePoint> points = new ArrayList<>();
    private static BukkitRunnable task;

    public static CapturePoint firstCapPoint;
    public static CapturePoint secondCapPoint;

    public static void initialize(){
        if (task != null && !task.isCancelled()) return;

        firstCapPoint = new CapturePoint(new Location(JamieGamies.mainWorld, -775.5, 253, -918.5), 2.5, 2.5d);
        firstCapPoint.setEnabled(true);
        addPoint(firstCapPoint);

        task = new BukkitRunnable() {
            @Override
            public void run() {
                for (CapturePoint point : points) {
                    point.tick();
                }
            }
        };

        task.runTaskTimer(JamieGamies.INSTANCE, 0, TICK_PERIOD);
    }

    public static void disable() {
        if (task != null) {
            task.cancel();
            task = null;
        }
        for (CapturePoint point : points) {
            removePoint(point);
        }
    }

    public static void addPoint(CapturePoint point) {
        points.add(point);
    }

    public static void removePoint(CapturePoint point) {
        point.remove();
        points.remove(point);
    }

    public static List<CapturePoint> getPoints() {
        return Collections.unmodifiableList(points);
    }

    public static CapturePoint getPointAt(org.bukkit.Location location) {
        for (CapturePoint point : points) {
            if (point.containsLocation(location)) {
                return point;
            }
        }
        return null;
    }

}