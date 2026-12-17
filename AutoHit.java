package com.example.autohit;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.*;
import org.bukkit.entity.*;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.*;

public class AutoHit extends JavaPlugin {
    private final Set<UUID> enabled = new HashSet<>();

    @Override
    public void onEnable() {
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (!enabled.contains(p.getUniqueId())) continue;

                Entity target = p.getTargetEntity(4);
                if (!(target instanceof Villager)) continue;

                boolean mace = p.getInventory().getItemInMainHand().getType() == Material.MACE;
                boolean airSmash = mace && !p.isOnGround() && p.getFallDistance() > 1.5f;

                if (airSmash || p.getAttackCooldown() >= 1.0f) {
                    p.attack(target);
                    p.swingMainHand();
                }
            }
        }, 1L, 1L);
    }

    @Override
    public boolean onCommand(CommandSender s, Command c, String l, String[] a) {
        if (!(s instanceof Player p)) return true;
        if (enabled.remove(p.getUniqueId())) p.sendMessage("Автоудар вимкнено");
        else { enabled.add(p.getUniqueId()); p.sendMessage("Автоудар увімкнено"); }
        return true;
    }
}
