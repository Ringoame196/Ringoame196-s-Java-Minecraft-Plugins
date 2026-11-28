package ringoame196.protectioncommandblock;

import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class Events implements Listener {

    @EventHandler
    public void onBlockBreakEvent(BlockBreakEvent e){
        Material block = e.getBlock().getType();
        Player player = e.getPlayer();

        if(block.equals(Material.COMMAND_BLOCK)||block.equals(Material.CHAIN_COMMAND_BLOCK)||block.equals(Material.REPEATING_COMMAND_BLOCK)){
            if(player.isSneaking()==false) {
                e.setCancelled(true);
                player.sendMessage(ChatColor.RED + "[コマンドブロック保護] シフトをしているときのみ破壊可能です");
                player.playSound(player.getLocation(),Sound.BLOCK_NOTE_BLOCK_BELL,1,1);
            }
            else {
                player.sendMessage(ChatColor.GREEN+"[コマンドブロック保護] コマンドブロックを破壊しました");
            }
        }
    }

}
