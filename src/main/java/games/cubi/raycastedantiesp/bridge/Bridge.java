package games.cubi.raycastedantiesp.bridge;

import org.bukkit.plugin.java.JavaPlugin;

public final class Bridge extends JavaPlugin {

    public Bridge() {}

    @Override
    public void onEnable() {
        new FancyCompatibility();
        int pluginId = 33555;
        new Metrics(this, pluginId);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
