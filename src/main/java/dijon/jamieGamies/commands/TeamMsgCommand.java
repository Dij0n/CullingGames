package dijon.jamieGamies.commands;

import dijon.jamieGamies.api.BasicCommand;
import dijon.jamieGamies.api.helpers.TextHelper;
import org.bukkit.entity.Player;

import java.util.List;

public class TeamMsgCommand extends BasicCommand {
    @Override
    public void doCommand(Player player, String[] strings) {
        String message = String.join(" ", strings);
        TextHelper.sendTeamMessage(player, message);
    }

    @Override
    public List<String> tabComplete(Player player, String[] strings) {
        return null;
    }

    @Override
    public boolean adminOnly() {
        return false;
    }

    @Override
    public String commandName() {
        return "tmsg";
    }
}
