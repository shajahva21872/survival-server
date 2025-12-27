package me.anhname.coresurvival.commands;

import me.anhname.coresurvival.CoreSurvival;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class BackCommand implements CommandExecutor {

    private final CoreSurvival plugin;

    public BackCommand(CoreSurvival plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Lenh nay chi dung cho player!");
            return true;
        }

        Player player = (Player) sender;
        String path = "back." + player.getUniqueId();

        if (!plugin.getConfig().contains(path)) {
            player.sendMessage("§cKhong co vi tri de quay lai!");
            return true;
        }

        String world = plugin.getConfig().getString(path + ".world");
        double x = plugin.getConfig().getDouble(path + ".x");
        double y = plugin.getConfig().getDouble(path + ".y");
        double z = plugin.getConfig().getDouble(path + ".z");
        float yaw = (float) plugin.getConfig().getDouble(path + ".yaw");
        float pitch = (float) plugin.getConfig().getDouble(path + ".pitch");

        Location backLoc = new Location(Bukkit.getWorld(world), x, y, z, yaw, pitch);
        player.teleport(backLoc);

        player.sendMessage("§aDa quay lai vi tri truoc do!");
        return true;
    }
}