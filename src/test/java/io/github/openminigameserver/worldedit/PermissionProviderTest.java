package io.github.openminigameserver.worldedit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import io.github.openminigameserver.worldedit.platform.adapters.MinestomPermissionProvider;
import org.junit.jupiter.api.Test;

/** Permission defaults without a player: operators-only threshold. */
class PermissionProviderTest {

    @Test
    void defaultLevelIsOperator() {
        MinestomPermissionProvider.init();
        assertEquals(4, MinestomPermissionProvider.requiredLevel());
    }

    @Test
    void nullPlayerDenied() {
        MinestomPermissionProvider.init();
        assertFalse(MinestomPermissionProvider.hasPermission(null, "worldedit.selection.pos"));
        assertFalse(MinestomPermissionProvider.hasWorldEditPermission(null));
        assertFalse(MinestomPermissionProvider.hasPermission(null, null));
    }

    @Test
    void customLevelApplies() {
        MinestomPermissionProvider.init(2);
        assertEquals(2, MinestomPermissionProvider.requiredLevel());
        MinestomPermissionProvider.init();
    }
}
