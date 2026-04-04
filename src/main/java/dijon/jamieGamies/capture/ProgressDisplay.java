package dijon.jamieGamies.capture;

import dijon.jamieGamies.data.team.CTeam;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;

import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.entity.Display;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.TextDisplay;
import org.bukkit.util.Transformation;

import java.util.*;

public class ProgressDisplay {

    private final TextDisplay display;
    private final int length;

    private final static String barChar = "❚\uDAFF\uDFFF";

    private TextColor restColor;

    public ProgressDisplay(Location location, int length, TextColor restColor) {
        this.length = length;
        this.restColor = restColor;

        this.display = (TextDisplay) location.getWorld().spawnEntity(location, EntityType.TEXT_DISPLAY);

        display.setBillboard(Display.Billboard.CENTER);
        display.setSeeThrough(true);
        display.setShadowed(true);
        display.setDefaultBackground(false);
        display.setBackgroundColor(Color.fromARGB(0, 1, 1, 1));

        Transformation transformation = display.getTransformation();
        transformation.getScale().set(2.5);
        display.setTransformation(transformation);


        update();
    }

    public void updateHelper(Map<CTeam, Double> teams){
        LinkedHashMap<TextColor, Double> newMap = new LinkedHashMap<>();
        List<Map.Entry<CTeam, Double>> teamList = new ArrayList<>(teams.entrySet().stream().toList());

        teamList.sort(Map.Entry.comparingByValue());

        for(Map.Entry<CTeam, Double> entry : teamList){
            newMap.put(TextColor.color(entry.getKey().getColor()), entry.getValue());
        }

        update(newMap);
    }

    public void update(LinkedHashMap<TextColor, Double> segments) {
        int used = 0;

        Map<TextColor, Integer> computed = new LinkedHashMap<>();

        for (Map.Entry<TextColor, Double> entry : segments.entrySet()) {
            int amount = (int) Math.round(entry.getValue() * length);
            computed.put(entry.getKey(), amount);
        }

        TextComponent.Builder builder = Component.text();

        for (Map.Entry<TextColor, Integer> entry : computed.entrySet()) {
            TextColor color = entry.getKey();
            int amount = Math.min(entry.getValue(), length - used);

            for (int i = 0; i < amount; i++) {
                builder.append(Component.text(barChar).color(color));
            }

            used += amount;
            if (used >= length) break;
        }

        int remaining = length - used;
        for (int i = 0; i < remaining; i++) {
            builder.append(Component.text(barChar).color(restColor));
        }

        display.text(builder.build());
    }

    public void update(double progress, TextColor color) {
        LinkedHashMap<TextColor, Double> map = new LinkedHashMap<>();
        map.put(color, progress);
        update(map);
    }

    public void update() {
        TextComponent.Builder builder = Component.text();

        for (int i = 0; i < length; i++) {
            builder.append(Component.text("|").color(restColor));
        }

        display.text(builder.build());
    }

    public void setRestColor(TextColor restColor) {
        this.restColor = restColor;
    }

    public void kill() {
        if (display != null && !display.isDead()) {
            display.remove();
        }
    }

    public TextDisplay getDisplay() {
        return display;
    }
}