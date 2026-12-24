package games.cubi.raycastedantiesp.bridge;

import games.cubi.raycastedantiesp.core.players.PlayerRegistry;
import games.cubi.raycastedantiesp.paper.PaperParticleSpawner;
import games.cubi.raycastedantiesp.paper.RaycastedAntiESP;
import games.cubi.utils.events.CubiKey;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class Bridge extends JavaPlugin {
    @Override
    public void onLoad() {
        CubiKey offset = CubiKey.from(Bridge.class, "coordinate-offset");
        Plugin coordinateOffset = getServer().getPluginManager().getPlugin("CoordinateOffset");
        if (coordinateOffset != null) {
            // Apply the observer offset independently of the selected particle transport.
            PaperParticleSpawner.TRANSFORMERS.register(offset, () -> new CoordinateOffsetParticleSpawner(coordinateOffset));
            PaperParticleSpawner.TRANSFORMERS.getSelectionEvent().registerLast(offset, event -> event.select(offset));
        }
        RaycastedAntiESP.PACKET_CONFIGURATION_EVENT.registerUnconditional(offset, event -> {
            // CoordinateOffset can still be waiting for its own onEnable when this event fires.
            if (getServer().getPluginManager().getPlugin("CoordinateOffset") != null) {
                event.requireMultiBlockCoordinateReconstruction();
            }
        });
    }

    @Override
    public void onEnable() {
        PluginManager plugins = getServer().getPluginManager();
        if (plugins.isPluginEnabled("FancyNpcs")) {
            plugins.registerEvents(new FancyCompatibility.NPCs(), this);
        }
        if (plugins.isPluginEnabled("FancyHolograms")) {
            plugins.registerEvents(new FancyCompatibility.Holograms(), this);
        }

        var registry = PlayerRegistry.PLAYER_LOCATION_SOURCE_REGISTRY;
        boolean canvasAvailable = CanvasEvents.isAvailable();
        if (canvasAvailable) {
            CubiKey canvas = CubiKey.from(Bridge.class, "canvas-api");
            registry.register(canvas, () -> new BridgeLocationSource(this, true));
            registry.getSelectionEvent().registerLast(canvas, event -> event.select(canvas));
        }
        if (plugins.isPluginEnabled("CoordinateOffset")) {
            CubiKey offset = CubiKey.from(Bridge.class, "coordinate-offset");
            registry.register(offset, () -> new CoordinateOffsetLocationSource(this, canvasAvailable));
            // This source also handles Canvas events when both integrations are present.
            registry.getSelectionEvent().registerLast(offset, event -> event.select(offset));
        }
        new Metrics(this, 33555);
    }
}
