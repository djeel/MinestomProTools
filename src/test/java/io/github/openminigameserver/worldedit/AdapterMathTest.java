package io.github.openminigameserver.worldedit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.NullWorld;
import io.github.openminigameserver.worldedit.platform.adapters.MinestomAdapter;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.coordinate.Vec;
import org.junit.jupiter.api.Test;

/** Pure coordinate conversions: no server, no registries. */
class AdapterMathTest {

    @Test
    void blockVectorRoundTrip() {
        Vec vec = new Vec(3.7, -4.2, 128.0);
        BlockVector3 bv = MinestomAdapter.INSTANCE.asBlockVector(vec);
        assertEquals(3, bv.getX());
        assertEquals(-5, bv.getY());
        assertEquals(128, bv.getZ());
        Vec back = MinestomAdapter.INSTANCE.asBlockPosition(bv);
        assertEquals(new Vec(3, -5, 128), back);
    }

    @Test
    void locationSnapsToBlockKeepsYawPitch() {
        Location location = MinestomAdapter.INSTANCE.asLocation(NullWorld.getInstance(), new Pos(1.5, 64.0, -2.5, 90.0f, 12.5f));
        assertEquals(1, location.getBlockX());
        assertEquals(64, location.getBlockY());
        assertEquals(-3, location.getBlockZ());
        Pos pos = MinestomAdapter.INSTANCE.toPosition(location);
        assertEquals(1.0, pos.x());
        assertEquals(64.0, pos.y());
        assertEquals(-3.0, pos.z());
        assertEquals(90.0f, pos.yaw());
        assertEquals(12.5f, pos.pitch());
    }
}
