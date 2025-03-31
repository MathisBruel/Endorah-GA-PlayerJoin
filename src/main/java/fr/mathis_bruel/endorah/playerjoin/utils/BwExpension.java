package fr.mathis_bruel.endorah.playerjoin.utils;

import me.clip.placeholderapi.PlaceholderAPI;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public class BwExpension extends PlaceholderExpansion {
    @Override
    public @NotNull String getIdentifier() {
        return "bwaddons";
    }

    @Override
    public @NotNull String getAuthor() {
        return "Mathis_Bruel";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if(params.equals("time")) {
            // get the value of %bw1058plus_arena_nextevent_time%
            String time = PlaceholderAPI.setPlaceholders(player, "%bw1058plus_arena_nextevent_time%");
            // the time is in seconds, convert to mm:ss
            if(!Utils.isNumber(time)) return null;
            int seconds = Integer.parseInt(time);
            int minutes = seconds / 60;
            seconds = seconds % 60;
            return String.format("%02d:%02d", minutes, seconds);
        }
        return null;
    }
}
