package dijon.jamieGamies.kills.awesome;

import dijon.jamieGamies.JamieGamies;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;

public class PointRunnable extends BukkitRunnable {

    TextDisplay textDisplay;
    //ArmorStand marker;
    byte opValue;
    Vector finalTranslation;

    public PointRunnable(TextDisplay textDisplay){
        this.textDisplay = textDisplay;
        finalTranslation = getRandomVector().multiply(1.2);

        runTaskTimer(JamieGamies.INSTANCE, 0, 1);
    }


    @Override
    public void run() {

        opValue = textDisplay.getTextOpacity();
        opValue -= 5;

        textDisplay.setTextOpacity(opValue);
        textDisplay.setInterpolationDuration(1);
        textDisplay.setInterpolationDelay(0);

        Transformation currentTransform = textDisplay.getTransformation();

        Vector curToFinal = finalTranslation.clone().subtract(Vector.fromJOML(currentTransform.getTranslation()));

        curToFinal.multiply(0.3);

        currentTransform.getTranslation().set(currentTransform.getTranslation().add(curToFinal.toVector3f()));

        textDisplay.setTransformation(currentTransform);

        if((opValue & 0xFF) <= 5){
            textDisplay.remove();
            cancel();
        }

    }


    public Vector getRandomVector(){
        //---Vector magic to get random launch angle---
        Vector line = new Vector(1, 0, 0);
        Vector axis = new Vector(0, 0, 1);

        double random = Math.random() * Math.PI/2;

        line.rotateAroundAxis(axis, random);

        return line;
        //---Vector magic to get random launch angle---
    }

}