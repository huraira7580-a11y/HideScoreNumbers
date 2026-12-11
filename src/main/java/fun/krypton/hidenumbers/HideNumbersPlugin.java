package fun.krypton.hidenumbers;

import io.papermc.paper.scoreboard.numbers.NumberFormat;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class HideNumbersPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                Scoreboard scoreboard = player.getScoreboard();
                Objective objective = scoreboard.getObjective(DisplaySlot.SIDEBAR);
                if (objective != null && !NumberFormat.blank().equals(objective.numberFormat())) {
                    objective.numberFormat(NumberFormat.blank());
                }
            }
        }, 10L, 5L);

        getLogger().info("HideScoreNumbers enabled! Red scoreboard numbers are now hidden.");
    }
}
