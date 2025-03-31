package fr.mathis_bruel.endorah.playerjoin.gui;

import fr.mathis_bruel.endorah.playerjoin.Games;
import fr.mathis_bruel.endorah.playerjoin.Main;
import fr.mathis_bruel.endorah.playerjoin.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class ChoiceGameGUI {

    public static Inventory getGUI() {
        Inventory inv = Bukkit.createInventory(null, 9 * 4, "§6ChoiceGame");
        ItemStack glass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta glassm = glass.getItemMeta();
        assert glassm != null;
        glassm.setDisplayName(" ");
        glass.setItemMeta(glassm);
        for (int i = 0; i < 9 * 4; i++) {
            inv.setItem(i, glass);
        }
        ItemStack gameQuake = new ItemStack(Material.WOODEN_HOE);
        ItemMeta gameQuakeMeta = gameQuake.getItemMeta();
        assert gameQuakeMeta != null;
        gameQuakeMeta.setDisplayName("§6Quake Arene §e1");
        gameQuakeMeta.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie Quake sur l'arène 1"));
        gameQuake.setItemMeta(gameQuakeMeta);
        inv.setItem(10, gameQuake);
        ItemStack gameQuake2 = new ItemStack(Material.WOODEN_HOE);
        ItemMeta gameQuakeMeta2 = gameQuake2.getItemMeta();
        assert gameQuakeMeta2 != null;
        gameQuakeMeta2.setDisplayName("§6Quake Arene §e2");
        gameQuakeMeta2.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie Quake sur l'arène 2"));
        gameQuake2.setItemMeta(gameQuakeMeta2);
        inv.setItem(19, gameQuake2);
        ItemStack gameBedWars = new ItemStack(Material.RED_BED);
        ItemMeta gameBedWarsMeta = gameBedWars.getItemMeta();
        assert gameBedWarsMeta != null;
        gameBedWarsMeta.setDisplayName("§6BedWars Arene §e1");
        gameBedWarsMeta.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie BedWars sur l'arène 1"));
        gameBedWars.setItemMeta(gameBedWarsMeta);
        inv.setItem(11, gameBedWars);
        ItemStack gameBedWars2 = new ItemStack(Material.RED_BED);
        ItemMeta gameBedWarsMeta2 = gameBedWars2.getItemMeta();
        assert gameBedWarsMeta2 != null;
        gameBedWarsMeta2.setDisplayName("§6BedWars Arene §e2");
        gameBedWarsMeta2.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie BedWars sur l'arène 2"));
        gameBedWars2.setItemMeta(gameBedWarsMeta2);
        inv.setItem(20, gameBedWars2);
        ItemStack gameSkyWars = new ItemStack(Material.GRASS_BLOCK);
        ItemMeta gameSkyWarsMeta = gameSkyWars.getItemMeta();
        assert gameSkyWarsMeta != null;
        gameSkyWarsMeta.setDisplayName("§6SkyWars Arene §e1");
        gameSkyWarsMeta.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie SkyWars sur l'arène 1"));
        gameSkyWars.setItemMeta(gameSkyWarsMeta);
        inv.setItem(12, gameSkyWars);
        ItemStack gameSkyWars2 = new ItemStack(Material.GRASS_BLOCK);
        ItemMeta gameSkyWarsMeta2 = gameSkyWars2.getItemMeta();
        assert gameSkyWarsMeta2 != null;
        gameSkyWarsMeta2.setDisplayName("§6SkyWars Arene §e2");
        gameSkyWarsMeta2.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie SkyWars sur l'arène 2"));
        gameSkyWars2.setItemMeta(gameSkyWarsMeta2);
        inv.setItem(21, gameSkyWars2);
        ItemStack gameSpleef = new ItemStack(Material.SNOW_BLOCK);
        ItemMeta gameSpleefMeta = gameSpleef.getItemMeta();
        assert gameSpleefMeta != null;
        gameSpleefMeta.setDisplayName("§6Spleef Arene §e1");
        gameSpleefMeta.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie Spleef sur l'arène 1"));
        gameSpleef.setItemMeta(gameSpleefMeta);
        inv.setItem(13, gameSpleef);
        ItemStack gameSpleef2 = new ItemStack(Material.SNOW_BLOCK);
        ItemMeta gameSpleefMeta2 = gameSpleef2.getItemMeta();
        assert gameSpleefMeta2 != null;
        gameSpleefMeta2.setDisplayName("§6Spleef Arene §e2");
        gameSpleefMeta2.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie Spleef sur l'arène 2"));
        gameSpleef2.setItemMeta(gameSpleefMeta2);
        inv.setItem(22, gameSpleef2);
        ItemStack gameTntRun = new ItemStack(Material.TNT);
        ItemMeta gameTntRunMeta = gameTntRun.getItemMeta();
        assert gameTntRunMeta != null;
        gameTntRunMeta.setDisplayName("§6TntRun Arene §e1");
        gameTntRunMeta.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie TntRun sur l'arène 1"));
        gameTntRun.setItemMeta(gameTntRunMeta);
        inv.setItem(14, gameTntRun);
        ItemStack gameTntRun2 = new ItemStack(Material.TNT);
        ItemMeta gameTntRunMeta2 = gameTntRun2.getItemMeta();
        assert gameTntRunMeta2 != null;
        gameTntRunMeta2.setDisplayName("§6TntRun Arene §e2");
        gameTntRunMeta2.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie TntRun sur l'arène 2"));
        gameTntRun2.setItemMeta(gameTntRunMeta2);
        inv.setItem(23, gameTntRun2);
        ItemStack gameTntTag = new ItemStack(Material.TNT);
        ItemMeta gameTntTagMeta = gameTntTag.getItemMeta();
        assert gameTntTagMeta != null;
        gameTntTagMeta.setDisplayName("§6TntTag Arene §e1");
        gameTntTagMeta.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie TntTag sur l'arène 1"));
        gameTntTag.setItemMeta(gameTntTagMeta);
        inv.setItem(15, gameTntTag);
        ItemStack gameTntTag2 = new ItemStack(Material.TNT);
        ItemMeta gameTntTagMeta2 = gameTntTag2.getItemMeta();
        assert gameTntTagMeta2 != null;
        gameTntTagMeta2.setDisplayName("§6TntTag Arene §e2");
        gameTntTagMeta2.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie TntTag sur l'arène 2"));
        gameTntTag2.setItemMeta(gameTntTagMeta2);
        inv.setItem(24, gameTntTag2);
        ItemStack gameBlockParty = new ItemStack(Material.BLUE_WOOL);
        ItemMeta gameBlockPartyMeta = gameBlockParty.getItemMeta();
        assert gameBlockPartyMeta != null;
        gameBlockPartyMeta.setDisplayName("§6BlockParty Arene §e1");
        gameBlockPartyMeta.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie BlockParty sur l'arène 1"));
        gameBlockParty.setItemMeta(gameBlockPartyMeta);
        inv.setItem(16, gameBlockParty);
        ItemStack gameBlockParty2 = new ItemStack(Material.BLUE_WOOL);
        ItemMeta gameBlockPartyMeta2 = gameBlockParty2.getItemMeta();
        assert gameBlockPartyMeta2 != null;
        gameBlockPartyMeta2.setDisplayName("§6BlockParty Arene §e2");
        gameBlockPartyMeta2.setLore(Arrays.asList("§7Cliquez pour faire rejoindre les joueurs \nà la partie BlockParty sur l'arène 2"));
        gameBlockParty2.setItemMeta(gameBlockPartyMeta2);
        inv.setItem(25, gameBlockParty2);


        ItemStack leaveGames = new ItemStack(Material.BARRIER);
        ItemMeta leaveGamesMeta = leaveGames.getItemMeta();
        assert leaveGamesMeta != null;
        leaveGamesMeta.setDisplayName("§cLeave players");
        leaveGames.setItemMeta(leaveGamesMeta);
        inv.setItem(31, leaveGames);






        return inv;
    }

    public static void execute(InventoryClickEvent e) {
        e.setCancelled(true);
        if (e.getCurrentItem() == null || e.getCurrentItem().getType() == Material.AIR || e.getCurrentItem().getItemMeta() == null) {
            return;
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6Quake Arene §e1")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.Quake1.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6Quake Arene §e2")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.Quake2.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6BedWars Arene §e1")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.BedWars1.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6BedWars Arene §e2")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.BedWars2.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6SkyWars Arene §e1")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.SkyWars1.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6SkyWars Arene §e2")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.SkyWars2.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6Spleef Arene §e1")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.Spleef1.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6Spleef Arene §e2")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.Spleef2.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6TntRun Arene §e1")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.TntRun1.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6TntRun Arene §e2")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.TntRun2.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6TntTag Arene §e1")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.TntTag1.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6TntTag Arene §e2")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.TntTag2.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6BlockParty Arene §e1")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.BlockParty1.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§6BlockParty Arene §e2")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Utils.resetPlayerName(Bukkit.getPlayer(player));
                Bukkit.getPlayer(player).chat(Games.BlockParty2.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        } else if (e.getCurrentItem().getItemMeta().getDisplayName().equals("§cLeave players")) {
            for (String player : Main.getPlayersSelected().get((Player) e.getWhoClicked())) {
                Bukkit.getPlayer(player).chat(Games.BedWarsLobby.getCommand());
                Bukkit.getPlayer(player).chat(Games.QuakeLobby.getCommand());
                Bukkit.getPlayer(player).chat(Games.SkyWarsLobby.getCommand());
                Bukkit.getPlayer(player).chat(Games.SpleefLobby.getCommand());
                Bukkit.getPlayer(player).chat(Games.TntRunLobby.getCommand());
                Bukkit.getPlayer(player).chat(Games.TntTagLobby.getCommand());
                Bukkit.getPlayer(player).chat(Games.BlockPartyLobby.getCommand());
            }
            e.getWhoClicked().closeInventory();
            return;
        }
    }
}