package me.velora.npc;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.ArmorStand;

public class NPCSpawner {

    public ArmorStand spawnNPC(Location location, String name) {
        World world = location.getWorld();

        if (world == null) return null;

        return world.spawn(location, ArmorStand.class, npc -> {
            npc.setCustomName(name);
            npc.setCustomNameVisible(true);
            npc.setGravity(false);
            npc.setInvulnerable(true);
            npc.setVisible(false);
            npc.setBasePlate(false);
            npc.setArms(false);
        });
    }
    }
