package dijon.jamieGamies.data.team;

import com.google.common.collect.SetMultimap;
import dijon.jamieGamies.JamieGamies;
import dijon.jamieGamies.data.player.PlayerData;
import dijon.jamieGamies.data.player.PlayerDataManager;
import dijon.jamieGamies.data.player.Tier;
import org.bukkit.Bukkit;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class TeamFileManager {


    public static File teamDataFile;

    public static void initialize(){

        teamDataFile = new File(JamieGamies.INSTANCE.getDataFolder(), "teamdata.yml");

        if (!teamDataFile.exists()) {
            try {
                JamieGamies.INSTANCE.getDataFolder().mkdirs();
                teamDataFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        loadData();
    }

    public static void saveData() {
        YamlConfiguration config = new YamlConfiguration();

        Set<CTeam> teamData = TeamManager.getAllTeams();

        for (CTeam team : teamData){
            Bukkit.getLogger().info("Saving team " + team.getName());

            int points = team.getPoints();
            Set<UUID> players = team.getPlayers();

            List<String> playerList = new ArrayList<>();
            for(UUID uuid : players){
                playerList.add(uuid.toString());
            }

            config.set(team.getName() + ".points", points);
            config.set(team.getName() + ".players", playerList);
        }

        try {
            config.save(teamDataFile);
            Bukkit.getLogger().info("Saved");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadData(){
        YamlConfiguration config = new YamlConfiguration();

        try {
            config.load(teamDataFile);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }

        for (String teamName : config.getKeys(false)) {
            Bukkit.getLogger().info("Loading team " + teamName);

            for(CTeam cTeam : TeamManager.allTeams){
                if(cTeam.getName().equals(teamName)){
                    TeamManager.setPointsOfTeam(cTeam, config.getInt(teamName + ".points"));
                    Set<UUID> players = new HashSet<>();
                    List<String> playersList = config.getStringList(teamName + ".players");

                    for(String string : playersList){
                        players.add(UUID.fromString(string));
                    }

                    TeamManager.setPlayersOfTeam(cTeam, players);
                }
            }


        }

    }


}
