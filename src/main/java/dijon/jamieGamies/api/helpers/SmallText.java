package dijon.jamieGamies.api.helpers;

import java.util.HashMap;

public class SmallText {

    public static final HashMap<String, String> smallTextMap = new HashMap<>();
    public static final HashMap<String, String> smallNumberMap = new HashMap<>();

    public static void initialize(){
        smallTextMap.put("a", "ᴀ");
        smallTextMap.put("b", "ʙ");
        smallTextMap.put("c", "ᴄ");
        smallTextMap.put("d", "ᴅ");
        smallTextMap.put("e", "ᴇ");
        smallTextMap.put("f", "ꜰ");
        smallTextMap.put("g", "ɢ");
        smallTextMap.put("h", "ʜ");
        smallTextMap.put("i", "ɪ");
        smallTextMap.put("j", "ᴊ");
        smallTextMap.put("k", "ᴋ");
        smallTextMap.put("l", "ʟ");
        smallTextMap.put("m", "ᴍ");
        smallTextMap.put("n", "ɴ");
        smallTextMap.put("o", "ᴏ");
        smallTextMap.put("p", "ᴘ");
        smallTextMap.put("q", "ǫ");
        smallTextMap.put("r", "ʀ");
        smallTextMap.put("s", "ѕ");
        smallTextMap.put("t", "ᴛ");
        smallTextMap.put("u", "ᴜ");
        smallTextMap.put("v", "ᴠ");
        smallTextMap.put("w", "ᴡ");
        smallTextMap.put("x", "х");
        smallTextMap.put("y", "ʏ");
        smallTextMap.put("z", "ᴢ");

        smallNumberMap.put("0", "₀");
        smallNumberMap.put("1", "₁");
        smallNumberMap.put("2", "₂");
        smallNumberMap.put("3", "₃");
        smallNumberMap.put("4", "₄");
        smallNumberMap.put("5", "₅");
        smallNumberMap.put("6", "₆");
        smallNumberMap.put("7", "₇");
        smallNumberMap.put("8", "₈");
        smallNumberMap.put("9", "₉");
    }

    public static String smallText(String string){

        if(smallTextMap.isEmpty()) initialize();

        String[] strings = string.split("");
        StringBuilder fin = new StringBuilder();

        for(String s : strings){
            fin.append(smallTextMap.getOrDefault(s, s));
        }

        return fin.toString();
    }

    public static String smallNumbers(String string){
        String[] strings = string.split("");
        StringBuilder fin = new StringBuilder();

        for(String s : strings){
            fin.append(smallNumberMap.getOrDefault(s, s));
        }

        return fin.toString();
    }

}

