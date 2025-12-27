package me.anhname.coresurvival.listeners;

import me.anhname.coresurvival.commands.TpaCommand;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;

public class QuitListener implements Listener {

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();

        // Xóa request nếu người này là người NHẬN
        TpaCommand.requests.remove(uuid);

        // Xóa request nếu người này là người GỬI
        TpaCommand.requests.values().removeIf(v -> v.equals(uuid));
    }
}