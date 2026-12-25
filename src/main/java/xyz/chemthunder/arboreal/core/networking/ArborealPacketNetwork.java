package xyz.chemthunder.arboreal.core.networking;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import xyz.chemthunder.arboreal.api.core.task.extendable.NetworkingTask;
import xyz.chemthunder.arboreal.core.networking.c2s.SetRightClickDownPayload;
import xyz.chemthunder.arboreal.core.networking.s2c.PlayClientSoundPayload;

/**
 * @author Chemthunder
 */
public class ArborealPacketNetwork extends NetworkingTask {
    public void registerTypes() {
        PayloadTypeRegistry.clientboundPlay().register(PlayClientSoundPayload.TYPE, PlayClientSoundPayload.CODEC);

        PayloadTypeRegistry.serverboundPlay().register(SetRightClickDownPayload.TYPE, SetRightClickDownPayload.CODEC);
    }

    public void serverbound() {
        ServerPlayNetworking.registerGlobalReceiver(SetRightClickDownPayload.TYPE, new SetRightClickDownPayload.Receiver());
    }

    @Environment(EnvType.CLIENT)
    public void clientbound() {
        ClientPlayNetworking.registerGlobalReceiver(PlayClientSoundPayload.TYPE, new PlayClientSoundPayload.Receiver());
    }
}
