package org.chemthunder.arboreal.api.core;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * <p> The main core for many of Arboreal's systems depend on, primarily registration. </p>
 * <p> Tasks will run from the top down, with tasks added at the start of the initialization process running first. </p>
 *
 * @author Chemthunder
 */
public interface ArborealTask {
    /**
     * Is run when the dedicated Arboreal instance is initialized in the main mod initializer.
     */
    void runMain();

    /**
     * Is run when the dedicated Arboreal instance is initialized in the client mod initializer.
     */
    @Environment(EnvType.CLIENT)
    void runClient();
}
