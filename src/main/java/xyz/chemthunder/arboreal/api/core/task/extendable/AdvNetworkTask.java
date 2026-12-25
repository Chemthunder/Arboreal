package xyz.chemthunder.arboreal.api.core.task.extendable;

import io.netty.buffer.ByteBuf;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jetbrains.annotations.ApiStatus;
import xyz.chemthunder.arboreal.api.core.ArborealTask;

import java.util.ArrayList;
import java.util.List;

/**
 * An advanced variant of <code>NetworkingTask</code>, aiming to provide much more ease of access when it comes to typing, receiving, and registering payloads.
 *
 * @author Chemthunder
 */
@ApiStatus.Experimental
@SuppressWarnings("unused")
public abstract class AdvNetworkTask implements ArborealTask {
    private final List<Runnable> typeQueue = new ArrayList<>();

    private final List<Runnable> clientReceiverRelay = new ArrayList<>();
    private final List<Runnable> serverReceiverRelay = new ArrayList<>();

    public abstract void instantiateRelays();

    /**
     * Creates and registers a new clientbound payload.
     *
     * @param type The payload type.
     *
     * @param streamCodec The <code>StreamCodec</code> of the payload.
     *
     * @param handler The payload's receiver. Must be a <code>ClientPlayNetworking.PlayPayloadHandler</code>.
     */
    public <P extends CustomPacketPayload> void acceptClientbound(CustomPacketPayload.Type<P> type, StreamCodec<ByteBuf, P> streamCodec, ClientPlayNetworking.PlayPayloadHandler<P> handler) {
        this.typeQueue.add(() -> PayloadTypeRegistry.clientboundPlay().register(type, streamCodec));
        this.clientReceiverRelay.add(() -> ClientPlayNetworking.registerGlobalReceiver(type, handler));
    }

    /**
     * Creates and registers a new serverbound payload.
     *
     * @param type The payload type.
     *
     * @param streamCodec The <code>StreamCodec</code> of the payload.
     *
     * @param handler The payload's receiver. Must be a <code>ServerPlayNetworking.PlayPayloadHandler</code>.
     */
    public <P extends CustomPacketPayload> void acceptServerbound(CustomPacketPayload.Type<P> type, StreamCodec<ByteBuf, P> streamCodec, ServerPlayNetworking.PlayPayloadHandler<P> handler) {
        this.typeQueue.add(() -> PayloadTypeRegistry.serverboundPlay().register(type, streamCodec));
        this.serverReceiverRelay.add(() -> ServerPlayNetworking.registerGlobalReceiver(type, handler));
    }

    public void runMain() {
        this.instantiateRelays();

        for (Runnable runnable : this.typeQueue) { // Type all packets
            runnable.run();
        }

        for (Runnable runnable : this.serverReceiverRelay) {
            runnable.run();
        }
    }

    @Environment(EnvType.CLIENT)
    public void runClient() {
        for (Runnable runnable : this.clientReceiverRelay) {
            runnable.run();
        }
    }
}