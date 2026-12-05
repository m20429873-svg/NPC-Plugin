package me.velora.npc;

import org.bukkit.plugin.java.JavaPlugin;

public class VeloraNPC extends JavaPlugin {

    private static VeloraNPC instance;

    @Override
    public void onEnable() {
        instance = this;

        getLogger().info("VeloraNPC Enabled!");
        getLogger().info("NPC System Started Successfully!");
    }

    @Override
    public void onDisable() {
        getLogger().info("VeloraNPC Disabled!");
    }

    public static VeloraNPC getInstance() {
        return instance;
    }
          }
