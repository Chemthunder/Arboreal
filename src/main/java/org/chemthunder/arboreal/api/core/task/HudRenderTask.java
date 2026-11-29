package org.chemthunder.arboreal.api.core.task;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.chemthunder.arboreal.api.core.Arboreal;
import org.chemthunder.arboreal.api.core.ArborealTask;

/**
 * Allows for the easy registration of objects to be rendered on the hud.
 *
 * @author Chemthunder
 */
@SuppressWarnings("unused")
public abstract class HudRenderTask implements ArborealTask {
    public final String id;

    public final Arboreal arboreal;

    /**
     * The simple step in creating a new <code>HudRenderTask</code>.
     *
     * @param id The id of the hud element, and by extension, the <code>HudRenderTask</code>.
     */
    private HudRenderTask(String id, Arboreal arboreal) {
        this.arboreal = arboreal;
        this.id = id;
    }

    /**
     * Runs at the start of every client tick.
     */
    public abstract void tick(Minecraft client);

    /**
     * The actual method that provides what should be rendered.
     */
    public abstract void render(GuiGraphicsExtractor graphicsExtractor, DeltaTracker tracker);

    public void runMain() {}

    @Environment(EnvType.CLIENT)
    public void runClient() {
        ClientTickEvents.START_CLIENT_TICK.register(this::tick);
        HudElementRegistry.addFirst(this.arboreal.id(this.id), this::render);
    }
}
