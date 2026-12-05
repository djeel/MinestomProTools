package io.github.openminigameserver.worldedit.platform.adapters;

import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;
import com.sk89q.worldedit.world.block.BlockState;
import net.minestom.server.coordinate.Vec;
import net.minestom.server.instance.Chunk;
import net.minestom.server.instance.Instance;
import net.minestom.server.instance.block.Block;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * WorldNativeAccess over modern Minestom state ids (int). Writes are staged
 * in a small batch and applied to the instance on {@link #flush()}, which
 * propagates block updates to viewers; reads go straight to the instance.
 */
public final class MinestomWorldNativeAccess implements WorldNativeAccess<Chunk, Integer, Vec> {

    private final WeakReference<Instance> worldRef;
    private final List<Staged> staged = new ArrayList<>();

    private record Staged(int x, int y, int z, Block block) {
    }

    private Instance getWorld() {
        Instance instance = this.worldRef.get();
        if (instance != null) {
            return instance;
        }
        throw new RuntimeException("World is unloaded");
    }

    @Nullable
    public Chunk getChunk(int x, int z) {
        return this.getWorld().getChunk(x, z);
    }

    @NotNull
    public Integer toNative(@NotNull BlockState state) {
        return BlockStateIdAccess.getBlockStateId(state);
    }

    @NotNull
    public Integer getBlockState(@NotNull Chunk chunk, @NotNull Vec position) {
        int sectionY = position.blockY() >> 4;
        if (sectionY < chunk.getMinSection() || sectionY > chunk.getMaxSection()) {
            return 0;
        }
        return chunk.getBlock(position.blockX(), position.blockY(), position.blockZ()).stateId();
    }

    @NotNull
    public Integer setBlockState(@NotNull Chunk chunk, @NotNull Vec position, Integer state) {
        int sectionY = position.blockY() >> 4;
        if (sectionY < chunk.getMinSection() || sectionY > chunk.getMaxSection()) {
            return 0;
        }
        if (chunk.isReadOnly()) {
            return 0;
        }
        Block block = Block.fromStateId(state);
        if (block == null) {
            return 0;
        }
        staged.add(new Staged(position.blockX(), position.blockY(), position.blockZ(), block));
        return state;
    }

    @NotNull
    public Vec getPosition(int x, int y, int z) {
        return new Vec(x, y, z);
    }

    @NotNull
    public Integer getValidBlockForPosition(Integer block, @Nullable Vec position) {
        return block;
    }

    public void updateLightingForBlock(@Nullable Vec position) {
    }

    public boolean updateTileEntity(@Nullable Vec position, @Nullable CompoundTag tag) {
        return false;
    }

    public void notifyBlockUpdate(Chunk chunk, @Nullable Vec position, @Nullable Integer oldState,
            @Nullable Integer newState) {
    }

    public boolean isChunkTicking(@Nullable Chunk chunk) {
        return chunk != null;
    }

    public void markBlockChanged(Chunk chunk, @Nullable Vec position) {
    }

    public void notifyNeighbors(@Nullable Vec pos, @Nullable Integer oldState, @Nullable Integer newState) {
    }

    public void updateNeighbors(@Nullable Vec pos, @Nullable Integer oldState, @Nullable Integer newState,
            int recursionLimit) {
    }

    public void onBlockStateChange(@Nullable Vec pos, @Nullable Integer oldState, @Nullable Integer newState) {
    }

    public void flush() {
        if (staged.isEmpty()) {
            return;
        }
        Instance world = Objects.requireNonNull(worldRef.get(), "World is unloaded");
        for (Staged entry : staged) {
            world.setBlock(entry.x(), entry.y(), entry.z(), entry.block());
        }
        staged.clear();
    }

    public MinestomWorldNativeAccess(@NotNull WeakReference<Instance> worldRef) {
        this.worldRef = worldRef;
    }

    /** Test hook: staged write count. */
    int stagedCount() {
        return staged.size();
    }

}
