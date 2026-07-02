package io.github.kenftr.clownFishing.listeners;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;

public class PlayerFishingEvent implements Listener {
    private static final Set<Material> FISH = EnumSet.of(
            Material.COD,
            Material.SALMON,
            Material.TROPICAL_FISH,
            Material.PUFFERFISH
    );
    private final Random random = new Random();

    @EventHandler
    public void onPlayerFishing(PlayerFishEvent event) {
        if (!(event.getState() == PlayerFishEvent.State.CAUGHT_FISH)) {return;}

        Item item = (Item) event.getCaught();
        ItemStack itemStack = item.getItemStack();
        Material material = itemStack.getType();

        if (FISH.contains(material)) {
            ItemMeta meta = itemStack.getItemMeta();
            if (meta != null) {
                double weight = randomWeight();
                ChatColor color = getWeightColor(weight);
                List<String> lore = List.of(
                        ChatColor.GRAY + "Trọng lượng: " +
                                color + String.format("%.2f kg", weight)
                );
                meta.setLore(lore);
                itemStack.setItemMeta(meta);
                item.setItemStack(itemStack);
            }
        }

    }

    public double randomWeight() {
        Double value = random.nextDouble();
        double min = 0.01;
        double max = 30.0;

        return min + (max - min) * Math.pow(value,4);

    }

    private ChatColor getWeightColor(double weight) {
        if (weight < 5)   return ChatColor.WHITE;
        if (weight < 10)  return ChatColor.GREEN;
        if (weight < 15)  return ChatColor.YELLOW;
        if (weight < 20)  return ChatColor.GOLD;
        if (weight < 24)  return ChatColor.RED;
        if (weight < 28)  return ChatColor.LIGHT_PURPLE;
        return ChatColor.DARK_PURPLE;
    }
}