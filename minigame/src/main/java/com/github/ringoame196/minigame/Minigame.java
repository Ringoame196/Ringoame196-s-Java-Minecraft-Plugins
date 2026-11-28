package com.github.ringoame196.minigame;

import com.github.ringoame196.minigame.Commands.lobby;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class Minigame extends JavaPlugin {
    private static JavaPlugin plugin;
    private Events events;
    @Override
    public void onEnable() {
        // Plugin startup logic
        this.events = new Events();
        getCommand("lobby").setExecutor(new lobby());
        Bukkit.getPluginManager().registerEvents(this.events,this);

        super.onEnable();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        super.onDisable();
    }
    public static JavaPlugin getPlugin(){return plugin;}
}
