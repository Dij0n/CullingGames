package dijon.jamieGamies.commands;

import dijon.jamieGamies.api.BasicCommand;
import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.data.player.PlayerDataManager;
import dijon.jamieGamies.data.player.Tier;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class TierCommand extends BasicCommand {
    @Override
    public void doCommand(Player player, String[] strings) {

        if(strings.length != 2){
            TextHelper.sendNegMessage(player, "**Incorrect Usage!** /tierset <player> <tier>");
            return;
        }

        Player other = Bukkit.getPlayer(strings[0]);

        if(other == null){
            TextHelper.sendNegMessage(player, "Player is not online/does not exist!");
            return;
        }


        Tier tier = switch (strings[1]){
            case "tier1" -> Tier.TIER_1;
            case "tier2" -> Tier.TIER_2;
            case "tier3" -> Tier.TIER_3;
            case "tier4" -> Tier.TIER_4;
            case "tiersg" -> Tier.SPECIAL;
            default -> Tier.TIER_5;
        };

        PlayerDataManager.setTier(other.getUniqueId(), tier);

        TextHelper.sendAffMessage(player, "**" + other.getName() + "** has been set to **" + tier.toString() + "**!");
    }

    @Override
    public List<String> tabComplete(Player player, String[] strings) {

        if(strings.length == 1){
            return allPlayers();
        }
        if(strings.length == 2){
            return List.of("tier1", "tier2", "tier3", "tier4", "tier5", "tiersg");
        }

        return List.of();
    }

    @Override
    public boolean adminOnly() {
        return true;
    }

    @Override
    public String commandName() {
        return "tierset";
    }
}
