package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("Plugin enabled: welcome message, /spawn and /heal are ready.");
    }

    @Override
    public void onDisable() {
        getLogger().info("Plugin disabled.");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        event.joinMessage(Component.text("Welcome, ", NamedTextColor.GOLD)
                .append(Component.text(player.getName(), NamedTextColor.YELLOW))
                .append(Component.text("!", NamedTextColor.GOLD)));
        player.sendMessage(Component.text("Welcome to the server! Type /spawn to go to spawn or /heal to heal up.", NamedTextColor.AQUA));
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String name = command.getName().toLowerCase();

        if (name.equals("spawn")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(Component.text("Only players can use this command.", NamedTextColor.RED));
                return true;
            }
            World world = player.getWorld();
            Location spawn = world.getSpawnLocation();
            player.teleport(spawn);
            player.sendMessage(Component.text("Teleported to the world spawn.", NamedTextColor.GREEN));
            return true;
        }

        if (name.equals("heal")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(Component.text("Only players can use this command.", NamedTextColor.RED));
                return true;
            }
            player.setHealth(Math.min(player.getMaxHealth(), 20.0));
            player.setFoodLevel(20);
            player.setSaturation(20.0f);
            player.setFireTicks(0);
            player.sendMessage(Component.text("You have been healed.", NamedTextColor.GREEN));
            return true;
        }

        return false;
    }
}
