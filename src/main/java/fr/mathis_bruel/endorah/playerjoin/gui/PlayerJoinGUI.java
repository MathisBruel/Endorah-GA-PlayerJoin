package fr.mathis_bruel.endorah.playerjoin.gui;

import fr.mathis_bruel.endorah.playerjoin.Main;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.Arrays;
import java.util.Objects;

public class PlayerJoinGUI {

    public static Inventory getGui(){
        Inventory inv = Bukkit.createInventory(null, 9*6, "§6PlayerJoin");
        Player[] onlinePlayers = Bukkit.getOnlinePlayers().toArray(new Player[0]);
        ItemStack bucket = new ItemStack(Material.BUCKET, 1);
        ItemMeta bucketMeta = bucket.getItemMeta();
        assert bucketMeta != null;
        bucketMeta.setDisplayName("§6Select all players");
        bucket.setItemMeta(bucketMeta);
        inv.setItem(53, bucket);
        ItemStack selectGame = new ItemStack(Material.GREEN_DYE, 1);
        ItemMeta selectGameMeta = selectGame.getItemMeta();
        assert selectGameMeta != null;
        selectGameMeta.setDisplayName("§6Select game");
        selectGame.setItemMeta(selectGameMeta);
        inv.setItem(44, selectGame);
        int k = 0;
        Arrays.sort(onlinePlayers, (o1, o2) -> {
            if(o1.getName().compareTo(o2.getName()) > 0){
                return 1;
            }else if(o1.getName().compareTo(o2.getName()) < 0){
                return -1;
            }else {
                return 0;
            }
        });
        for (int i = 0; i < onlinePlayers.length; i++) {
            ItemStack playerHead = new ItemStack(Material.PLAYER_HEAD, 1);
            SkullMeta playerHeadMeta = (SkullMeta) playerHead.getItemMeta();
            playerHeadMeta.setDisplayName(onlinePlayers[i].getName());
            assert playerHeadMeta != null;
            playerHeadMeta.setOwningPlayer(onlinePlayers[i]);
            playerHead.setItemMeta(playerHeadMeta);
            ItemStack playerSelect = new ItemStack(Material.GRAY_STAINED_GLASS_PANE, 1);
            ItemMeta playerSelectMeta = playerSelect.getItemMeta();
            assert playerSelectMeta != null;
            playerSelectMeta.setDisplayName("§6Select " + onlinePlayers[i].getName());
            playerSelect.setItemMeta(playerSelectMeta);


            inv.setItem(i + k, playerHead);
            inv.setItem((i + 9) + k, playerSelect);

            if((i+1)%9 == 0 && i != 0){
                k += 9;
            }
        }


        return inv;
    }

    public static void execute(InventoryClickEvent e){
        e.setCancelled(true);
        if(e.getCurrentItem() == null || e.getCurrentItem().getType() == Material.AIR || e.getCurrentItem().getItemMeta() == null){
            return;
        }
        if(e.getCurrentItem().getItemMeta().getDisplayName().equals("§6Select all players")){
            for (ItemStack content : e.getInventory().getContents()) {
                if(content != null && content.getType() == Material.GRAY_STAINED_GLASS_PANE){
                    content.setType(Material.LIME_STAINED_GLASS_PANE);
                }
            }
            ItemStack removeAllPlayers = new ItemStack(Material.WATER_BUCKET, 1);
            ItemMeta removeAllPlayersMeta = removeAllPlayers.getItemMeta();
            assert removeAllPlayersMeta != null;
            removeAllPlayersMeta.setDisplayName("§6Remove all players");
            removeAllPlayers.setItemMeta(removeAllPlayersMeta);
            e.getInventory().setItem(53, removeAllPlayers);
            return;
        }
        if(e.getCurrentItem().getItemMeta().getDisplayName().equals("§6Remove all players")){
            for (ItemStack content : e.getInventory().getContents()) {
                if(content != null && content.getType() == Material.LIME_STAINED_GLASS_PANE){
                    content.setType(Material.GRAY_STAINED_GLASS_PANE);
                }
            }
            ItemStack removeAllPlayers = new ItemStack(Material.BUCKET, 1);
            ItemMeta removeAllPlayersMeta = removeAllPlayers.getItemMeta();
            assert removeAllPlayersMeta != null;
            removeAllPlayersMeta.setDisplayName("§6Select all players");
            removeAllPlayers.setItemMeta(removeAllPlayersMeta);
            e.getInventory().setItem(53, removeAllPlayers);
            return;
        }
        if(e.getCurrentItem().getItemMeta().getDisplayName().equals("§6Select game")){
            //Si il y a 0 verre vert
            if(Arrays.stream(e.getInventory().getContents()).filter(Objects::nonNull).noneMatch(itemStack -> itemStack.getType() == Material.LIME_STAINED_GLASS_PANE)){
                e.getWhoClicked().sendMessage("§cYou must select at least one player");
                return;
            }
            Main.clearPlayerSelected((Player) e.getWhoClicked());
            for (ItemStack content : e.getInventory().getContents()) {
                if(content != null && content.getType() == Material.LIME_STAINED_GLASS_PANE){
                    Main.addPlayerSelected((Player) e.getWhoClicked(), content.getItemMeta().getDisplayName().substring(9));
                }
            }

            e.getWhoClicked().openInventory(ChoiceGameGUI.getGUI());
            return;
        }
        if(e.getCurrentItem().getItemMeta().getDisplayName().startsWith("§6Select ")){
            if(e.getCurrentItem().getType() == Material.LIME_STAINED_GLASS_PANE){
                e.getCurrentItem().setType(Material.GRAY_STAINED_GLASS_PANE);
            }else {
                e.getCurrentItem().setType(Material.LIME_STAINED_GLASS_PANE);
            }
        }
    }

}
