package io.github.openminigameserver.worldedit;

import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.event.platform.PlatformReadyEvent;
import com.sk89q.worldedit.event.platform.PlatformsRegisteredEvent;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import com.sk89q.worldedit.registry.state.Property;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.item.ItemType;
import io.github.openminigameserver.worldedit.platform.MinestomPlatform;
import io.github.openminigameserver.worldedit.platform.adapters.MinestomAdapter;
import io.github.openminigameserver.worldedit.platform.adapters.MinestomPermissionProvider;
import io.github.openminigameserver.worldedit.platform.config.WorldEditConfiguration;
import net.minestom.server.event.Event;
import net.minestom.server.event.EventNode;
import net.minestom.server.instance.block.Block;
import net.minestom.server.item.Material;

import java.nio.file.Path;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 * Bootstrap for the WorldEdit platform on modern Minestom (no Extension
 * system anymore): call {@link #init(EventNode, Path)} once at server start
 * and {@link #shutdown()} at stop. Fork of Hypejet-Archive/MinestomWorldEdit
 * adapted to Minestom 2026.07 + Java 25.
 */
public final class MinestomWorldEdit {

    private static MinestomWorldEdit INSTANCE;

    private final EventNode<Event> eventNode;
    private final WorldEditConfiguration config;

    private MinestomWorldEdit(EventNode<Event> eventNode, Path dataDirectory) {
        this.eventNode = eventNode;
        this.config = new WorldEditConfiguration(dataDirectory);
    }

    public static MinestomWorldEdit getInstance() {
        return INSTANCE;
    }

    public WorldEditConfiguration getConfig() {
        return config;
    }

    public EventNode<Event> eventNode() {
        return eventNode;
    }

    /**
     * Registers the Minestom platform with WorldEdit. Idempotent per JVM:
     * returns the existing instance on a second call.
     */
    public static synchronized MinestomWorldEdit init(EventNode<Event> eventNode, Path dataDirectory) {
        if (INSTANCE != null) {
            return INSTANCE;
        }
        MinestomWorldEdit edit = new MinestomWorldEdit(eventNode, dataDirectory);
        INSTANCE = edit;

        MinestomAdapter.platform = new MinestomPlatform(edit);
        edit.config.load();
        LocalSession.MAX_HISTORY_SIZE = 50; // Increase max history to 50

        WorldEdit.getInstance().getPlatformManager().register(MinestomAdapter.platform);
        WorldEdit.getInstance().getEventBus().post(new PlatformReadyEvent(MinestomAdapter.platform));
        WorldEdit.getInstance().getEventBus().post(new PlatformsRegisteredEvent());

        edit.registerBlocks();
        edit.registerItems();
        MinestomPermissionProvider.init();
        return edit;
    }

    /** Unregisters the platform; safe to call even when never initialized. */
    public static synchronized void shutdown() {
        if (INSTANCE == null) {
            return;
        }
        WorldEdit.getInstance().getSessionManager().unload();
        WorldEdit.getInstance().getPlatformManager().unregister(MinestomAdapter.platform);
        MinestomAdapter.platform = null;
        INSTANCE = null;
    }

    /** Visible for tests: resets the singleton without touching WorldEdit. */
    static synchronized void resetForTests() {
        INSTANCE = null;
    }

    private void registerItems() {
        for (Material itemType : Material.values()) {
            String id = itemType.key().asString();
            if (!ItemType.REGISTRY.keySet().contains(id)) {
                ItemType.REGISTRY.register(id, new ItemType(id));
            }
        }
    }

    private void registerBlocks() {
        for (Block minestomBlock : Block.values()) {
            String id = minestomBlock.key().asString();
            if (!BlockType.REGISTRY.keySet().contains(id)) {
                BlockType block = new BlockType(id, null);

                for (BlockState state : block.getAllStates()) {
                    SortedMap<String, String> stateMap = new TreeMap<>();
                    for (Map.Entry<Property<?>, Object> entry : state.getStates().entrySet()) {
                        stateMap.put(entry.getKey().getName(), entry.getValue().toString());
                    }

                    int stateId = minestomBlock.withProperties(stateMap).stateId();
                    BlockStateIdAccess.register(state, stateId);
                }
                BlockType.REGISTRY.register(id, block);
            }
        }
    }
}
