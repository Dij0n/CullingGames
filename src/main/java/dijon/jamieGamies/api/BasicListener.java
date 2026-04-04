package dijon.jamieGamies.api;

import dijon.jamieGamies.JamieGamies;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;

public abstract class BasicListener implements Listener {

    public BasicListener(){
        Bukkit.getPluginManager().registerEvents(this, JamieGamies.INSTANCE);
    }

}
