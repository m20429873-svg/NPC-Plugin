package me.velora.npc;

import org.bukkit.configuration.file.FileConfiguration;

public class NPCSettings {

    private final FileConfiguration config;

    public NPCSettings(FileConfiguration config) {
        this.config = config;
    }

    public String getNpcName() {
        return config.getString("npc.name", "&aVelora NPC");
    }

    public String getNpcSkin() {
        return config.getString("npc.skin", "Notch");
    }

    public String getWorldName() {
        return config.getString("npc.world", "world");
    }

    public boolean isNpcEnabled() {
        return config.getBoolean("npc.enabled", true);
    }

    public int getUpdateInterval() {
        return config.getInt("npc.update-interval", 20);
    }
    }
