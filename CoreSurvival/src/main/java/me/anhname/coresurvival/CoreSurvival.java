import me.anhname.coresurvival.listeners.TeleportListener;
import me.anhname.coresurvival.listeners.QuitListener;
import me.anhname.coresurvival.commands.TpaCommand;
import me.anhname.coresurvival.commands.TpAcceptCommand;
import me.anhname.coresurvival.listeners.DeathListener;
import me.anhname.coresurvival.listeners.JoinListener;
import org.bukkit.Bukkit;
import me.anhname.coresurvival.commands.SetSpawnCommand;
import me.anhname.coresurvival.commands.SpawnCommand;
import me.anhname.coresurvival.commands.SetHomeCommand;
import me.anhname.coresurvival.commands.HomeCommand;
package me.anhname.coresurvival;

import org.bukkit.plugin.java.JavaPlugin;

public class CoreSurvival extends JavaPlugin {

    private static CoreSurvival instance;

    @Override
    public void onEnable() {
        instance = this;

        // Tạo config nếu chưa có
        saveDefaultConfig();
       // Register commands
    getCommand("sethome").setExecutor(new SetHomeCommand(this));
    getCommand("home").setExecutor(new HomeCommand(this));
    getCommand("spawn").setExecutor(new SpawnCommand(this));
    getCommand("setspawn").setExecutor(new SetSpawnCommand(this));
    Bukkit.getPluginManager().registerEvents(new JoinListener(this), this);
    getCommand("back").setExecutor(new BackCommand(this));
    Bukkit.getPluginManager().registerEvents(new DeathListener(this), this);
    getCommand("tpa").setExecutor(new TpaCommand(this));
    getCommand("tpaccept").setExecutor(new TpAcceptCommand());
    Bukkit.getPluginManager().registerEvents(new TeleportListener(this), this);
    Bukkit.getPluginManager().registerEvents(new QuitListener(), this);

    getLogger().info("CoreSurvival da bat!");
    }

    @Override
    public void onDisable() {
        getLogger().info("CoreSurvival da tat!");
    }

    public static CoreSurvival getInstance() {
        return instance;
    }
}