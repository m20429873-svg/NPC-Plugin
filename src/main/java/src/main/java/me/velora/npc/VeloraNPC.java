package me.velora.npc;

import org.bukkit.plugin.java.JavaPlugin;

public class VeloraNPC extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("VeloraNPC has been enabled!");
        getLogger().info("NPC Plugin started successfully.");
    }

    @Override
    public void onDisable() {
        getLogger().info("VeloraNPC has been disabled!");
    }
          }
