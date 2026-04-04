package dijon.jamieGamies.api.helpers;

import dijon.jamieGamies.data.team.CTeam;
import dijon.jamieGamies.data.team.TeamManager;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextHelper {

    public static void sendColoredMessage(Player audience, String markdown, TextColor textColor) {
        sendMessage(textColor, audience, markdown, true);
        audience.playSound(audience, Sound.BLOCK_NOTE_BLOCK_CHIME, 1, 1.2F);
    }

    public static void sendAffMessage(Player audience, String markdown) {
        sendMessage(TextColor.color(0xFF6E), audience, "✔ " + markdown, true);
        audience.playSound(audience, Sound.BLOCK_NOTE_BLOCK_BIT, 1, 1.5F);
    }

    public static void sendEggMessage(Player audience, String markdown) {
        sendMessage(TextColor.color(0xB63AFF), audience, "✔ " + markdown, true);
        audience.playSound(audience, Sound.ENTITY_PARROT_IMITATE_ENDER_DRAGON, 1, 1.5F);
    }

    public static void sendNegMessage(Player audience, String markdown) {
        sendMessage(TextColor.color(0xFF214B), audience, "❌ " + markdown, true);
        audience.playSound(audience, Sound.BLOCK_NOTE_BLOCK_DIDGERIDOO, 1, 0.5F);
    }

    public static void sendAnnouncementMessage(String markdown) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            sendMessage(TextColor.color(0x2760FB), player, "~~----------------------------~~");
            sendMessage(TextColor.color(0x4AFDE9), player, "  \uD83D\uDEA8 fairy announcement! \uD83D\uDEA8", true);
            sendMessage(TextColor.color(0x68FDC1), player, "     ");
            sendMessage(TextColor.color(0x68FDC1), player, "    " + markdown);
            sendMessage(TextColor.color(0x68FDC1), player, "     ");
            sendMessage(TextColor.color(0x2760FB), player, "~~----------------------------~~");
            player.playSound(player, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 1, 1);
        }
    }

    public static void sendEvilAnnouncementMessage(String markdown) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            sendMessage(TextColor.color(0xBF292D), player, "~~----------------------------~~");
            sendMessage(TextColor.color(0x040404), player, "  \uD83D\uDEA8 gamemaster announcement... \uD83D\uDEA8", true);
            sendMessage(TextColor.color(0x4F1415), player, "     ");
            sendMessage(TextColor.color(0xFF1010), player, "    " + markdown);
            sendMessage(TextColor.color(0x4F1415), player, "     ");
            sendMessage(TextColor.color(0xBF292D), player, "~~----------------------------~~");
            player.playSound(player, Sound.BLOCK_ENDER_CHEST_CLOSE, 1, 0.5f);
            player.playSound(player, Sound.BLOCK_ENDER_CHEST_OPEN, 1, 0.5f);
            player.playSound(player, Sound.ENTITY_ENDERMAN_AMBIENT, 1, 0.3f);
            player.playSound(player, Sound.ENTITY_ENDERMAN_AMBIENT, 1, 1.5f);
        }
    }

    public static void sendMessage(TextColor col, Audience audience, String markdown){
        sendMessage(col, audience, markdown, false);
    }

    public static void sendMessage(TextColor col, Audience audience, String markdown, boolean smallText) {
        if(smallText){
            markdown = SmallText.smallText(markdown);
        }
        Component message = parseMarkdown(markdown, col);
        audience.sendMessage(message);
    }

    private static Component parseMarkdown(String text, TextColor baseColor) {
        Component result = Component.empty();

        Pattern pattern = Pattern.compile(
                "\\*\\*(.+?)\\*\\*|" +
                        "\\*(.+?)\\*|" +
                        "__(.+?)__|" +
                        "~~(.+?)~~|" +
                        "`(.+?)`|" +
                        "@(.+?)@"
        );

        Matcher matcher = pattern.matcher(text);
        int lastEnd = 0;

        while (matcher.find()) {
            if (matcher.start() > lastEnd) {
                String plainText = text.substring(lastEnd, matcher.start());
                result = result.append(Component.text(plainText).color(baseColor));
            }

            Component styledComponent = getComponent(baseColor, matcher);

            if (styledComponent != null) {
                result = result.append(styledComponent);
            }

            lastEnd = matcher.end();
        }

        if (lastEnd < text.length()) {
            result = result.append(Component.text(text.substring(lastEnd)).color(baseColor));
        }

        return result;
    }

    private static @Nullable Component getComponent(TextColor baseColor, Matcher matcher) {
        Component styledComponent = null;

        if (matcher.group(1) != null) {
            styledComponent = Component.text(matcher.group(1))
                    .color(baseColor)
                    .decoration(TextDecoration.BOLD, true);
        } else if (matcher.group(2) != null) {
            styledComponent = Component.text(matcher.group(2))
                    .color(baseColor)
                    .decoration(TextDecoration.ITALIC, true);
        } else if (matcher.group(3) != null) {
            styledComponent = Component.text(matcher.group(3))
                    .color(baseColor)
                    .decoration(TextDecoration.UNDERLINED, true);
        } else if (matcher.group(4) != null) {
            styledComponent = Component.text(matcher.group(4))
                    .color(baseColor)
                    .decoration(TextDecoration.STRIKETHROUGH, true);
        } else if (matcher.group(5) != null) {
            styledComponent = Component.text(matcher.group(5))
                    .color(TextColor.color(0xAAAAAA))
                    .decoration(TextDecoration.BOLD, true);
        } else if (matcher.group(6) != null){
            styledComponent = Component.text(matcher.group(6))
                    .decoration(TextDecoration.OBFUSCATED, true);
        }
        return styledComponent;
    }

    public static String OFFSET(int offset) {
        if (offset < -8192 || offset > 8192) {
            throw new IllegalArgumentException("Offset must be between -8192 and 8192");
        }
        int codepoint = 0xD0000 + offset;
        char[] chars = Character.toChars(codepoint);
        return new String(chars);
    }

    public static void sendTeamMessage(Player player, String message) {
        CTeam cTeam = TeamManager.getTeamOfPlayer(player.getUniqueId());
        for(UUID uuid : cTeam.getPlayers()){
            Player other = Bukkit.getPlayer(uuid);
            if(other == null) continue;

            Component com0 = Component.text("[TEAM] ").color(TextColor.color(cTeam.getColor()));
            Component com05 = Component.text(player.getName()).color(TextColor.color(cTeam.getColor()));
            Component com1 = Component.text(" » ").decorate(TextDecoration.BOLD);
            Component com2 = Component.text(message).decoration(TextDecoration.BOLD, false);

            other.sendMessage(com0.append(com05.append(com1.append(com2))));

        }
    }

    public static void sendGameMasterMessage(Player other, String message) {
        Component com0 = Component.text("[The Gamemaster whispers to you...] ").color(TextColor.color(0xC1464C)).decorate(TextDecoration.ITALIC);
        Component com1 = Component.text(" » ").decorate(TextDecoration.BOLD);
        Component com2 = Component.text(message).color(TextColor.color(0x805359)).decoration(TextDecoration.BOLD, false);

        other.sendMessage(com0.append(com1.append(com2)));
    }


}
