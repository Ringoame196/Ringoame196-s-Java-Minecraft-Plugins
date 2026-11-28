package ringoame196.protectioncommandblock;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class Protectioncommandblock extends JavaPlugin {

    private static JavaPlugin plugin;

    private Events events;
    @Override
    public void onEnable() {
        // Plugin startup logic
        super.onEnable();

        this.events = new Events();
        Bukkit.getPluginManager().registerEvents(this.events , this);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        super.onEnable();
    }

    public static JavaPlugin getPlugin(){
        return  plugin;
    }
}
