package ringoame196.invalidtnt;

import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.vehicle.VehicleCreateEvent;

import java.awt.*;

public class events implements Listener {

    @EventHandler
    public void onEntitySpawnEvent(EntitySpawnEvent e){
        //召喚されたときの処理
        if(Boolean.parseBoolean(e.getEntity().getWorld().getGameRuleValue("mobGriefing"))){
            //gamerule mobGriefingがfalseのときのみ無効にする
            return;
        }

        if(e.getEntity().getType().equals(EntityType.PRIMED_TNT)) {
            e.getEntity().remove();
        }
    }

    @EventHandler
    public void onVehicleCreateEvent(VehicleCreateEvent e){
        //召喚されたときの処理
        if(Boolean.parseBoolean(e.getVehicle().getWorld().getGameRuleValue("mobGriefing"))){
            //gamerule mobGriefingがfalseのときのみ無効にする
            return;
        }

        if(e.getVehicle().getType().equals(EntityType.MINECART_TNT)) {
            e.getVehicle().remove();
        }
    }
}
