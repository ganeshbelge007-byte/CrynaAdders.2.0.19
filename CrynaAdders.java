package com.cryna.crynaadders;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class CrynaAdders extends JavaPlugin {
    private ItemManager itemManager;
    private MenuManager menuManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        this.itemManager = new ItemManager(this);
        this.menuManager = new MenuManager(this, itemManager);

        CaCommand command = new CaCommand(this, itemManager, menuManager);
        if (getCommand("ca") != null) {
            getCommand("ca").setExecutor(command);
            getCommand("ca").setTabCompleter(command);
        }

        Bukkit.getPluginManager().registerEvents(menuManager, this);
        getLogger().info("CrynaAdders enabled. Loaded " + itemManager.getItemIds().size() + " custom item(s).");
    }

    public void reloadPlugin() {
        reloadConfig();
        itemManager.reload();
    }

    @Override
    public void onDisable() {
        getLogger().info("CrynaAdders disabled.");
    }
}
