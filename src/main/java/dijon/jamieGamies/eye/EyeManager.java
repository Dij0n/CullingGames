package dijon.jamieGamies.eye;

import dijon.jamieGamies.JamieGamies;
import net.kyori.adventure.text.Component;
import org.bukkit.*;
import org.bukkit.entity.Display;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.entity.ItemMergeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Transformation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class EyeManager {


    public static Location eyeLoc;

    public static ItemDisplay eyePupilDisplay;
    public static ItemDisplay eyeLidDisplay;
    public static TextDisplay angleLoc;
    public static TextDisplay pitchLoc;

    public static EyeRunnable eyeRunnable;

    public static void initialize(){
        eyeLoc = new Location(JamieGamies.mainWorld, 0.5, 122.5, -17.5);
        eyeLoc.getChunk().load();
        removeCurrentDisplays();
        setupEyeDisplay();
        eyeRunnable = new EyeRunnable(eyePupilDisplay, eyeLidDisplay, angleLoc, pitchLoc);
        eyeRunnable.runTaskTimer(JamieGamies.INSTANCE, 0, 1);
    }

    private static void removeCurrentDisplays(){
        for(ItemDisplay itemDisplay : eyeLoc.getNearbyEntitiesByType(ItemDisplay.class, 5, 5, 5)){
            itemDisplay.remove();
        }
        for(TextDisplay textDisplay : eyeLoc.getNearbyEntitiesByType(TextDisplay.class, 3, 3, 3)){
            textDisplay.remove();
        }
    }

    private static void setupEyeDisplay(){

        eyePupilDisplay = (ItemDisplay) JamieGamies.mainWorld.spawnEntity(eyeLoc, EntityType.ITEM_DISPLAY);
        ItemStack eyeItem = new ItemStack(Material.LEATHER_HORSE_ARMOR);
        ItemMeta meta = eyeItem.getItemMeta();
        meta.setItemModel(new NamespacedKey("minecraft", "bigeye_pupil"));
        eyeItem.setItemMeta(meta);
        eyePupilDisplay.setItemStack(eyeItem);

        Transformation transformation = eyePupilDisplay.getTransformation();
        transformation.getScale().set(2);
        eyePupilDisplay.setTransformation(transformation);

        eyeLidDisplay = (ItemDisplay) JamieGamies.mainWorld.spawnEntity(eyeLoc, EntityType.ITEM_DISPLAY);
        eyeItem = new ItemStack(Material.LEATHER_HORSE_ARMOR);
        meta = eyeItem.getItemMeta();
        meta.setItemModel(new NamespacedKey("minecraft", "bigeye_lid"));
        eyeItem.setItemMeta(meta);
        eyeLidDisplay.setItemStack(eyeItem);

        transformation = eyeLidDisplay.getTransformation();
        transformation.getScale().set(2);
        eyeLidDisplay.setTransformation(transformation);

        angleLoc = (TextDisplay) JamieGamies.mainWorld.spawnEntity(eyeLoc, EntityType.TEXT_DISPLAY);
        angleLoc.setBackgroundColor(Color.fromARGB(0, 0, 0, 0));
        angleLoc.setBillboard(Display.Billboard.VERTICAL);
        angleLoc.text(Component.text("initial"));
        transformation = angleLoc.getTransformation();
        transformation.getTranslation().set(0, 6, 0);
        transformation.getScale().set(7);
        angleLoc.setTransformation(transformation);

        pitchLoc = (TextDisplay) JamieGamies.mainWorld.spawnEntity(eyeLoc, EntityType.TEXT_DISPLAY);
        pitchLoc.setBackgroundColor(Color.fromARGB(0, 0, 0, 0));
        pitchLoc.setBillboard(Display.Billboard.VERTICAL);
        pitchLoc.text(Component.text("initial"));
        transformation = pitchLoc.getTransformation();
        transformation.getTranslation().set(0, 4.5, 0);
        transformation.getScale().set(5);
        pitchLoc.setTransformation(transformation);
    }

    public static void disable(){
        eyeRunnable.cancel();
        eyePupilDisplay.remove();
        eyeLidDisplay.remove();
        angleLoc.remove();
        pitchLoc.remove();
    }

}
