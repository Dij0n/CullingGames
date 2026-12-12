package dijon.jamieGamies.placeholders;

import dijon.jamieGamies.JamieGamies;
import dijon.jamieGamies.data.player.PlayerDataManager;
import dijon.jamieGamies.data.team.TeamManager;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class PapiHandler extends PlaceholderExpansion {


    @Override
    public @NotNull String getIdentifier() {
        return "culling";
    }

    @Override
    public @NotNull String getAuthor() {
        return "DijonMstrd";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {

        return switch (params){
            case "red_score" -> TeamManager.getBannerForTeam(TeamManager.RED_TEAM);
            case "green_score" -> TeamManager.getBannerForTeam(TeamManager.GREEN_TEAM);
            case "yellow_score" -> TeamManager.getBannerForTeam(TeamManager.YELLOW_TEAM);
            case "exile_score" -> TeamManager.getBannerForTeam(TeamManager.EXILED_TEAM);
            case "value" -> PlayerDataManager.getAddedValueString(player.getUniqueId());
            default -> "";
        };
    }
}
