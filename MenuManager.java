package com.cryna.crynaadders;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public final class MenuManager implements Listener {
    private final CrynaAdders plugin;
    private final ItemManager items;
    private final MiniMessage mini = MiniMessage.miniMessage();

    public MenuManager(CrynaAdders plugin, ItemManager items) {
        this.plugin = plugin;
        this.items = items;
    }

    public void open(Player player) {
        int size = plugin.getConfig().getInt("settings.menu-size", 27);
        if (size < 9 || size > 54 || size % 9 != 0) size = 27;
        String title = plugin.getConfig().getString("settings.menu-title", "<aqua>CrynaAdders");
        Inventory inventory = Bukkit.createInventory(null, size, mini.deserialize(title));

        int slot = 0;
        for (String id : items.getItemIds()) {
            if (slot >= size) break;
            ItemStack stack = items.create(id);
            if (stack != null) inventory.setItem(slot++, stack);
        }
        player.openInventory(inventory);
    }

    @EventHandler
    public void onMenuClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        if (!event.getView().title().equals(mini.deserialize(
                plugin.getConfig().getString("settings.menu-title", "<aqua>CrynaAdders")))) return;

        event.setCancelled(true);
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR) return;
        player.getInventory().addItem(clicked.clone()).values()
                .forEach(leftover -> player.getWorld().dropItemNaturally(player.getLocation(), leftover));
        player.sendMessage(mini.deserialize("<green>Item added to your inventory."));
    }
}
