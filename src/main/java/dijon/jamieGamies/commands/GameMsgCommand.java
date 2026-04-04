package dijon.jamieGamies.commands;

import dijon.jamieGamies.api.BasicCommand;
import dijon.jamieGamies.api.helpers.TextHelper;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class GameMsgCommand extends BasicCommand {
    @Override
    public void doCommand(Player player, String[] strings) {

        Player other = Bukkit.getPlayer(strings[0]);
        if(other == null){
            TextHelper.sendNegMessage(player, "Player is not online/does not exist");
            return;
        }

        String message = String.join(" ", strings);
        String m = message.replace(other.getName(), "");
        TextHelper.sendGameMasterMessage(other, m);
        TextHelper.sendGameMasterMessage(player, m);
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
        return "gmsg";
    }
}
