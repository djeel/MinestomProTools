package io.github.openminigameserver.worldedit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.openminigameserver.worldedit.platform.misc.SessionKeyImpl;
import java.util.UUID;
import org.junit.jupiter.api.Test;

/** Session identity without a running server (persistence only). */
class SessionKeyTest {

    @Test
    void identityRoundTrip() {
        UUID uuid = UUID.randomUUID();
        SessionKeyImpl key = new SessionKeyImpl(uuid, "Notch");
        assertEquals(uuid, key.getUniqueId());
        assertEquals("Notch", key.getName());
        assertTrue(key.isPersistent());
    }
}
