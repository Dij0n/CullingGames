package dijon.jamieGamies.commands;

import dijon.jamieGamies.api.BasicCommand;
import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.data.player.PlayerDataManager;
import dijon.jamieGamies.data.team.CTeam;
import dijon.jamieGamies.data.team.TeamManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class ValueCommand extends BasicCommand {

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

        int value = PlayerDataManager.getAddedValue(player.getUniqueId());
        TextHelper.sendAffMessage(player, "**" + other.getName() + "** has **" + value + "** value");
    }

    private void setSubCommand(Player player, String[] strings) {
        Player other = Bukkit.getPlayer(strings[1]);

        if(other == null){
            TextHelper.sendNegMessage(player, "Player is not online/does not exist!");
            return;
        }

        if(!isNumeric(strings[2])){
            TextHelper.sendNegMessage(player, "Not a number! Stupid!");
            return;
        }

        int newVal = Integer.parseInt(strings[2]);
        PlayerDataManager.setAddedValue(other.getUniqueId(), newVal);
        TextHelper.sendAffMessage(player, "**" + other.getName() + "'s** value set to **" + newVal + "**");
    }

    @Override
    public List<String> tabComplete(Player player, String[] strings) {

        if(strings.length == 1) {
            return List.of("set", "get");
        }

        return allPlayers();
    }


    @Override
    public boolean adminOnly() {
        return true;
    }

    @Override
    public String commandName() {
        return "value";
    }


    private void invalid(Player player){
        TextHelper.sendNegMessage(player, "**Incorrect usage!** /value <set/get> <player> <points>");
    }


    protected boolean isNumeric(String s){
        try {
            Integer.parseInt(s);
            return true;
        } catch(NumberFormatException e){
            return false;
        }
    }
}
