package dijon.jamieGamies.data.team;


import dijon.jamieGamies.data.player.PlayerData;
import org.bukkit.entity.Player;
import org.checkerframework.checker.units.qual.C;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class TeamManager {

    public static final CTeam RED_TEAM = new CTeam("Red_Team", "red", 0xff0000);
    public static final CTeam GREEN_TEAM = new CTeam("Green_Team", "green", 0x00ff00);
    public static final CTeam YELLOW_TEAM = new CTeam("Yellow_Team", "yellow", 0xffff00);

    public static final CTeam EXILED_TEAM = new CTeam("Exiled_Team", "exile", 0x000090);

    public static final CTeamEmpty OTHER_TEAM = new CTeamEmpty("No_Team", 0xcccccc);

    public static final Set<CTeam> allTeams = Set.of(RED_TEAM, GREEN_TEAM, YELLOW_TEAM, EXILED_TEAM, OTHER_TEAM);

    public static void initialize(){

    }

    public static CTeam getTeamOfPlayer(UUID uuid){
        for(CTeam team : allTeams){
            if(team.containsPlayer(uuid)){
                return team;
            }
        }
        return OTHER_TEAM;
    }

    public static void addPlayerToTeam(CTeam cTeam, UUID uuid){
        removePlayerFromAllTeams(uuid);
        cTeam.addPlayer(uuid);
    }

    public static void removePlayerFromAllTeams(UUID uuid){
        for(CTeam team : allTeams){
            team.removePlayer(uuid);
        }
    }

    public static void addPointsToTeam(CTeam cTeam, int points){
        cTeam.addPoints(points);
    }

    public static void addPointsToPlayersTeam(Player player, int points){
        addPointsToTeam(getTeamOfPlayer(player.getUniqueId()), points);
    }

    public static void setPointsOfTeam(CTeam cTeam, int points) {
        cTeam.setPoints(points);
    }

    public static void setPlayersOfTeam(CTeam cTeam, Set<UUID> players) {
        cTeam.setPlayers(players);
    }

    public static int getPointsOfTeam(CTeam cTeam){
        return cTeam.getPoints();
    }

    public static String getBannerForTeam(CTeam cTeam){
        String points = String.valueOf(getPointsOfTeam(cTeam));
        int digits = points.length();

        if (points.equals("0")){
            digits = 0;
            points = "";
        }

        int remaining = 14 - digits;
        int left = remaining / 2;

        int color = cTeam.getColor() & 0xAAFFFF & 0xFFAAFF & 0xFFFFAA;
        String colorString = String.format("&#%06x", color);

        return colorString + "&m" + "-".repeat(left) + "&r" + colorString + "{" + points + "}&m" + "-".repeat(left);
    }

    public static String getLuckGroupOfTeam(CTeam cTeam){
        return cTeam.getLuckGroup();
    }

    public static int getPointsOfTeamByPlayer(UUID uuid){
        return getPointsOfTeam(getTeamOfPlayer(uuid));
    }

    public static Set<CTeam> getAllTeams(){
        return allTeams;
    }

}
