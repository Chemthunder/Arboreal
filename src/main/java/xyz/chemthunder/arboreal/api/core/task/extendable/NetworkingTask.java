package xyz.chemthunder.arboreal.api.core.task.extendable;

import io.netty.buffer.ByteBuf;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import xyz.chemthunder.arboreal.api.core.ArborealTask;
import xyz.chemthunder.arboreal.core.ArborealCore;

/**
 * A helper task for registering the types and receivers of payloads.
 *
 * @author Chemthunder
 */
@SuppressWarnings("unused")
public abstract class NetworkingTask implements ArborealTask {

    /**
     * Where the calls to Fabric's <code>PayloadTypeRegistry</code> should take place.
     */
    public abstract void registerTypes();

    /**
     * Ran on the main initialization of this task. Should consist of client-to-server, or serverbound, registration of receivers.
     */
    public abstract void serverbound();

    /**
     * Ran on the client initialization of this task. Should consist of server-to-client, or clientbound, registration of receivers.
     */
    @Environment(EnvType.CLIENT)
    public abstract void clientbound();

    protected <P extends CustomPacketPayload> void typeC(CustomPacketPayload.Type<P> type, StreamCodec<ByteBuf, P> streamCodec) {
        PayloadTypeRegistry.clientboundPlay().register(type, streamCodec);
    }

    protected <P extends CustomPacketPayload> void typeS(CustomPacketPayload.Type<P> type, StreamCodec<ByteBuf, P> streamCodec) {
        PayloadTypeRegistry.serverboundPlay().register(type, streamCodec);
    }

    protected <P extends CustomPacketPayload> void receiveC(CustomPacketPayload.Type<P> type, ClientPlayNetworking.PlayPayloadHandler<P> handler) {
        ClientPlayNetworking.registerGlobalReceiver(type, handler);
    }

    protected <P extends CustomPacketPayload> void receiveS(CustomPacketPayload.Type<P> type, ServerPlayNetworking.PlayPayloadHandler<P> handler) {
        ServerPlayNetworking.registerGlobalReceiver(type, handler);
    }

    public void runMain() {
        this.registerTypes();
        this.serverbound();

        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            ArborealCore.LOGGER.info("[NETWORKING] Registered main networking for {}", this.getClass().getSimpleName());
        }
    }

    @Environment(EnvType.CLIENT)
    public void runClient() {
        this.clientbound();

        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            ArborealCore.LOGGER.info("[NETWORKING] Registered client networking for {}", this.getClass().getSimpleName());
        }
    }
}
