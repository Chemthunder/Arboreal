package xyz.chemthunder.arboreal.api.core.task.record;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import xyz.chemthunder.arboreal.api.core.Arboreal;
import xyz.chemthunder.arboreal.api.core.ArborealTask;

/**
 * Used to create new instances of <code>TagKey</code>s.
 *
 * @param registry The <code>Registry</code> of the created <code>TagKey</code>s.
 *
 * @param <T> The type of the created <code>TagKey</code>s.
 *
 * @author Chemthunder
 */
@SuppressWarnings("unused")
public record TagTask<T>(ResourceKey<Registry<T>> registry, Arboreal arboreal) implements ArborealTask {

    /**
     * Creates a new <code>TagKey</code>.
     *
     * @param name The string id of the <code>TagKey</code>. Must be in lowercase, with no spaces.
     *
     * @return The newly created <code>TagKey</code>.
     */
    public TagKey<T> create(String name) {
        return TagKey.create(this.registry, this.arboreal.id(name));
    }

    public void runMain() {}

    @Environment(EnvType.CLIENT)
    public void runClient() {}
}
