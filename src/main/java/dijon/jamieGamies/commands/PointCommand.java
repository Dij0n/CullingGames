package dijon.jamieGamies.commands;

import dijon.jamieGamies.api.BasicCommand;
import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.data.player.PlayerDataManager;
import dijon.jamieGamies.data.team.CTeam;
import dijon.jamieGamies.data.team.TeamManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class PointCommand extends BasicCommand {

    @Override
    public void doCommand(Player player, String[] strings) {
        if(strings.length == 0){
            invalid(player);
            return;
        }

        switch (strings[0]){
            case "add":
                addSubCommand(player, strings);
                break;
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



    @Override
    public List<String> tabComplete(Player player, String[] strings) {

        if(strings.length == 1){
            return List.of("add", "set", "get");
        }

        if(strings.length == 2){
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
        return "points";
    }

    private void addSubCommand(Player player, String[] strings){
        CTeam team = stringToTeam(strings[1]);

        if(!isNumeric(strings[2])){
            TextHelper.sendNegMessage(player, "Not a number! Stupid!");
            return;
        }

        int number = Integer.parseInt(strings[2]);

        TeamManager.addPointsToTeam(team, number);
        TextHelper.sendAffMessage(player, "added **" + number + "** points to **" + team.getName() + "**");
    }

    private void setSubCommand(Player player, String[] strings){
        CTeam team = stringToTeam(strings[1]);

        if(!isNumeric(strings[2])){
            TextHelper.sendNegMessage(player, "Not a number! Stupid!");
            return;
        }

        int number = Integer.parseInt(strings[2]);

        TeamManager.setPointsOfTeam(team, number);
        TextHelper.sendAffMessage(player, "set **" + number + "** points for **" + team.getName() + "**");
    }

    private void getSubCommand(Player player, String[] strings){
        CTeam team = stringToTeam(strings[1]);

        int points = TeamManager.getPointsOfTeam(team);
        TextHelper.sendAffMessage(player, "**" + team.getName() + "** has **" + points + "** points!");
    }

    private void invalid(Player player){
        TextHelper.sendNegMessage(player, "**Incorrect usage!** /points <add/set/get> <team> <points>");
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


