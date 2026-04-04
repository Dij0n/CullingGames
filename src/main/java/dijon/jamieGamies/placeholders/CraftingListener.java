package dijon.jamieGamies.placeholders;

import dijon.jamieGamies.JamieGamies;
import dijon.jamieGamies.api.BasicListener;
import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.data.team.TeamManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.*;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.CraftingInventory;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;

public class CraftingListener extends BasicListener {

    public CraftingListener(){
        super();
    }

    @EventHandler
    public void onCraft(CraftItemEvent event) {
        if (!(event.getRecipe() instanceof ShapedRecipe shaped)) return;
        if (!shaped.getKey().equals(CraftingManager.recipe2.getKey())) return;

        if (!isValid(event)) {
            event.setCancelled(true);
            if (event.getWhoClicked() instanceof Player player) {
                TextHelper.sendNegMessage(player, "You need exactly 64 wheat, 64 carrots, and 64 baked potatoes!");
            }
            return;
        }

        Player player = (Player) event.getWhoClicked();

        if (event.isShiftClick()) {
            event.setCancelled(true);

            ItemStack result = event.getInventory().getResult().clone();
            if (!player.getInventory().addItem(result).isEmpty()) {
                player.getWorld().dropItemNaturally(player.getLocation(), result);
            }

            Bukkit.getScheduler().runTaskLater(JamieGamies.INSTANCE, () -> {
                CraftingInventory inv = player.getOpenInventory().getTopInventory() instanceof CraftingInventory ci ? ci : null;
                if (inv == null) return;

                ItemStack[] matrix = inv.getMatrix();
                if (matrix[3] != null && matrix[3].getType() == Material.WHEAT) matrix[3] = null;
                if (matrix[4] != null && matrix[4].getType() == Material.CARROT) matrix[4] = null;
                if (matrix[5] != null && matrix[5].getType() == Material.BAKED_POTATO) matrix[5] = null;

                inv.setMatrix(matrix);
                player.updateInventory();
            }, 1L);

            return;
        }

        Bukkit.getScheduler().runTaskLater(JamieGamies.INSTANCE, () -> {
            CraftingInventory inv = player.getOpenInventory().getTopInventory() instanceof CraftingInventory ci ? ci : null;
            if (inv == null) return;

            ItemStack[] matrix = inv.getMatrix();
            if (matrix[3] != null && matrix[3].getType() == Material.WHEAT) matrix[3] = null;
            if (matrix[4] != null && matrix[4].getType() == Material.CARROT) matrix[4] = null;
            if (matrix[5] != null && matrix[5].getType() == Material.BAKED_POTATO) matrix[5] = null;

            inv.setMatrix(matrix);
            player.updateInventory();
        }, 1L);
    }

    private static boolean isValid(CraftItemEvent event) {
        CraftingInventory inv = event.getInventory();
        ItemStack[] matrix = inv.getMatrix();

        ItemStack wheat = matrix[3];
        ItemStack carrot = matrix[4];
        ItemStack bakedPotato = matrix[5];

        return  wheat != null && wheat.getType() == Material.WHEAT && wheat.getAmount() == 64 &&
                carrot != null && carrot.getType() == Material.CARROT && carrot.getAmount() == 64 &&
                bakedPotato != null && bakedPotato.getType() == Material.BAKED_POTATO && bakedPotato.getAmount() == 64;
    }

    @EventHandler
    public void onRightClick(PlayerInteractEvent e){
        Player player = e.getPlayer();
        ItemStack item = e.getItem();

        if(!e.getAction().isRightClick()) return;

        if (item != null && item.getType() == Material.GHAST_TEAR && item.hasItemMeta()) {
            ItemMeta meta = item.getItemMeta();
            if(meta == null) return;
            if(meta.getPersistentDataContainer().has(new NamespacedKey("cull", "points"))) {

                TeamManager.addPointsToTeam(TeamManager.getTeamOfPlayer(player.getUniqueId()), 5);

                item.setAmount(item.getAmount() - 1);
                player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
                player.getWorld().spawnParticle(Particle.DUST, player.getLocation(), 100, 0.5D, 0.5D, 0.5D, new Particle.DustOptions(Color.GREEN, 1.0F));
            }
        }
    }

}
