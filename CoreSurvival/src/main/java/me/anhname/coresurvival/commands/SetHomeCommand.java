package me.anhname.coresurvival.commands;

import me.anhname.coresurvival.CoreSurvival;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SetHomeCommand implements CommandExecutor {

    private final CoreSurvival plugin;

    public SetHomeCommand(CoreSurvival plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Lenh nay chi dung cho player!");
            return true;
        }

        Player player = (Player) sender;

        Location loc = player.getLocation();
        String path = "homes." + player.getUniqueId();

        plugin.getConfig().set(path + ".world", loc.getWorld().getName());
        plugin.getConfig().set(path + ".x", loc.getX());
        plugin.getConfig().set(path + ".y", loc.getY());
        plugin.getConfig().set(path + ".z", loc.getZ());
        plugin.getConfig().set(path + ".yaw", loc.getYaw());
        plugin.getConfig().set(path + ".pitch", loc.getPitch());

        plugin.saveConfig();

        player.sendMessage("§aDa dat nha thanh cong!");
        return true;
    }
}