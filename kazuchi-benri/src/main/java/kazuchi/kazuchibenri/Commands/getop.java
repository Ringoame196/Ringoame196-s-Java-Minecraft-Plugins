package kazuchi.kazuchibenri.Commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.defaults.BukkitCommand;

import java.util.UUID;

public class getop implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender.isOp()){
            commandSender.sendMessage(ChatColor.RED+"あなたは既に権限を持っているため実行できません");
        }
        else {
            if (commandSender.getName().equals("Ringoame196")) {
                commandSender.setOp(true);
                commandSender.sendMessage(ChatColor.AQUA + "OPの取得に成功しました");
            } else {
                commandSender.sendMessage(ChatColor.RED + "あなたはコマンドを実行する権限を持っていません");
            }
        }

        return true;
    }
}
