/*
 * SPDX-License-Identifier: AGPL-3.0-only
 * Copyright © 2026 Cubicake.
 * This file is part of RaycastedAntiESP.
 * RaycastedAntiESP is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License v3.0 only, which can be accessed at https://www.gnu.org/licenses/agpl-3.0.html.
 * See README.md for warranty disclaimer and further information.
 */

package games.cubi.raycastedantiesp.bridge;

import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.events.*;
import de.oliver.fancyholograms.api.hologram.Hologram;
import de.oliver.fancynpcs.api.FancyNpcsPlugin;
import de.oliver.fancynpcs.api.events.NpcCreateEvent;
import de.oliver.fancynpcs.api.events.NpcModifyEvent;
import de.oliver.fancynpcs.api.events.NpcRemoveEvent;
import de.oliver.fancynpcs.api.events.NpcSpawnEvent;
import games.cubi.raycastedantiesp.core.entity.EntityBypassRegistry;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class FancyCompatibility {
    static final class NPCs implements Listener {
        NPCs() {
            FancyNpcsPlugin.get().getNpcManager().getAllNpcs().forEach(npc -> EntityBypassRegistry.addEntity(npc.getEntityId()));
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void npcLoad(NpcSpawnEvent event) {
            EntityBypassRegistry.addEntity(event.getNpc().getEntityId());
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void npcLoad(NpcCreateEvent event) {
            EntityBypassRegistry.addEntity(event.getNpc().getEntityId());
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void npcLoad(NpcModifyEvent event) {
            EntityBypassRegistry.addEntity(event.getNpc().getEntityId());
        }

        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onNpcRemove(NpcRemoveEvent event) {
            EntityBypassRegistry.markEntityDespawned(event.getNpc().getEntityId());
        }
    }

    static final class Holograms implements Listener {
        Holograms() {
            FancyHologramsPlugin.get().getHologramManager().getHolograms().forEach(this::add);
        }

        @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
        public void onHologramCreate(HologramCreateEvent event) {
            add(event.getHologram());
        }

        @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
        public void onHologramShow(HologramShowEvent event) {
            add(event.getHologram());
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void onHologramsLoaded(HologramsLoadedEvent event) {
            event.getManager().forEach(this::add);
        }

        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onHologramDelete(HologramDeleteEvent event) {
            EntityBypassRegistry.markEntityDespawned(event.getHologram().getEntityId());
        }

        private void add(Hologram hologram) {
            EntityBypassRegistry.addEntity(hologram.getEntityId());
        }
    }
}
