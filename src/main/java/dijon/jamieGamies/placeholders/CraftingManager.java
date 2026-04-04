package dijon.jamieGamies.placeholders;

import dijon.jamieGamies.api.helpers.SmallText;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Item;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import static org.bukkit.Bukkit.getServer;

public class CraftingManager {

    public static final NamespacedKey key1 = new NamespacedKey("cull", "golden_apple");
    public static final ShapedRecipe recipe1 = new ShapedRecipe(key1, new ItemStack(Material.GOLDEN_APPLE));

    public static ShapedRecipe recipe2;

    public static void initialize(){
        getServer().removeRecipe(key1);

        recipe1.shape("   ", "GAG", "   ");
        recipe1.setIngredient('G', Material.GOLD_INGOT);
        recipe1.setIngredient('A', Material.APPLE);
        getServer().addRecipe(recipe1);

        ItemStack extraPoints = new ItemStack(Material.GHAST_TEAR);
        ItemMeta meta = extraPoints.getItemMeta();
        meta.getPersistentDataContainer().set(new NamespacedKey("cull", "points"), PersistentDataType.BOOLEAN, true);
        meta.addEnchant(Enchantment.BINDING_CURSE,1 , true);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        meta.displayName(Component.text(SmallText.smallText("extra points")).color(TextColor.color(0xffff00)));
        extraPoints.setItemMeta(meta);

        recipe2 = new ShapedRecipe(new NamespacedKey("cull", "pointsrec"), extraPoints);

        recipe2.shape("IPI", "WCB", "GGG");
        recipe2.setIngredient('I', Material.IRON_BLOCK);
        recipe2.setIngredient('P', new RecipeChoice.MaterialChoice(Material.PITCHER_POD, Material.TORCHFLOWER_SEEDS));
        recipe2.setIngredient('G', Material.GOLD_BLOCK);
        recipe2.setIngredient('W', Material.WHEAT);
        recipe2.setIngredient('C', Material.CARROT);
        recipe2.setIngredient('B', Material.BAKED_POTATO);

        getServer().addRecipe(recipe2);
    }

    public static void disable() {
        getServer().removeRecipe(recipe1.getKey());
        getServer().removeRecipe(recipe2.getKey());
    }
}
