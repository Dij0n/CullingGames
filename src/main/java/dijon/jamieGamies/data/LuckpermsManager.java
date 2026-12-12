package dijon.jamieGamies.data;


import dijon.jamieGamies.JamieGamies;
import dijon.jamieGamies.data.player.Tier;
import dijon.jamieGamies.data.team.CTeam;
import dijon.jamieGamies.data.team.TeamManager;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.types.InheritanceNode;
import org.bukkit.Bukkit;
import org.bukkit.scoreboard.Team;

import java.util.UUID;

public class LuckpermsManager {

    private static void addPlayerToGroup(UUID playerUUID, String groupName) {
        Bukkit.getScheduler().runTaskLater(JamieGamies.INSTANCE, ()->{
            LuckPerms api = LuckPermsProvider.get();
            User user = api.getUserManager().loadUser(playerUUID).join();
            InheritanceNode node = InheritanceNode.builder(groupName).build();
            user.data().add(node);
            api.getUserManager().saveUser(user);
        }, 20);
    }

    private static void removePlayerFromGroup(UUID playerUUID, String groupName) {
        Bukkit.getScheduler().runTaskLater(JamieGamies.INSTANCE, ()->{
            LuckPerms api = LuckPermsProvider.get();
            User user = api.getUserManager().loadUser(playerUUID).join();
            InheritanceNode node = InheritanceNode.builder(groupName).build();
            boolean hadGroup = user.data().remove(node).wasSuccessful();
            if (hadGroup) {
                api.getUserManager().saveUser(user);
            }
        }, 20);
    }

    public static void removePlayerFromAllTeamGroups(UUID uuid){
        removePlayerFromGroup(uuid, TeamManager.getLuckGroupOfTeam(TeamManager.RED_TEAM));
        removePlayerFromGroup(uuid, TeamManager.getLuckGroupOfTeam(TeamManager.GREEN_TEAM));
        removePlayerFromGroup(uuid, TeamManager.getLuckGroupOfTeam(TeamManager.YELLOW_TEAM));
        removePlayerFromGroup(uuid, TeamManager.getLuckGroupOfTeam(TeamManager.EXILED_TEAM));
    }

    public static void addPlayerToTeamGroup(UUID uuid, CTeam team){
        removePlayerFromAllTeamGroups(uuid);
        addPlayerToGroup(uuid, TeamManager.getLuckGroupOfTeam(team));
    }

    public static void removePlayerFromAllTierGroups(UUID uuid){
        removePlayerFromGroup(uuid, Tier.TIER_1.getLuckGroup());
        removePlayerFromGroup(uuid, Tier.TIER_2.getLuckGroup());
        removePlayerFromGroup(uuid, Tier.TIER_3.getLuckGroup());
        removePlayerFromGroup(uuid, Tier.TIER_4.getLuckGroup());
        removePlayerFromGroup(uuid, Tier.TIER_5.getLuckGroup());
        removePlayerFromGroup(uuid, Tier.SPECIAL.getLuckGroup());
    }

    public static void addPlayerToTierGroup(UUID uuid, Tier tier){
        removePlayerFromAllTierGroups(uuid);
        addPlayerToGroup(uuid, tier.getLuckGroup());
    }

}
