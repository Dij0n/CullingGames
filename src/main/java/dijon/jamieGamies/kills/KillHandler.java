package dijon.jamieGamies.kills;

import dijon.jamieGamies.JamieGamies;
import dijon.jamieGamies.api.BasicListener;
import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.data.player.PlayerData;
import dijon.jamieGamies.data.player.PlayerDataManager;
import dijon.jamieGamies.data.player.Tier;
import dijon.jamieGamies.data.team.CTeam;
import dijon.jamieGamies.data.team.TeamManager;
import dijon.jamieGamies.kills.awesome.PointDisplay;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.PlayerDeathEvent;

public class KillHandler extends BasicListener {

    public KillHandler(){
        super();
    }

    @EventHandler
    public void onKill(PlayerDeathEvent e){

        if(e.getPlayer().getKiller() == null) return;

        Player victim = e.getPlayer();
        Player killer = e.getPlayer().getKiller();

        Tier victimTier = PlayerDataManager.getTier(victim.getUniqueId());
        CTeam victimTeam = TeamManager.getTeamOfPlayer(victim.getUniqueId());
        if(victimTeam == TeamManager.OTHER_TEAM) return;

        int victimTierVal = tierNormalVals(victimTier);

        int victimVal = victimTierVal + PlayerDataManager.getAddedValue(victim.getUniqueId());

        CTeam killerTeam = TeamManager.getTeamOfPlayer(killer.getUniqueId());

        if(killerTeam.getName().equals(victimTeam.getName())) return;

        PlayerDataManager.setAddedValue(victim.getUniqueId(), 0);
        PlayerDataManager.addAddedValue(killer.getUniqueId(), tierAddedVals(victimTier));

        TeamManager.addPointsToTeam(killerTeam, victimVal);

        summonTheAwesome(e.getEntity().getLocation(), killerTeam.getColor(), victimVal);

        for(Player player : Bukkit.getOnlinePlayers()){
            TextHelper.sendAffMessage(player, "**" + killer.getName() + "** killed **" + victim.getName() + "** and earned **" + victimVal + " points** for **" + killerTeam.getDisplayName() + "**");
        }

    }


    private void summonTheAwesome(Location location, int color, int points){

        Component component = Component.text("+" + points).color(TextColor.color(color));


        new PointDisplay(component, location.clone().add(0,1,0), 2);
    }


    private int tierNormalVals(Tier tier){
        return switch (tier){
            case TIER_1 -> 25;
            case TIER_2 -> 20;
            case TIER_3 -> 15;
            case TIER_4 -> 10;
            case TIER_5 -> 5;
            case SPECIAL -> 30;
        };
    }

    private int tierAddedVals(Tier tier){
        return switch (tier){
            case TIER_1 -> 5;
            case TIER_2 -> 4;
            case TIER_3 -> 3;
            case TIER_4 -> 2;
            case TIER_5 -> 1;
            case SPECIAL -> 6;
        };
    }
    
    
    
}
