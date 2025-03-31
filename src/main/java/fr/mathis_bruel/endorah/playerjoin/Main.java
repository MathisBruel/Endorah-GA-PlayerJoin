package fr.mathis_bruel.endorah.playerjoin;

import fr.mathis_bruel.endorah.playerjoin.commands.PlayerJoin;
import fr.mathis_bruel.endorah.playerjoin.utils.BwExpension;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.HashMap;

public final class Main extends JavaPlugin {
    private static Main instance;
    private static String prefix = "§6[§bPlayerJoin§6] §7";
    private static HashMap<Player, ArrayList<String>> playersSelected = new HashMap<>();
    private int spleef = 0;
    @Override
    public void onEnable() {
        // Plugin startup logic
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bPlayerJoin §6- §7Plugin §2enabled");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bPlayerJoin §6- §7Plugin by §bEndorah");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bPlayerJoin §6- §7Developed by §bMathis Bruel");
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");
        instance = this;

        getCommand("playerjoin").setExecutor(new PlayerJoin());

        RegisterEvent registerEvent = new RegisterEvent();
        Bukkit.getPluginManager().registerEvents(registerEvent, this);

        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) { //


            new BwExpension().register(); //


        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bPlayerJoin §6- §7Plugin §4disabled");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bPlayerJoin §6- §7Plugin by §bEndorah");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bPlayerJoin §6- §7Developed by §bMathis Bruel");
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");
    }

    public static Main getInstance() {
        return instance;
    }

    public static String getPrefix() {
        return prefix;
    }

    public static HashMap<Player, ArrayList<String>> getPlayersSelected() {
        return playersSelected;
    }

    public static void setPlayersSelected(HashMap<Player, ArrayList<String>> playersSelected) {
        Main.playersSelected = playersSelected;
    }

    public static void addPlayerSelected(Player player, String selected) {
        if (playersSelected.containsKey(player)) {
            playersSelected.get(player).add(selected);
        } else {
            ArrayList<String> players = new ArrayList<>();
            players.add(selected);
            playersSelected.put(player, players);
        }
    }

    public static void removePlayerSelected(Player player, String selected) {
        if (playersSelected.containsKey(player)) {
            playersSelected.get(player).remove(selected);
        }
    }

    public static void clearPlayerSelected(Player player) {
        if (playersSelected.containsKey(player)) {
            playersSelected.get(player).clear();
        }
    }

    public static boolean isPlayerSelected(Player player, String selected) {
        if (playersSelected.containsKey(player)) {
            return playersSelected.get(player).contains(selected);
        }
        return false;
    }

    public int getSpleef() {
        return spleef;
    }

    public void setSpleef(int spleef) {
        this.spleef = spleef;
    }

    public void addSpleef() {
        this.spleef++;
    }

    public void removeSpleef() {
        this.spleef--;
    }

}
