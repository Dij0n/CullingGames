package dijon.jamieGamies.commands;

import dijon.jamieGamies.api.BasicCommand;
import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.data.team.CTeam;
import dijon.jamieGamies.data.team.TeamManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;

import java.util.List;
import java.util.UUID;

public class TeamCommand extends BasicCommand {

    @Override
    public void doCommand(Player player, String[] strings) {
        if(strings.length == 0){
            invalid(player);
            return;
        }

        switch (strings[0]){
            case "set":
                setSubCommand(player, strings);
                break;
            case "get":
                getSubCommand(player, strings);
                break;
            default:
                invalid(player);
        }
    }

    private void getSubCommand(Player player, String[] strings) {
        Player other = Bukkit.getPlayer(strings[1]);

        if(other == null){
            TextHelper.sendNegMessage(player, "Player is not online/does not exist!");
            return;
        }

        CTeam team = TeamManager.getTeamOfPlayer(other.getUniqueId());
        TextHelper.sendAffMessage(player, "**" + other.getName() + "** is on **" + team.getName() + "**");
    }

    private void setSubCommand(Player player, String[] strings) {
        Player other = Bukkit.getPlayer(strings[1]);

        if(other == null){
            TextHelper.sendNegMessage(player, "Player is not online/does not exist!");
            return;
        }

        CTeam team = stringToTeam(strings[2]);

        TeamManager.addPlayerToTeam(team, other.getUniqueId());
        TextHelper.sendAffMessage(player, "**" + other.getName() + "** was set to **" + team.getName() + "**");
    }

    @Override
    public List<String> tabComplete(Player player, String[] strings) {

        if(strings.length == 1){
            return List.of("set", "get");
        }

        if(strings.length == 3){
            return List.of(TeamManager.RED_TEAM.getName(), TeamManager.GREEN_TEAM.getName(), TeamManager.YELLOW_TEAM.getName(), TeamManager.EXILED_TEAM.getName());
        }

        return allPlayers();
    }


    @Override
    public boolean adminOnly() {
        return true;
    }

    @Override
    public String commandName() {
        return "cteam";
    }


    private void invalid(Player player){
        TextHelper.sendNegMessage(player, "**Incorrect usage!** /cteam <set/get/points>");
    }

    private CTeam stringToTeam(String string){
        for(CTeam cTeam : TeamManager.allTeams){
            if(cTeam.getName().equals(string)){
                return cTeam;
            }
        }
        return TeamManager.OTHER_TEAM;
    }
}
