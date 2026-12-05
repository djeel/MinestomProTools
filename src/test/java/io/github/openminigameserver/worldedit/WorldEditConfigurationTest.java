package io.github.openminigameserver.worldedit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.github.openminigameserver.worldedit.platform.config.WorldEditConfiguration;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Configuration is a fixed working directory: no server needed. */
class WorldEditConfigurationTest {

    @Test
    void workingDirectoryIsFixedAtBootstrap(@TempDir Path temp) {
        WorldEditConfiguration config = new WorldEditConfiguration(temp);
        config.load();
        assertEquals(temp, config.getWorkingDirectoryPath());
    }
}
