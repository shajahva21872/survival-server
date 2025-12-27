package me.anhname.coresurvival.listeners;

import me.anhname.coresurvival.CoreSurvival;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.entity.Player;

public class TeleportListener implements Listener {

    private final CoreSurvival plugin;

    public TeleportListener(CoreSurvival plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onTeleport(PlayerTeleportEvent event) {
        Player player = event.getPlayer();

        // Chỉ lưu khi teleport bằng lệnh / plugin (không lưu portal)
        if (event.getCause() == PlayerTeleportEvent.TeleportCause.COMMAND
                || event.getCause() == PlayerTeleportEvent.TeleportCause.PLUGIN) {

            Location from = event.getFrom();
            String path = "back." + player.getUniqueId();

            plugin.getConfig().set(path + ".world", from.getWorld().getName());
            plugin.getConfig().set(path + ".x", from.getX());
            plugin.getConfig().set(path + ".y", from.getY());
            plugin.getConfig().set(path + ".z", from.getZ());
            plugin.getConfig().set(path + ".yaw", from.getYaw());
            plugin.getConfig().set(path + ".pitch", from.getPitch());
            plugin.saveConfig();
        }
    }
}