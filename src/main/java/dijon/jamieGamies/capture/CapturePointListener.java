package dijon.jamieGamies.capture;

import dijon.jamieGamies.api.BasicListener;
import dijon.jamieGamies.api.helpers.TextHelper;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;

public class CapturePointListener extends BasicListener {

    public CapturePointListener() {
        super();
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockBreak(BlockBreakEvent event) {
        CapturePoint point = CapturePointManager.getPointAt(event.getBlock().getLocation());
        if (point == null) return;

        if (point.isOriginalBlock(event.getBlock().getLocation())) {
            event.setCancelled(true);

            TextHelper.sendNegMessage(event.getPlayer(), "You cannot break the structure of a capture point.");
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockPlace(BlockPlaceEvent event) {
        CapturePoint point = CapturePointManager.getPointAt(event.getBlock().getLocation());
        if (point == null) return;

        point.registerDecayBlock(event.getBlock());
    }
}