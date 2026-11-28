package ringoame196.invalidtnt;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class InvalidTNT extends JavaPlugin {

    public static  JavaPlugin plugin;
    public events events;
    @Override
    public void onEnable() {
        // Plugin startup logic

        plugin = this;
        this.events = new events();
        Bukkit.getPluginManager().registerEvents(this.events, this);

        super.onEnable();

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        super.onDisable();
    }
}
