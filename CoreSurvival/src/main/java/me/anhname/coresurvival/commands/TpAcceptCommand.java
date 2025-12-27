package me.anhname.coresurvival.commands;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class TpAcceptCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Lenh nay chi dung cho player!");
            return true;
        }

        Player to = (Player) sender;
        UUID fromUUID = TpaCommand.requests.get(to.getUniqueId());

        if (fromUUID == null) {
            to.sendMessage("§cBan khong co yeu cau nao!");
            return true;
        }

        Player from = Bukkit.getPlayer(fromUUID);
        if (from == null || !from.isOnline()) {
            to.sendMessage("§cNguoi gui da offline!");
            TpaCommand.requests.remove(to.getUniqueId());
            return true;
        }

        Location loc = to.getLocation();
        from.teleport(loc);

        from.sendMessage("§aTeleport thanh cong!");
        to.sendMessage("§aDa chap nhan yeu cau teleport.");

        TpaCommand.requests.remove(to.getUniqueId());
        return true;
    }
}