package dijon.jamieGamies.commands;

import dijon.jamieGamies.api.BasicCommand;
import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.eye.EyeManager;
import dijon.jamieGamies.eye.EyeRunnable;
import org.bukkit.entity.Player;

import java.util.List;

public class TimmyCommand extends BasicCommand {
    @Override
    public void doCommand(Player player, String[] strings) {
        EyeManager.eyeRunnable.toggle();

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
        return "timmytoggle";
    }
}
