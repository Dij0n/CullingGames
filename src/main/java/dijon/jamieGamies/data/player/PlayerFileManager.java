package dijon.jamieGamies.data.player;

import dijon.jamieGamies.JamieGamies;
import org.bukkit.Bukkit;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;

public class PlayerFileManager {

    public static File playerDataFile;

    public static void initialize(){

        playerDataFile = new File(JamieGamies.INSTANCE.getDataFolder(), "playerdata.yml");

        if (!playerDataFile.exists()) {
            try {
                JamieGamies.INSTANCE.getDataFolder().mkdirs();
                playerDataFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        loadData();
    }

    public static void saveData() {
        YamlConfiguration config = new YamlConfiguration();

        HashMap<UUID, PlayerData> playerData = PlayerDataManager.getMasterPlayerData();

        for (PlayerData save : playerData.values()){
            Bukkit.getLogger().info("Saving player " + save.getUuid());

            String uuid = save.getUuid().toString();
            String tier = save.getTier().toString();
            int addedVal = save.getAddedValue();

            config.set(uuid + ".tier", tier);
            config.set(uuid + ".addedVal", addedVal);
        }

        try {
            config.save(playerDataFile);
            Bukkit.getLogger().info("Saved");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadData(){
        YamlConfiguration config = new YamlConfiguration();

        try {
            config.load(playerDataFile);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }

        PlayerDataManager.resetPlayerData();

        for (String uuid : config.getKeys(false)) {
            Bukkit.getLogger().info("Loading player " + uuid);

            Tier tier = Tier.stringToTier(config.getString(uuid + ".tier"));
            int addedValue = config.getInt(uuid + ".addedVal");

            PlayerData save = new PlayerData(UUID.fromString(uuid), tier, addedValue);

            PlayerDataManager.addReturningPlayer(save);
        }

    }

}
