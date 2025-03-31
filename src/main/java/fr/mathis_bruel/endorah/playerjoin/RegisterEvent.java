package fr.mathis_bruel.endorah.playerjoin;

import fr.mathis_bruel.endorah.playerjoin.gui.ChoiceGameGUI;
import fr.mathis_bruel.endorah.playerjoin.gui.PlayerJoinGUI;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public class RegisterEvent implements Listener {

    @EventHandler
    public void onPlayerClick(InventoryClickEvent e){
        if(e.getView().getTitle().equals("§6PlayerJoin")) {
            PlayerJoinGUI.execute(e);
        }else if(e.getView().getTitle().equals("§6ChoiceGame")){
            ChoiceGameGUI.execute(e);
        }

    }

    @EventHandler
    public void onOpenInevntory(InventoryOpenEvent e){
        if(e.getView().getTitle().equals("§6PlayerJoin")) {
            Main.getPlayersSelected().remove(e.getPlayer());
        }
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent e){
        if(e.getPlayer().getLocation().getWorld().getName().equalsIgnoreCase("blockparty") || e.getPlayer().getLocation().getWorld().getName().equalsIgnoreCase("blockparty2")){
            if(e.getPlayer().getLocation().getY() < 60){
                e.getPlayer().chat("/bp leave");
                e.getPlayer().chat("/spawn");
            }
        }
    }

    @EventHandler
    public void onFoodLevelChange(FoodLevelChangeEvent e){
        e.setCancelled(true);
    }

}
