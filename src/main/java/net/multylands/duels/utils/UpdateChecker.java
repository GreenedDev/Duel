package net.multylands.duels.utils;

import net.multylands.duels.Duels;
import org.bukkit.Bukkit;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.logging.Level;

import static net.multylands.duels.Duels.newVersion;

public class UpdateChecker {

    private final Duels plugin;
    public static final int RESOURCE_ID = 114685;
    private static final String UPDATE_URL = "https://api.spigotmc.org/legacy/update.php?resource=";

    public UpdateChecker(Duels plugin) {
        this.plugin = plugin;
    }

    public void getVersion(final Consumer<String> consumer) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (InputStream is = new URL(UPDATE_URL + RESOURCE_ID).openStream();
                 Scanner scanner = new Scanner(is)) {
                if (scanner.hasNext()) {
                    consumer.accept(scanner.next());
                }
            } catch (IOException e) {
                plugin.getLogger().log(Level.WARNING, "Unable to check for updates: " + e.getMessage());
            }
        });
    }

    public void checkForUpdates() {
        getVersion(version -> {
            if (plugin.getDescription().getVersion().equals(version)) {
                return;
            }
            newVersion = version;
            Chat.sendMessageSender(Bukkit.getConsoleSender(), plugin.languageConfig.getString("update-available").replace("%newversion%", version));
        });
    }
}