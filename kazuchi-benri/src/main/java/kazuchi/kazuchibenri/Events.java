package kazuchi.kazuchibenri;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

import java.io.File;

public class Events implements Listener {

    @EventHandler
    public void onPlayerInteractEvent(PlayerInteractEvent e){
        if(e.getItem().getType().equals(Material.SLIME_BALL)&&e.getItem().getItemMeta().getDisplayName().equals("NEWリロード")){
            String pas = System.getProperty("user.dir")+"\\plugins\\Skript\\scripts";
            File folder = new File(pas);
            File[] files = folder.listFiles();

            Player player = e.getPlayer();

            if (files == null || files.length == 0) {
                player.sendMessage(ChatColor.RED+"Skriptファイルが見つかりませんでした");
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BELL,1,1);
                return;
            }

            File newestFile = null;
            for (File file : files) {
                if (!file.getName().startsWith("-")&&file.getName().endsWith(".sk")) { // 最初の文字が "-" (ハイフン) のファイルを除外した上で.skの拡張子
                    if (newestFile == null || file.lastModified() > newestFile.lastModified()) {
                        newestFile = file;
                    }
                }
            }
            if (newestFile != null) {
                Bukkit.dispatchCommand(player,"skript reload "+newestFile.getName());

                player.playSound(player.getLocation(), Sound.BLOCK_ANVIL_USE,1,1);

                player.sendMessage();
                player.sendMessage(ChatColor.AQUA+"最新のSkriptの「"+newestFile.getName()+"」をリロードします");
            } else {
                player.sendMessage(ChatColor.RED+"Skriptファイルが見つかりませんでした");
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BELL,1,1);
            }
        }
    }

}
