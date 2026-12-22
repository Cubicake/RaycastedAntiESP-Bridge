package games.cubi.raycastedantiesp.bridge;

import io.canvasmc.canvas.event.EntityPostPortalAsyncEvent;
import io.canvasmc.canvas.event.EntityPostTeleportAsyncEvent;
import io.canvasmc.canvas.event.PlayerPostRespawnAsyncEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.util.function.Consumer;

// Keep Canvas signatures off the listeners that Paper inspects during registration.
final class CanvasEvents implements Listener {
    private final Consumer<Player> refresh;

    CanvasEvents(Consumer<Player> refresh) {
        this.refresh = refresh;
    }

    static boolean isAvailable() {
        try {
            EntityPostTeleportAsyncEvent.getHandlerList();
            EntityPostPortalAsyncEvent.getHandlerList();
            PlayerPostRespawnAsyncEvent.getHandlerList();
            return true;
        } catch (NoClassDefFoundError ignored) {
            return false;
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onTeleport(EntityPostTeleportAsyncEvent event) {
        if (event.getEntity() instanceof Player player) {
            refresh.accept(player);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPortal(EntityPostPortalAsyncEvent event) {
        if (event.getEntity() instanceof Player player) {
            refresh.accept(player);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onRespawn(PlayerPostRespawnAsyncEvent event) {
        refresh.accept(event.getPlayer());
    }
}
