package xyz.chemthunder.arboreal.api.core.task.registration;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import xyz.chemthunder.arboreal.api.core.Arboreal;
import xyz.chemthunder.arboreal.api.core.ArborealTask;
import xyz.chemthunder.arboreal.api.util.objects.KeyMap;
import xyz.chemthunder.arboreal.core.ArborealCore;

import java.util.Iterator;

/**
 * Used to register objects to Minecraft's built-in registry systems, while streamlining the process.
 *
 * @param <T> The type of objects to be registered.
 *
 * @author Chemthunder
 */
@ApiStatus.NonExtendable
@SuppressWarnings("unused")
public class RegisterTask<T> implements ArborealTask, Iterable<T> {
    public final KeyMap<String, T> items = new KeyMap<>();
    public final Registry<T> registry;

    public final Arboreal arboreal;

    public RegisterTask(Registry<T> registry, Arboreal arboreal) {
        this.registry = registry;
        this.arboreal = arboreal;
    }

    /**
     * Registers a new object to Minecraft.
     *
     * @param name The id of the object to be used in Minecraft's registries. Must be in lowercase, with no spaces.
     *
     * @param object The object to be registered.
     *
     * @return The registered object.
     */
    public <U extends T> U register(String name, U object) {
        this.items.put(name, object);
        return object;
    }

    /**
     * Creates a new <code>ResourceKey</code> to be used when creating certain objects, such as items or blocks.
     *
     * @param name The id of the object to be used. Must be in lowercase, with no spaces.
     *
     * @return The newly created <code>ResourceKey</code>.
     */
    public ResourceKey<T> keyOf(String name) {
        return ResourceKey.create(this.registry.key(), this.arboreal.id(name));
    }

    @NotNull
    public Iterator<T> iterator() {
        return this.items.values().iterator();
    }

    public void runMain() {
        for (T obj : items.values()) {
            Registry.register(this.registry, this.arboreal.id(items.getFromVal(obj)), obj);

            if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
                ArborealCore.LOGGER.info("Registered object: {}", this.arboreal.id(items.getFromVal(obj)));
            }
        }
    }

    @Environment(EnvType.CLIENT)
    public void runClient() {}
}
