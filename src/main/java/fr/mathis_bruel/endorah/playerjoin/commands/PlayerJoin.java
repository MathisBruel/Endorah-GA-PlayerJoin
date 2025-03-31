package fr.mathis_bruel.endorah.playerjoin.commands;


import fr.mathis_bruel.endorah.playerjoin.Main;
import fr.mathis_bruel.endorah.playerjoin.gui.PlayerJoinGUI;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PlayerJoin implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player){
            Player p = (Player) sender;
            p.openInventory(PlayerJoinGUI.getGui());
        }else {
            sender.sendMessage(Main.getPrefix() + "§cYou must be a player to execute this command");
        }
        return true;
    }
}
