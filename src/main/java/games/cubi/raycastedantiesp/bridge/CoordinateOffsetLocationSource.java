package games.cubi.raycastedantiesp.bridge;

import com.jtprince.coordinateoffset.api.CoordinateOffset;
import com.jtprince.coordinateoffset.api.CoordinateOffsetAPI;
import org.bukkit.Location;
import org.bukkit.entity.Player;

final class CoordinateOffsetLocationSource extends BridgeLocationSource {
    private final CoordinateOffsetAPI api = CoordinateOffset.api();

    CoordinateOffsetLocationSource(Bridge plugin, boolean canvasAvailable) {
        super(plugin, canvasAvailable);
    }

    @Override
    protected Location toClientLocation(Player player, Location location) {
        return api.getOffset(api.adaptPlayer(player)).apply(location);
    }
}
