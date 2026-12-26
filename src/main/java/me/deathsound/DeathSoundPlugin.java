package me.deathsound;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class DeathSoundPlugin extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);
    }

    // Cancelled deaths are included on purpose: Duels cancels them to run its rounds.
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = false)
    public void onDeath(PlayerDeathEvent e) {
        Location at = e.getPlayer().getLocation();
        double radius = getConfig().getDouble("radius", 100);
        float volume = (float) getConfig().getDouble("volume", 1.0);
        float pitch = (float) getConfig().getDouble("pitch", 1.0);
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (radius > 0 && (!p.getWorld().equals(at.getWorld())
                    || p.getLocation().distanceSquared(at) > radius * radius)) continue;
            p.playSound(p.getLocation(), Sound.ENTITY_WITHER_SPAWN, SoundCategory.PLAYERS, volume, pitch);
        }
    }
}
