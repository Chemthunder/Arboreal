package org.chemthunder.arboreal.api.core.task;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import org.chemthunder.arboreal.api.core.ArborealTask;
import org.chemthunder.arboreal.core.ArborealCore;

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
