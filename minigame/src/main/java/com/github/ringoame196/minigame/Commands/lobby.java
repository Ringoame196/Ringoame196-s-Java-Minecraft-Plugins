package com.github.ringoame196.minigame.Commands;

import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class lobby implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        Player player = (Player) commandSender;
        World world = Bukkit.getWorld("world");
        Location lobby = world.getSpawnLocation();//worldのスポーンポイントを取得
        player.teleport(lobby);
        commandSender.sendMessage(ChatColor.AQUA+"ロビーにテレポートしました");
        player.playSound(player.getLocation(), Sound.BLOCK_NOTE_CHIME,1,1);

        return true;
    }
}
