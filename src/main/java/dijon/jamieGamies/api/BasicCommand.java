package dijon.jamieGamies.api;

import dijon.jamieGamies.JamieGamies;
import dijon.jamieGamies.api.helpers.TextHelper;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public abstract class BasicCommand implements CommandExecutor, TabCompleter {

    public BasicCommand(){
        JamieGamies.INSTANCE.getCommand(commandName()).setExecutor(this);
        JamieGamies.INSTANCE.getCommand(commandName()).setTabCompleter(this);
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        Player player = (Player) commandSender;

        if(adminOnly() && !player.isOp()){
            TextHelper.sendNegMessage(player, "This command is **admin only!**");
            return true;
        };

        doCommand(player, strings);

        return true;
    }

    @Override
    @Nullable
    public List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        return tabComplete((Player) commandSender, strings);
    }

    public abstract void doCommand(Player player, String[] strings);
    public abstract List<String> tabComplete(Player player, String[] strings);
    public abstract boolean adminOnly();
    public abstract String commandName();

    protected List<String> allPlayers(){
        ArrayList<String> players = new ArrayList<>();
        for(Player player : Bukkit.getOnlinePlayers()){
            players.add(player.getName());
        }
        return players;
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
