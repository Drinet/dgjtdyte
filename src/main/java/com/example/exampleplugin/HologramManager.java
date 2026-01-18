package com.example.exampleplugin;

import com.hypixel.hytale.logger.HytaleLogger;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class HologramManager {
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    private final Map<UUID, Hologram> holograms = new ConcurrentHashMap<>();

    public void initialize() {
        LOGGER.atInfo().log("Hologram system initialized (in-memory storage)");
    }

    public Hologram createHologram(String world, double x, double y, double z, String text, String creator) {
        Hologram hologram = new Hologram(world, x, y, z, text, creator);
        holograms.put(hologram.getId(), hologram);
        LOGGER.atInfo().log("Hologram created: " + hologram.getId());
        return hologram;
    }

    public boolean removeHologram(UUID id) {
        Hologram hologram = holograms.remove(id);
        if (hologram != null) {
            LOGGER.atInfo().log("Hologram removed: " + id);
            return true;
        }
        return false;
    }

    public Hologram getHologram(UUID id) {
        return holograms.get(id);
    }

    public Collection<Hologram> getAllHolograms() {
        return new ArrayList<>(holograms.values());
    }

    public List<Hologram> getNearbyHolograms(String world, double x, double y, double z, double radius) {
        List<Hologram> nearby = new ArrayList<>();
        for (Hologram hologram : holograms.values()) {
            if (!hologram.getWorld().equals(world)) {
                continue;
            }

            double dx = hologram.getX() - x;
            double dy = hologram.getY() - y;
            double dz = hologram.getZ() - z;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);

            if (distance <= radius) {
                nearby.add(hologram);
            }
        }
        return nearby;
    }

    public void shutdown() {
        LOGGER.atInfo().log("Hologram manager shutting down. Total holograms: " + holograms.size());
    }
}
