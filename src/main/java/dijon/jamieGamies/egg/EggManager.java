package dijon.jamieGamies.egg;

import dijon.jamieGamies.JamieGamies;
import dijon.jamieGamies.api.helpers.TextHelper;
import dijon.jamieGamies.data.team.CTeam;
import dijon.jamieGamies.data.team.TeamManager;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class EggManager {

    public static void initialize(){
        ClockAlignedTask.start(JamieGamies.INSTANCE, ()->{
            Player player = getEggHolder();
            if(player == null) {
                for (Player other : Bukkit.getOnlinePlayers()) {
                    TextHelper.sendEggMessage(other, "The *Dragon Egg's* points have gone unclaimed...");
                }
                return;
            }

            CTeam cTeam = TeamManager.getTeamOfPlayer(player.getUniqueId());

            TeamManager.addPointsToTeam(TeamManager.getTeamOfPlayer(player.getUniqueId()), 15);

            player.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 6000, 0));

            for(Player other : Bukkit.getOnlinePlayers()){
                TextHelper.sendEggMessage(other, "**" + player.getName() + "** has earned **15 Points** for **" + cTeam.getName() + "** with the power of the *Dragon Egg!*");
            }

        });
    }


    public static Player getEggHolder(){
        for(Player player : Bukkit.getOnlinePlayers()){
            if(player.getInventory().contains(Material.DRAGON_EGG) && player.getWorld().equals(JamieGamies.mainWorld)){
                return player;
            }
        }
        return null;
    }
}
