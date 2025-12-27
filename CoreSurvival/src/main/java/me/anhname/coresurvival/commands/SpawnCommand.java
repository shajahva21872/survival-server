package me.anhname.coresurvival.commands;

import me.anhname.coresurvival.CoreSurvival;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SpawnCommand implements CommandExecutor {

    private final CoreSurvival plugin;

    public SpawnCommand(CoreSurvival plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Lenh nay chi dung cho player!");
            return true;
        }

        Player player = (Player) sender;

        if (!plugin.getConfig().contains("spawn")) {
            player.sendMessage("§cSpawn chua duoc dat!");
            return true;
        }

        String world = plugin.getConfig().getString("spawn.world");
        double x = plugin.getConfig().getDouble("spawn.x");
        double y = plugin.getConfig().getDouble("spawn.y");
        double z = plugin.getConfig().getDouble("spawn.z");
        float yaw = (float) plugin.getConfig().getDouble("spawn.yaw");
        float pitch = (float) plugin.getConfig().getDouble("spawn.pitch");

        Location spawn = new Location(Bukkit.getWorld(world), x, y, z, yaw, pitch);
        player.teleport(spawn);
        player.sendMessage("§aDa ve spawn!");
        return true;
    }
}