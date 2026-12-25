package xyz.chemthunder.arboreal_test.index;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import xyz.chemthunder.arboreal.api.core.task.registration.RegisterTask;
import xyz.chemthunder.arboreal_test.ArborealTest;

/**
 * @author Chemthunder
 */
public interface ATItems {
    RegisterTask<Item> task = ArborealTest.MAIN.createTask(RegisterTask::new, BuiltInRegistries.ITEM);

    Item TEST = task.register("test", new Item(new Item.Properties().stacksTo(4)));
}
