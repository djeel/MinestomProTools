package io.github.openminigameserver.worldedit.platform.config;

import com.sk89q.worldedit.LocalConfiguration;

import java.nio.file.Path;
import java.util.Objects;

/** No-op configuration: the working directory is fixed at bootstrap. */
public class WorldEditConfiguration extends LocalConfiguration {

    private final Path workingDirectory;

    public WorldEditConfiguration(Path workingDirectory) {
        this.workingDirectory = Objects.requireNonNull(workingDirectory, "workingDirectory");
    }

    @Override
    public void load() {
    }

    @Override
    public Path getWorkingDirectoryPath() {
        return workingDirectory;
    }
}
