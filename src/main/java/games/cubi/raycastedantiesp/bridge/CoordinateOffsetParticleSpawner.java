package games.cubi.raycastedantiesp.bridge;

import com.jtprince.coordinateoffset.FixedOffset;
import com.jtprince.coordinateoffset.adapter.OffsetPlayer;
import com.jtprince.coordinateoffset.api.CoordinateOffset;
import com.jtprince.coordinateoffset.api.CoordinateOffsetAPI;
import games.cubi.raycastedantiesp.core.players.PlayerData;
import games.cubi.raycastedantiesp.core.raycast.ParticleSpawner;
import games.cubi.raycastedantiesp.paper.PaperParticleSpawner;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

final class CoordinateOffsetParticleSpawner implements PaperParticleSpawner.Transformer, ParticleSpawner {
    private final Plugin coordinateOffset;
    private ParticleSpawner output;
    private double offsetX, offsetZ;

    CoordinateOffsetParticleSpawner(Plugin coordinateOffset) {
        this.coordinateOffset = coordinateOffset;
    }

    @Override
    public ParticleSpawner prepare(PlayerData observer, ParticleSpawner output) {
        if (!coordinateOffset.isEnabled()) return output;
        CoordinateOffsetAPI api = CoordinateOffset.api();
        OffsetPlayer player = api.getPlayer(observer.getPlayerUUID());
        if (player == null) return null;
        FixedOffset offset = api.getOffset(player);
        this.output = output;
        offsetX = offset.x();
        offsetZ = offset.z();
        return this;
    }

    @Override
    public void spawnParticleAt(UUID world, double x, double y, double z, Colour colour) {
        // Store server coordinates. CoordinateOffset rewrites outgoing particles for each viewer.
        output.spawnParticleAt(world, x + offsetX, y, z + offsetZ, colour);
    }
}
