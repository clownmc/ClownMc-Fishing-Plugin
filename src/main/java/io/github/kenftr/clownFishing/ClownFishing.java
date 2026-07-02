package io.github.kenftr.clownFishing;

import io.github.kenftr.clownFishing.listeners.PlayerFishingEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class ClownFishing extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager()
                .registerEvents(new PlayerFishingEvent(), this);
        System.out.println("Clown Fishing Start");
    }

    @Override
    public void onDisable() {
    }
}
