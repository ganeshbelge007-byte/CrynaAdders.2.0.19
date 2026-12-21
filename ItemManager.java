package com.cryna.crynaadders;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class ItemManager {
    private final CrynaAdders plugin;
    private final MiniMessage mini = MiniMessage.miniMessage();
    private final NamespacedKey itemIdKey;

    public ItemManager(CrynaAdders plugin) {
        this.plugin = plugin;
        this.itemIdKey = new NamespacedKey(plugin, "custom_item_id");
    }

    public void reload() {
        // Config is read on demand; this method exists for command/API expansion.
    }

    public Set<String> getItemIds() {
        ConfigurationSection section = plugin.getConfig().getConfigurationSection("items");
        return section == null ? Set.of() : section.getKeys(false);
    }

    public ItemStack create(String id) {
        ConfigurationSection section = plugin.getConfig().getConfigurationSection("items." + id);
        if (section == null) return null;

        Material material = Material.matchMaterial(section.getString("material", "PAPER"));
        if (material == null || !material.isItem()) material = Material.PAPER;

        int amount = Math.max(1, Math.min(64, section.getInt("amount", 1)));
        ItemStack stack = new ItemStack(material, amount);
        ItemMeta meta = stack.getItemMeta();

        String displayName = section.getString("name", "<white>" + id);
        meta.displayName(mini.deserialize(displayName));

        List<String> rawLore = section.getStringList("lore");
        List<net.kyori.adventure.text.Component> lore = new ArrayList<>();
        for (String line : rawLore) lore.add(mini.deserialize(line));
        if (!lore.isEmpty()) meta.lore(lore);

        meta.getPersistentDataContainer().set(itemIdKey, PersistentDataType.STRING, id);
        stack.setItemMeta(meta);
        return stack;
    }

    public boolean isCrynaItem(ItemStack stack) {
        if (stack == null || !stack.hasItemMeta()) return false;
        return stack.getItemMeta().getPersistentDataContainer().has(itemIdKey, PersistentDataType.STRING);
    }
}
