package me.velora.npc;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class NPCManager {

    public int getPlayersInWorld(String worldName) {
        World world = Bukkit.getWorld(worldName);

        if (world == null) {
            return 0;
        }

        return world.getPlayers().size();
    }

    public String getWorldPlayerCount(String worldName) {
        return String.valueOf(getPlayersInWorld(worldName));
    }
          }
