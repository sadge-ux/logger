package pl.sadgissimo.logger;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

@EventBusSubscriber(modid = SadgissimoLogger.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public final class LoggerEvents {
    private LoggerEvents() {}

    @SubscribeEvent
    public static void onJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            EventForwarder.send("player_join", player.getGameProfile().getName(),
                    player.getUUID().toString(), player.level().dimension().location().toString());
        }
    }

    @SubscribeEvent
    public static void onLeave(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            EventForwarder.send("player_leave", player.getGameProfile().getName(),
                    player.getUUID().toString(), player.level().dimension().location().toString());
        }
    }

    @SubscribeEvent
    public static void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            String from = event.getFrom().location().toString();
            String to = event.getTo().location().toString();
            EventForwarder.send("player_dimension", player.getGameProfile().getName(),
                    player.getUUID().toString(), from + " -> " + to);
        }
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            EventForwarder.send("player_death", player.getGameProfile().getName(),
                    player.getUUID().toString(), player.level().dimension().location().toString());
        }
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        EventForwarder.send("server_start", "", "", "Minecraft server started");
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        EventForwarder.send("server_stop", "", "", "Minecraft server stopping");
    }
}
