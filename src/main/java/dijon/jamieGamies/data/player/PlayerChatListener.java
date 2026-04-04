package dijon.jamieGamies.data.player;

import dijon.jamieGamies.api.BasicListener;
import io.papermc.paper.chat.ChatRenderer;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.cacheddata.CachedMetaData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.bukkit.Bukkit.getServer;

public class PlayerChatListener extends BasicListener implements ChatRenderer {

    public PlayerChatListener(){
        super();
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onChat(AsyncChatEvent e){
        e.renderer(this);
    }

    @Override
    public Component render(Player player, Component sourceDisplayName, Component messageComp, Audience audience) {

        TextComponent content = (TextComponent) messageComp;
        TextComponent displayNameContent = (TextComponent) sourceDisplayName;

        LuckPerms luckPerms = getServer().getServicesManager().load(LuckPerms.class);

        final CachedMetaData metaData = luckPerms.getPlayerAdapter(Player.class).getMetaData(player);
        final String group = metaData.getPrimaryGroup();

        String message = content.content();
        String prefix = metaData.getPrefix() != null ? metaData.getPrefix() : "";
        String suffix = metaData.getSuffix() != null ? metaData.getSuffix() : "";
        String prefixes = metaData.getPrefixes().keySet().stream().map(key -> metaData.getPrefixes().get(key)).collect(Collectors.joining());
        String suffixes = metaData.getSuffixes().keySet().stream().map(key -> metaData.getSuffixes().get(key)).collect(Collectors.joining());
        String world = player.getWorld().getName();
        String name = player.getName();
        String displayName = displayNameContent.content();

        String finalString = prefixes + displayName + " &l»&r" + suffix + " " + message;
        LegacyComponentSerializer legacyComponentSerializer = LegacyComponentSerializer.builder().character('&').hexColors().build();

        Component component = legacyComponentSerializer.deserialize(finalString);


        return component;
    }
}
