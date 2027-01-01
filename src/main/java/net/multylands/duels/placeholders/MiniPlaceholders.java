package net.multylands.duels.placeholders;

import io.github.miniplaceholders.api.Expansion;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.tag.Tag;
import net.multylands.duels.Duels;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.function.Function;
import java.util.logging.Level;

public class MiniPlaceholders {
    public static void implementMiniPlaceholders(Duels plugin) {
        if (!Bukkit.getPluginManager().isPluginEnabled("MiniPlaceholders")) {
            plugin.getLogger().log(Level.WARNING, "Could not find MiniPlaceholders! This is not required to install.");
            return;
        }

        Expansion.Builder builder = Expansion.builder("duel");

        builder.audiencePlaceholder("opponent", (audience, queue, ctx) ->
                playerPlaceholder(audience, CalculatePlaceholders::getOpponent));

        builder.audiencePlaceholder("opponent_ping", (audience, queue, ctx) ->
                playerPlaceholder(audience, CalculatePlaceholders::getOpponentPing));

        builder.audiencePlaceholder("time_left", (audience, queue, ctx) ->
                playerPlaceholder(audience, player -> CalculatePlaceholders.getTimeLeft(player, plugin)));

        builder.audiencePlaceholder("spectators", (audience, queue, ctx) ->
                playerPlaceholder(audience, CalculatePlaceholders::getNumberOfSpectators));

        builder.globalPlaceholder("queue_amount", (audience, queue) ->
                Tag.selfClosingInserting(Component.text(CalculatePlaceholders.getNumberOfQueuePlayers())));

        builder.audiencePlaceholder("bet_amount", (audience, queue, ctx) ->
                playerPlaceholder(audience, CalculatePlaceholders::getBet));

        builder.build().register();
    }

    private static Tag playerPlaceholder(Audience audience, Function<Player, String> resolver) {
        if (!(audience instanceof Player player)) {
            return Tag.selfClosingInserting(Component.empty());
        }
        return Tag.selfClosingInserting(Component.text(resolver.apply(player)));
    }
}