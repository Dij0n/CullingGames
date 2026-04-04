package dijon.jamieGamies.placeholders;

import dijon.jamieGamies.api.BasicListener;
import dijon.jamieGamies.data.team.TeamManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Map;

public class VoucherListener extends BasicListener {

    public VoucherListener(){
        super();
    }

    private static final String VOUCHER_PREFIX = "ᴘᴏɪɴᴛ ᴠᴏᴜᴄʜᴇʀ. — ";

    private static final Map<String, Integer> VOUCHER_VALUES = Map.of(
            "TIER 1",        25,
            "TIER 2",        20,
            "TIER 3",        15,
            "TIER 4",        10,
            "TIER 5",         5,
            "SPECIAL GRADE", 50
    );

    @EventHandler(priority = EventPriority.HIGH)
    public void onWorldChange(PlayerChangedWorldEvent event) {
        if (event.getFrom().getEnvironment() != World.Environment.THE_END) return;
        if (event.getPlayer().getWorld().getEnvironment() != World.Environment.NORMAL) return;

        Player player = event.getPlayer();
        PlayerInventory inv = player.getInventory();
        int totalPoints = 0;

        for (int slot = 0; slot < inv.getSize(); slot++) {
            ItemStack item = inv.getItem(slot);
            if (!isVoucher(item)) continue;

            int pointsEach = getVoucherValue(item);
            if (pointsEach == 0) continue;

            totalPoints += pointsEach * item.getAmount();
            inv.setItem(slot, null);
        }

        if (totalPoints > 0) {
            TeamManager.addPointsToPlayersTeam(player, totalPoints);
        }
    }

    private boolean isVoucher(ItemStack item) {
        if (item == null || item.getType() != Material.FLOWER_BANNER_PATTERN) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null || !meta.hasDisplayName()) return false;
        return getVoucherValue(item) > 0;
    }

    private int getVoucherValue(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null || !meta.hasDisplayName()) return 0;

        TextComponent displayNameComp = (TextComponent) meta.displayName();

        String name = displayNameComp.content();
        if (!name.startsWith(VOUCHER_PREFIX)) return 0;

        String suffix = name.substring(VOUCHER_PREFIX.length()).trim();
        return VOUCHER_VALUES.getOrDefault(suffix, 0);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onAnvilPrepare(PrepareAnvilEvent event) {
        AnvilInventory inv = event.getInventory();

        for (ItemStack item : new ItemStack[]{inv.getFirstItem(), inv.getSecondItem()}) {
            if (item != null && item.getType() == Material.FLOWER_BANNER_PATTERN) {
                event.setResult(null);
                return;
            }
        }
    }
}
