package me.velora.npc;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class NPCCommand implements CommandExecutor {

    private final NPCManager manager;

    public NPCCommand(NPCManager manager) {
        this.manager = manager;
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("This command is for players only!");
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            player.sendMessage("§6/npc count");
            return true;
        }

        if (args[0].equalsIgnoreCase("count")) {
            int count = manager.getPlayersInWorld(
                    player.getWorld().getName()
            );

            player.sendMessage("§aPlayers in this world: §e" + count);
            return true;
        }

        player.sendMessage("§cUnknown command!");
        return true;
    }
    }
