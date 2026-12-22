package games.cubi.raycastedantiesp.bridge;

import games.cubi.raycastedantiesp.paper.BukkitPlayerLocationSource;

class BridgeLocationSource extends BukkitPlayerLocationSource {
    private final Bridge plugin;
    private final boolean canvasAvailable;

    BridgeLocationSource(Bridge plugin, boolean canvasAvailable) {
        super(plugin);
        this.plugin = plugin;
        this.canvasAvailable = canvasAvailable;
    }

    @Override
    public void onSelect() {
        super.onSelect();
        if (canvasAvailable) {
            plugin.getServer().getPluginManager().registerEvents(new CanvasEvents(player -> update(player, player.getLocation())), plugin);
        }
    }
}
