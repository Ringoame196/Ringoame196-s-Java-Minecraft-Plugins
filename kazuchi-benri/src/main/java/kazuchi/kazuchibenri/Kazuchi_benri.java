package kazuchi.kazuchibenri;

import kazuchi.kazuchibenri.Commands.getop;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class Kazuchi_benri extends JavaPlugin {

    private  static  JavaPlugin plugin;

    private Events events;

    @Override
    public void onEnable() {
        // Plugin startup logic

        this.events = new Events();
        Bukkit.getPluginManager().registerEvents(this.events, this);


        super.onDisable();

        getCommand("getop").setExecutor(new getop());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        super.onDisable();
    }

    public static  JavaPlugin getPlugin() { return plugin; }
}
