package io.github.openminigameserver.worldedit.platform.adapters;

import net.minestom.server.entity.Player;

/**
 * Permission check without the HypeStom dependency: Minestom permission
 * levels, operators (>= 4) hold every worldedit permission. The threshold
 * is configurable for embedding servers.
 */
public final class MinestomPermissionProvider {

    private static volatile int requiredLevel = 4;

    private MinestomPermissionProvider() {
    }

    public static void init() {
        requiredLevel = 4;
    }

    public static void init(int level) {
        requiredLevel = level;
    }

    public static int requiredLevel() {
        return requiredLevel;
    }

    public static boolean hasPermission(Player player, String permission) {
        if (player == null || permission == null) {
            return false;
        }
        return player.getPermissionLevel() >= requiredLevel;
    }

    public static boolean hasWorldEditPermission(Player player) {
        return player != null && player.getPermissionLevel() >= requiredLevel;
    }
}
