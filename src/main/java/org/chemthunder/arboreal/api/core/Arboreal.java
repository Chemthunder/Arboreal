package org.chemthunder.arboreal.api.core;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resources.Identifier;
import org.chemthunder.arboreal.core.ArborealCore;
import org.jetbrains.annotations.ApiStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * <p>The <code>Arboreal</code> class is main form of interacting with many of Arboreal's utilities, such as tasks.</p>
 *
 * <p>Only one instance of this class should be created, preferably in your <code>ModInitializer</code>, and only use your mod's id for creation of the instance.</p>
 *
 * <p>All objects created using the instance of Arboreal will be registered and logged under the given mod id, so always make sure it matches your mod's id.</p>
 *
 * @author Chemthunder
 */
@ApiStatus.NonExtendable // Should never be extended, only created.
@SuppressWarnings("unused")
public class Arboreal {
    protected final List<ArborealTask> tasks = new ArrayList<>();

    private final String modId;

    public Arboreal(String modId) {
        this.modId = modId;
    }

    /**
     * Creates an <code>Identifier</code> using the stored mod id.
     *
     * <p>This method is usually only used internally.</p>
     *
     * @param path The path of the <code>Identifier</code>.
     *
     * @return the newly created <code>Identifier</code>.
     */
    public Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(modId, path);
    }

    /**
     * Creates a new instance of an <code>ArborealTask</code>, automatically filling in the need for an <code>Arboreal</code>.
     *
     * @param createFn The function utilized to create the <code>ArborealTask</code>.
     *
     * @return the newly created task.
     *
     * <p>
     *      <code>
     *          public static final IndexTask TASK = MyMod.INSTANCE.createTask(IndexTask::new);
     *      </code>
     * </p>
     *
     * @param <T> The class of the task to be created.
     */
    public <T extends ArborealTask> T createTask(Function<Arboreal, T> createFn) {
        return createFn.apply(this);
    }

    /**
     * A more advanced version of automatically creating instances of <code>ArborealTask</code>s.
     *
     * @param createFn The function utilized to create the <code>ArborealTask</code>, including the given value.
     *
     * @param value The value to fill in inside the constructor of the created <code>ArborealTask</code>.
     *
     * @return The newly created task.
     *
     * <p>
     *     <code>
     *          public static final RegisterTask<Item> TASK = MyMod.INSTANCE.createTask(RegisterTask::new, BuiltinRegistries.ITEM);
     *     </code>
     * </p>
     *
     * @param <T> The class of the task to be created.
     *
     * @param <A> The class of the parameter required to create an instance of the created task.
     */
    public <T extends ArborealTask, A> T createTask(BiFunction<A, Arboreal, T> createFn, A value) {
        return createFn.apply(value, this);
    }

    /**
     * Collects and returns all tasks within the <code>Arboreal</code>.
     *
     * <p>Preferably only used internally.</p>
     *
     * @return The tasks within the <code>Arboreal</code>.
     */
    @ApiStatus.Internal
    public List<ArborealTask> getTasks() {
        return this.tasks;
    }

    /**
     * Adds, or registers, an <code>ArborealTask</code> to the <code>Arboreal</code>.
     *
     * @param task The task to add.
     */
    public void addHandler(ArborealTask task) {
        this.tasks.add(task);
    }

    /**
     * Adds, or registers, an <code>ArborealTask</code> as a <code>Supplier</code> to the <code>Arboreal</code>.
     *
     * @param task The task to add.
     */
    public void addHandler(Supplier<ArborealTask> task) {
        this.tasks.add(task.get());
    }

    /**
     * Initializes all tasks within the <code>Arboreal</code>, running the <code>runMain</code> method for each.
     *
     * <p>Runs all tasks inside the <code>Arboreal</code>, in the order of the tasks being added.</p>
     *
     * <p>Should only be placed at the end of the <code>onInitialize</code> method.</p>
     */
    public void initMain() {
        this.tasks.forEach(ArborealTask::runMain);
        ArborealCore.LOGGER.info("[MAIN] Completed tasks for {}", this.modId);
    }

    /**
     * Initializes all tasks within the <code>Arboreal</code>, running the <code>runMain</code> method for each, as well as calling a <code>Runnable</code> before initializing.
     *
     * <p>Runs all tasks inside the <code>Arboreal</code>, in the order of the tasks being added.</p>
     *
     * <p>Can be placed anywhere in the <code>onInitialize</code> method, as the <code>Runnable</code> could be used to add tasks.</p>
     *
     * @param runnable The <code>Runnable</code> to run before fully initializing. This <code>Runnable</code> will always be called first.
     */
    public void initMain(Runnable runnable) {
        runnable.run();
        initMain();
    }

    /**
     * Initializes all tasks within the <code>Arboreal</code>, running the <code>runClient</code> method for each.
     *
     * <p>Runs all tasks inside the <code>Arboreal</code>, in the order of the tasks being added.</p>
     *
     * <p>Must be placed at the end of the <code>onInitializeClient</code> method in the <code>ClientModInitializer</code>.</p>
     */
    @Environment(EnvType.CLIENT)
    public void initClient() {
        this.tasks.forEach(ArborealTask::runClient);
        ArborealCore.LOGGER.info("[CLIENT] Completed tasks for {}", this.modId);
    }

    /**
     * Initializes all tasks within the <code>Arboreal</code>, running the <code>runClient</code> method for each, as well as calling a <code>Runnable</code> before initializing.
     *
     * <p>Runs all tasks inside the <code>Arboreal</code>, in the order of the tasks being added.</p>
     *
     * <p>Can be placed anywhere in the <code>onInitializeClient</code> method, as the <code>Runnable</code> could be used to add tasks.</p>
     *
     * @param runnable The <code>Runnable</code> to run before fully initializing. This <code>Runnable</code> will always be called first.
     */
    @Environment(EnvType.CLIENT)
    public void initClient(Runnable runnable) {
        runnable.run();
        initClient();
    }
}
