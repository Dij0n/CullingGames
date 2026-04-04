package dijon.jamieGamies.data.player;

import dijon.jamieGamies.api.BasicListener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;

public class PlayerJoinListener extends BasicListener {

    public PlayerJoinListener(){
        super();
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();

        if(!PlayerDataManager.isPlayerLoaded(uuid)){
            PlayerDataManager.addNewPlayer(uuid);
        }

        PlayerFileManager.saveData();
        PlayerFileManager.loadData();
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event){
        PlayerFileManager.saveData();
    }

}
