package com.cryna.crynaadders;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class CaCommand implements CommandExecutor, TabCompleter {
    private final CrynaAdders plugin;
    private final ItemManager items;
    private final MenuManager menu;
    private final MiniMessage mini = MiniMessage.miniMessage();

    public CaCommand(CrynaAdders plugin, ItemManager items, MenuManager menu) {
        this.plugin = plugin;
        this.items = items;
        this.menu = menu;
    }

    private void msg(CommandSender sender, String text) {
        sender.sendMessage(mini.deserialize("<gradient:#38bdf8:#a78bfa>[CrynaAdders]</gradient> " + text));
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("menu")) {
            if (sender instanceof Player player) menu.open(player);
            else msg(sender, "<red>This command can only be used in-game.");
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "help" -> {
                msg(sender, "<aqua>/ca menu <gray>- Open the custom items menu");
                msg(sender, "<aqua>/ca list <gray>- List configured items");
                msg(sender, "<aqua>/ca give <player> <id> <gray>- Give a custom item");
                msg(sender, "<aqua>/ca reload <gray>- Reload configuration");
            }
            case "list" -> msg(sender, "<white>Custom items: <aqua>" + String.join(", ", items.getItemIds()));
            case "reload" -> {
                if (!sender.hasPermission("crynaadders.admin")) { msg(sender, "<red>No permission."); return true; }
                plugin.reloadPlugin();
                msg(sender, "<green>Configuration reloaded.");
            }
            case "give" -> {
                if (!sender.hasPermission("crynaadders.admin")) { msg(sender, "<red>No permission."); return true; }
                if (args.length < 3) { msg(sender, "<red>Usage: /ca give <player> <item>"); return true; }
                Player target = Bukkit.getPlayerExact(args[1]);
                ItemStack stack = items.create(args[2]);
                if (target == null) { msg(sender, "<red>Player not found or offline."); return true; }
                if (stack == null) { msg(sender, "<red>Unknown item ID."); return true; }
                target.getInventory().addItem(stack).values()
                        .forEach(leftover -> target.getWorld().dropItemNaturally(target.getLocation(), leftover));
                msg(sender, "<green>Gave <white>" + args[2] + "</white> to <white>" + target.getName() + "</white>.");
            }
            default -> msg(sender, "<red>Unknown command. Use /ca help.");
        }
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) return List.of("menu", "help", "list", "give", "reload");
        if (args.length == 2 && args[0].equalsIgnoreCase("give"))
            return Bukkit.getOnlinePlayers().stream().map(Player::getName).toList();
        if (args.length == 3 && args[0].equalsIgnoreCase("give"))
            return new ArrayList<>(items.getItemIds());
        return List.of();
    }
}
