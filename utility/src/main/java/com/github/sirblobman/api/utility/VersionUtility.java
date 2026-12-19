package com.github.sirblobman.api.utility;

import java.lang.reflect.Method;
import java.util.logging.Logger;

import org.jetbrains.annotations.NotNull;

import org.bukkit.Bukkit;
import org.bukkit.Server;

public final class VersionUtility {
    static {
        String bukkitVersion = Bukkit.getBukkitVersion();
        if (bukkitVersion.contains("-pre") || bukkitVersion.contains("-rc")) {
            Logger logger = Bukkit.getLogger();
            logger.warning("[BlueSlimeCore] You are using a '-pre' or '-rc' version of spigot.");
            logger.warning("[BlueSlimeCore] Bugs may occur when using a preview version.");
        }
    }

    /**
     * @return The current Minecraft version of the server (Example: 1.16.5)
     */
    public static @NotNull String getMinecraftVersion() {
        try {
            return getNewMinecraftVersion();
        } catch (ReflectiveOperationException ex) {
            String bukkitVersion = Bukkit.getBukkitVersion();
            int firstDash = bukkitVersion.indexOf('-');
            return bukkitVersion.substring(0, firstDash);
        }
    }

    /**
     * @return The current Minecraft version. (Example: 1.20.5)
     * @throws ReflectiveOperationException This method only works on Paper servers. Spigot will throw an error.
     */
    public static @NotNull String getNewMinecraftVersion() throws ReflectiveOperationException {
        Server server = Bukkit.getServer();
        Class<? extends Server> serverClass = server.getClass();
        Method method_getMinecraftVersion = serverClass.getMethod("getMinecraftVersion");
        return (String) method_getMinecraftVersion.invoke(server);
    }

    /**
     * @return The current NMS version of the server (Example: 1_16_R3)
     */
    public static @NotNull String getNetMinecraftServerVersion() {
        String minecraftVersion = getMinecraftVersion();
        return getNmsVersion(minecraftVersion);
    }

    /**
     * This method is only triggered if the class {@link Server} contains a method {@code getMinecraftVersion()}.<br/>
     * {@code getMinecraftVersion()} was added to Paper in 1.16.5
     *
     * @param version The version returned by the method above.
     * @return The NMS version that corresponds.
     */
    private static @NotNull String getNmsVersion(@NotNull String version) {
        switch (version) {
            case "1.8":
            case "1.8.1":
            case "1.8.2":
                return "1_8_R1";

            case "1.8.3":
                return "1_8_R2";

            case "1.8.4":
            case "1.8.5":
            case "1.8.6":
            case "1.8.7":
            case "1.8.8":
                return "1_8_R3";

            case "1.9":
            case "1.9.1":
            case "1.9.2":
            case "1.9.3":
                return "1_9_R1";

            case "1.9.4":
                return "1_9_R2";

            case "1.10":
            case "1.10.1":
            case "1.10.2":
                return "1_10_R1";

            case "1.11":
            case "1.11.1":
            case "1.11.2":
                return "1_11_R1";

            case "1.12":
            case "1.12.1":
            case "1.12.2":
                return "1_12_R1";

            case "1.13":
                return "1_13_R1";

            case "1.13.1":
            case "1.13.2":
                return "1_13_R2";

            case "1.14":
            case "1.14.1":
            case "1.14.2":
            case "1.14.3":
            case "1.14.4":
                return "1_14_R1";

            case "1.15":
            case "1.15.1":
            case "1.15.2":
                return "1_15_R1";

            case "1.16":
            case "1.16.1":
                return "1_16_R1";

            case "1.16.2":
            case "1.16.3":
                return "1_16_R2";

            case "1.16.4":
            case "1.16.5":
                return "1_16_R3";

            case "1.17":
            case "1.17.1":
                return "1_17_R1";

            case "1.18":
            case "1.18.1":
                return "1_18_R1";

            case "1.18.2":
                return "1_18_R2";

            case "1.19":
            case "1.19.1":
            case "1.19.2":
                return "1_19_R1";

            case "1.19.3":
                return "1_19_R2";

            case "1.19.4":
                return "1_19_R3";

            case "1.20":
            case "1.20.1":
                return "1_20_R1";

            case "1.20.2":
                return "1_20_R2";

            case "1.20.3":
            case "1.20.4":
                return "1_20_R3";

            case "1.20.5":
            case "1.20.6":
                return "1_20_R4";

            case "1.21":
            case "1.21.1":
                return "1_21_R1";

            case "1.21.2":
            case "1.21.3":
                return "1_21_R2";

            case "1.21.4":
                return "1_21_R3";

            case "1.21.5":
                return "1_21_R4";

            case "1.21.6":
            case "1.21.7":
            case "1.21.8":
                return "1_21_R5";

            case "1.21.9":
            case "1.21.10":
                return "1_21_R6";

            case "1.21.11":
                return "1_21_R7";

            case "26.1":
            case "26.1.1":
            case "26.1.2":
            case "26.2":
            case "26.3":
            case "26.4":
            case "26.4.1":
                return "26_1_R1";

            default:
                return "Unsupported";
        }
    }

    /**
     * @return The current 'major.minor' version of the server (Example: 1.16)
     */
    public static @NotNull String getMajorMinorVersion() {
        String minecraftVersion = getMinecraftVersion();
        String[] splitVersion = minecraftVersion.split("\\.", 3);
        if (splitVersion.length <= 2) {
            return minecraftVersion;
        }

        return String.format("%s.%s", splitVersion[0], splitVersion[1]);
    }

    /**
     * @return The current major version of the server as an integer (Example: {@code 1})
     */
    public static int getMajorVersion() {
        String minecraftVersion = getMinecraftVersion();
        String[] splitVersion = minecraftVersion.split("\\.", 3);
        if (splitVersion.length < 1) {
            throw new IndexOutOfBoundsException("Unsure how to parse Minecraft version: " + minecraftVersion + ".");
        }

        return Integer.parseInt(splitVersion[0]);
    }

    /**
     * @return The current minor version of the server as an integer (Example: {@code 16})
     */
    public static int getMinorVersion() {
        String minecraftVersion = getMinecraftVersion();
        String[] splitVersion = minecraftVersion.split("\\.", 3);
        if (splitVersion.length < 2) {
            throw new IndexOutOfBoundsException("Unsure how to parse Minecraft version: " + minecraftVersion + ".");
        }

        return Integer.parseInt(splitVersion[1]);
    }
}
