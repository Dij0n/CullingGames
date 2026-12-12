package dijon.jamieGamies;

import dijon.jamieGamies.commands.*;
import dijon.jamieGamies.data.player.PlayerChatListener;
import dijon.jamieGamies.data.player.PlayerFileManager;
import dijon.jamieGamies.data.player.PlayerJoinListener;
import dijon.jamieGamies.data.team.TeamFileManager;
import dijon.jamieGamies.data.team.TeamManager;
import dijon.jamieGamies.egg.EggManager;
import dijon.jamieGamies.eye.DiscordHandler;
import dijon.jamieGamies.eye.EyeManager;
import dijon.jamieGamies.kills.KillHandler;
import dijon.jamieGamies.money.HUDRunnable;
import dijon.jamieGamies.placeholders.*;
import dijon.jamieGamies.placeholders.challenges.CaptchaModule;
import dijon.jamieGamies.placeholders.challenges.MathModule;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.plugin.java.JavaPlugin;

public final class JamieGamies extends JavaPlugin {

    public static JamieGamies INSTANCE;
    public static World mainWorld;

    public static CaptchaModule captchaModule;
    public static MathModule mathModule;

    @Override
    public void onEnable() {
        INSTANCE = this;

        mainWorld = Bukkit.getWorld("CullingGames");

        PlayerFileManager.initialize();
        TeamManager.initialize();
        TeamFileManager.initialize();
        EyeManager.initialize();
        CraftingManager.initialize();
        EggManager.initialize();

        captchaModule = new CaptchaModule(this);
        captchaModule.start();

        mathModule = new MathModule(this);
        mathModule.start();

        new PlayerJoinListener();
        new PlayerChatListener();
        new KillHandler();
        new DiscordHandler();
        new CraftingListener();
        new HalfKeepInventoryListener();
        new VoucherListener();
        //new CapturePointListener();


        new AnnounceCommand();
        new PointCommand();
        new TeamCommand();
        new TierCommand();
        new TimmyCommand();
        new ValueCommand();
        new TeamMsgCommand();
        new GameMsgCommand();
        new HumanCommand();
        //new CaptureCommand();

        new HUDRunnable().runTaskTimer(JamieGamies.INSTANCE, 0, 1);
        new ScaryRunnable().runTaskTimer(JamieGamies.INSTANCE, 0, 18000);

        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new PapiHandler().register();
        }
    }

    @Override
    public void onDisable() {
        EyeManager.disable();
        PlayerFileManager.saveData();
        TeamFileManager.saveData();
        CraftingManager.disable();
        captchaModule.stop();
        mathModule.stop();
        //CapturePointManager.disable();
    }
}
