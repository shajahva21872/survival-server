package me.anhname.coresurvival.commands;

import me.anhname.coresurvival.CoreSurvival;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.UUID;

public class TpaCommand implements CommandExecutor {

    // Lưu request: người nhận -> người gửi
    public static final HashMap<UUID, UUID> requests = new HashMap<>();
    private final CoreSurvival plugin;

    public TpaCommand(CoreSurvival plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Lenh nay chi dung cho player!");
            return true;
        }

        if (args.length != 1) {
            sender.sendMessage("§cDung: /tpa <player>");
            return true;
        }

        Player from = (Player) sender;
        Player to = Bukkit.getPlayer(args[0]);

        if (to == null || !to.isOnline()) {
            from.sendMessage("§cNguoi choi khong online!");
            return true;
        }

        if (to.equals(from)) {
            from.sendMessage("§cKhong the tpa chinh minh!");
            return true;
        }

        requests.put(to.getUniqueId(), from.getUniqueId());

        from.sendMessage("§aDa gui yeu cau teleport toi §e" + to.getName());
        to.sendMessage("§e" + from.getName() + " §amuon teleport toi ban.");
        to.sendMessage("§aDung §e/tpaccept §ade dong y.");

        return true;
    }
}