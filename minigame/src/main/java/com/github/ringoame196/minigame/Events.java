package com.github.ringoame196.minigame;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class Events implements Listener {
    @EventHandler
    public void onPlayerJoinEvent(PlayerJoinEvent e) {
        Player player = e.getPlayer();
        World world = Bukkit.getWorld("world");
        Location lobby = world.getSpawnLocation();//worldのスポーンポイントを取得
        player.teleport(lobby);
        e.setJoinMessage(ChatColor.YELLOW + player.getName() + "さんがサーバーに参加しました");
        player.sendMessage(ChatColor.AQUA + "[Welcome] " + player.getName() + "さんようこそ！");
    }
}