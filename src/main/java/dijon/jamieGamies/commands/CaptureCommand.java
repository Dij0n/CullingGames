package dijon.jamieGamies.commands;

import dijon.jamieGamies.api.BasicCommand;
import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.capture.CapturePoint;
import dijon.jamieGamies.capture.CapturePointManager;
import org.bukkit.entity.Player;

import java.util.List;

public class CaptureCommand extends BasicCommand {
    @Override
    public void doCommand(Player player, String[] strings) {
        for(CapturePoint capturePoint : CapturePointManager.getPoints()){
            capturePoint.setEnabled(!capturePoint.isEnabled());
        }
    }

    @Override
    public List<String> tabComplete(Player player, String[] strings) {
        return null;
    }

    @Override
    public boolean adminOnly() {
        return true;
    }

    @Override
    public String commandName() {
        return "captureenable";
    }
}
