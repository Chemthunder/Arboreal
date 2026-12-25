package xyz.chemthunder.arboreal.api.core.task.registration;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.NotNull;
import xyz.chemthunder.arboreal.api.core.Arboreal;
import xyz.chemthunder.arboreal.api.core.ArborealTask;
import xyz.chemthunder.arboreal.api.util.objects.KeyMap;

import java.util.Iterator;

/**
 * An experimental approach to creating <code>ResourceKey</code>s that refer to elements created inside of Minecraft's dynamic registries systems.
 *
 * @param <T> The type of object to be created.
 *
 * @author Chemthunder
 */
@SuppressWarnings("unused")
public class DataTask<T> implements ArborealTask, Iterable<T> {
    public final KeyMap<ResourceKey<T>, T> items = new KeyMap<>();
    public final ResourceKey<Registry<T>> registry;

    public final Arboreal arboreal;

    public DataTask(ResourceKey<Registry<T>> registry, Arboreal arboreal) {
        this.registry = registry;
        this.arboreal = arboreal;
    }

    /**
     * Registers a <code>ResourceKey</code> to refer to a created object.
     *
     * @param name The string id of the object. Should be in lowercase, with no spaces.
     *
     * @param obj The object to be registered on behalf of the <code>ResourceKey</code>.
     *
     * @return The <code>ResourceKey</code> of the created object.
     */
    public ResourceKey<T> create(String name, T obj) {
        ResourceKey<T> resource = ResourceKey.create(this.registry, this.arboreal.id(name));
        this.items.put(resource, obj);
        return resource;
    }

    /**
     * Configures a <code>FabricDynamicRegistryProvider</code> to allow for the creation of objects from this task.
     */
    public void configure(HolderLookup.Provider lookup, FabricDynamicRegistryProvider.Entries entries) {
        entries.addAll(lookup.lookupOrThrow(this.registry));
    }

    /**
     * Configures the <code>buildRegistry</code> method used by <code>DataGeneratorEntrypoint</code>s to properly generate the objects from this task.
     *
     * @param set The <code>RegistrySetBuilder</code> provided by the <code>buildRegistry</code> method.
     */
    public void buildRegistry(RegistrySetBuilder set) {
        set.add(this.registry, this::generate);
    }

    /**
     * Generates the objects within this task.
     *
     * @param boot The <code>BootstrapContext</code> to utilize in the generation of objects.
     */
    public void generate(BootstrapContext<T> boot) {
        this.items.forEach(boot::register);
    }

    @NotNull
    public Iterator<T> iterator() {
        return this.items.values().iterator();
    }

    public void runMain() {}

    @Environment(EnvType.CLIENT)
    public void runClient() {}
}
