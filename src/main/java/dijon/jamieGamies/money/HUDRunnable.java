package dijon.jamieGamies.money;

import dijon.jamieGamies.data.player.PlayerDataManager;
import dijon.jamieGamies.data.team.CTeam;
import dijon.jamieGamies.data.team.TeamManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class HUDRunnable extends BukkitRunnable {

    @Override
    public void run() {
        for(Player player : Bukkit.getOnlinePlayers()){

            CTeam cTeam = TeamManager.getTeamOfPlayer(player.getUniqueId());

            int balance = TeamManager.getPointsOfTeamByPlayer(player.getUniqueId());
            if(balance < 0) balance = 0;
            if(balance > 2000000000) balance = 2000000000;

            Component m1 = Component.text(HUDChar.SPACE + HUDChar.getBG(balance)).color(TextColor.color(0xF0F0F0));
            Component m2 = Component.text(HUDChar.getNegatives(balance)).color(TextColor.color(0xffffff));
            Component m3 = Component.text(HUDChar.MONEY + HUDChar.getStringByInt(balance)).color(TextColor.color(cTeam.getColor()));

            //player.sendActionBar(m1.append(m2.append(m3)));
        }
    }
}
