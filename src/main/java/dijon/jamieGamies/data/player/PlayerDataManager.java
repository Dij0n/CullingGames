package dijon.jamieGamies.data.player;

import dijon.jamieGamies.api.helpers.SmallText;

import java.util.*;

public class PlayerDataManager {

    public static final HashMap<UUID, PlayerData> masterPlayerData = new HashMap<>();

    public static void addNewPlayer(UUID uuid){
        masterPlayerData.put(uuid, new PlayerData(uuid));
    }
    public static void addReturningPlayer(PlayerData playerData){
        masterPlayerData.put(playerData.getUuid(), playerData);
    }

    public static Tier getTier(UUID uuid){
        return masterPlayerData.getOrDefault(uuid, new PlayerData()).getTier();
    }

    public static void setTier(UUID uuid, Tier tier){
        masterPlayerData.getOrDefault(uuid, new PlayerData()).setTier(tier);
    }

    public static int getAddedValue(UUID uuid){
        return masterPlayerData.getOrDefault(uuid, new PlayerData()).getAddedValue();
    }

    public static String getAddedValueString(UUID uuid){
        int addedVal = getAddedValue(uuid);
        if(addedVal == 0) return "";

        return "&r&#999999₍" + SmallText.smallNumbers(String.valueOf(addedVal)) + "₎";
    }

    public static void setAddedValue(UUID uuid, int addedValue){
        masterPlayerData.getOrDefault(uuid, new PlayerData()).setAddedValue(addedValue);
    }

    public static void addAddedValue(UUID uuid, int addedValue){
        setAddedValue(uuid, getAddedValue(uuid) + addedValue);
    }


    public static void resetPlayerData(){
        masterPlayerData.clear();
    }

    public static HashMap<UUID, PlayerData> getMasterPlayerData(){
        return masterPlayerData;
    }

    public static boolean isPlayerLoaded(UUID uuid) {
        return masterPlayerData.containsKey(uuid);
    }


}
