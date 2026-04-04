package dijon.jamieGamies.api.helpers;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class General {

    public static List<Player> convertUUIDToPlayerList(Collection<UUID> players){
        List<Player> playerList = new ArrayList<>();
        for(UUID uuid : players){
            Player player = Bukkit.getPlayer(uuid);
            if(player == null) continue;
            playerList.add(player);
        }
        return playerList;
    }

}
