package dijon.jamieGamies.data.player;

import dijon.jamieGamies.JamieGamies;
import dijon.jamieGamies.data.LuckpermsManager;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.UUID;

public class PlayerData {

    UUID uuid;
    Tier tier;
    int addedValue;

    public PlayerData(){
        this.uuid = null;
        this.tier = Tier.TIER_5;
        this.addedValue = 0;
    }

    public PlayerData(UUID uuid){
        this.uuid = uuid;
        this.tier = Tier.TIER_5;
        this.addedValue = 0;
    }

    public PlayerData(UUID uuid, Tier tier, int addedValue){
        this.uuid = uuid;
        this.tier = tier;
        this.addedValue = addedValue;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public Tier getTier() {
        return tier;
    }

    public void setTier(Tier tier) {
        this.tier = tier;
        LuckpermsManager.addPlayerToTierGroup(uuid, tier);
    }

    public int getAddedValue() {
        return addedValue;
    }

    public void setAddedValue(int addedValue) {
        this.addedValue = addedValue;
    }
}
