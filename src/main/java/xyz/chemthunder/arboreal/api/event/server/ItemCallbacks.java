package xyz.chemthunder.arboreal.api.event.server;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import xyz.chemthunder.arboreal.api.event.ArborealEvent;
import xyz.chemthunder.arboreal.api.util.EventUtil;

import java.util.function.Consumer;

/**
 * @author Chemthunder
 */
@SuppressWarnings("unused")
public interface ItemCallbacks {
    Event<InventoryTick> INVENTORY_TICK = EventFactory.createArrayBacked(InventoryTick.class,
            events -> (
                    stack,
                    level,
                    entity,
                    slot
            ) -> {
                for (InventoryTick event : EventUtil.sortAndCollectEvents(events, InventoryTick::getPriority)) {
                    event.tick(stack, level, entity, slot);
                }
            }
    );

    Event<InjectTooltip> INJECT_TOOLTIP = EventFactory.createArrayBacked(InjectTooltip.class,
            events -> (
                    instance,
                    context,
                    displayComponent,
                    player,
                    tooltipFlag,
                    builder
            ) -> {
                for (InjectTooltip event : EventUtil.sortAndCollectEvents(events, InjectTooltip::getPriority)) {
                    event.append(instance, context, displayComponent, player, tooltipFlag, builder);
                }
            }
    );

    interface InventoryTick extends ArborealEvent {
        void tick(ItemStack stack, Level level, @Nullable Entity entity, EquipmentSlot slot);
    }

    interface InjectTooltip extends ArborealEvent {
        void append(
                ItemStack stack,
                Item.TooltipContext context,
                TooltipDisplay display,
                @Nullable Player player,
                TooltipFlag tooltipFlag,
                Consumer<Component> builder
        );
    }
}
