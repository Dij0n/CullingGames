package dijon.jamieGamies.commands;

import dijon.jamieGamies.api.BasicCommand;
import dijon.jamieGamies.api.helpers.TextHelper;
import org.bukkit.entity.Player;

import java.util.List;

public class AnnounceCommand extends BasicCommand {
    @Override
    public void doCommand(Player player, String[] strings) {
        String message = String.join(" ", strings);
        if(message.contains("{evil}")){
            message = message.replace("{evil}", "");
            TextHelper.sendEvilAnnouncementMessage(message);
        }else{
            TextHelper.sendAnnouncementMessage(message);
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
        return "announce";
    }
}
