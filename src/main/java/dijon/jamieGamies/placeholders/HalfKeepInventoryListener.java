package dijon.jamieGamies.placeholders;

import dijon.jamieGamies.api.BasicListener;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ArmorMeta;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class HalfKeepInventoryListener extends BasicListener {

    public HalfKeepInventoryListener(){
        super();
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        PlayerInventory inv = player.getInventory();

        event.getDrops().clear();
        event.setKeepInventory(true);

        List<ItemStack> toDrop = new ArrayList<>();

        for (int slot = 9; slot <= 35; slot++) {
            ItemStack item = inv.getItem(slot);
            if (item != null) {
                toDrop.add(item.clone());
                inv.setItem(slot, null);
            }
        }

        for (int slot = 0; slot <= 8; slot++) {
            ItemStack item = inv.getItem(slot);
            if (item != null && item.getType() == Material.DRAGON_EGG) {
                toDrop.add(item.clone());
                inv.setItem(slot, null);
            }
        }

        ItemStack offhand = inv.getItemInOffHand();
        if (offhand != null && offhand.getType() == Material.DRAGON_EGG) {
            toDrop.add(offhand.clone());
            inv.setItemInOffHand(null);
        }

        ItemStack[] armor = inv.getArmorContents();
        for (ItemStack piece : armor) {
            if (piece == null) continue;

            ItemMeta meta = piece.getItemMeta();
            if (meta instanceof Damageable damageable) {
                int maxDurability = piece.getType().getMaxDurability();
                if (maxDurability > 0) {
                    int remaining = maxDurability - damageable.getDamage();
                    int newDamage = damageable.getDamage() + (remaining / 2);
                    damageable.setDamage(Math.min(newDamage, maxDurability));
                    piece.setItemMeta(meta);
                }
            }
        }
        inv.setArmorContents(armor);

        event.getDrops().addAll(toDrop);
    }
}
