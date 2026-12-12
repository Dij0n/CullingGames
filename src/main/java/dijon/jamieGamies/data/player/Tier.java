package dijon.jamieGamies.data.player;

import java.util.ArrayList;
import java.util.List;

public enum Tier {
    TIER_1("tier1"),
    TIER_2("tier2"),
    TIER_3("tier3"),
    TIER_4("tier4"),
    TIER_5("tier5"),
    SPECIAL("tiersg");

    final String luckGroup;

    Tier(String s){
        this.luckGroup = s;
    }

    public String getLuckGroup() {
        return luckGroup;
    }

    public static Tier stringToTier(String s){
        for(Tier tier : Tier.values()){
            if(s.equals(tier.toString())){
                return tier;
            }
        }
        return TIER_5;
    }

    public static List<String> tierNames(){
        List<String> names = new ArrayList<>();
        for(Tier tier : Tier.values()){
            names.add(tier.toString());
        }
        return names;
    }

}

