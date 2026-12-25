package xyz.chemthunder.arboreal.api.core.task.record;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import xyz.chemthunder.arboreal.api.core.Arboreal;
import xyz.chemthunder.arboreal.api.core.ArborealTask;

import java.util.function.Consumer;

/**
 * Used to provide an already created method to register <code>AttachmentType</code>s.
 *
 * @author Chemthunder
 */
@SuppressWarnings("unused")
public record AttachmentTask(Arboreal arboreal) implements ArborealTask {

    /**
     * Creates a new <code>AttachmentType</code>.
     *
     * @param name The string id of the <code>AttachmentType</code>. Must be in lowercase, with no spaces.
     *
     * @param consumer The building function of the <code>AttachmentType</code>.
     *
     * @return The newly created <code>AttachmentType</code>.
     *
     * @param <T> The type of the value to be held in the <code>AttachmentType</code>.
     */
    public <T> AttachmentType<T> create(String name, Consumer<AttachmentRegistry.Builder<T>> consumer) {
        return AttachmentRegistry.create(this.arboreal.id(name), consumer);
    }

    public void runMain() {}

    @Environment(EnvType.CLIENT)
    public void runClient() {}
}
