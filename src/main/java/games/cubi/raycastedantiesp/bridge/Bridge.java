package games.cubi.raycastedantiesp.bridge;

import org.bukkit.plugin.java.JavaPlugin;

public final class Bridge extends JavaPlugin {

    @Override
    public void onEnable() {
        new FancyCompatibility();
        // Plugin startup logic
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
