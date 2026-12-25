package xyz.chemthunder.arboreal.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.chemthunder.arboreal.api.event.server.ItemCallbacks;
import xyz.chemthunder.arboreal.api.item.Tooltip;

import java.util.function.Consumer;

/**
 * @author Chemthunder
 */
@Mixin(value = ItemStack.class)
public abstract class ItemStackMixin {
    @Inject(method = "addDetailsToTooltip", at = @At(value = "HEAD"))
    private void arboreal$ImplementTooltip(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder, CallbackInfo ci) {
        ItemStack stack = (ItemStack) (Object) this;

        if (stack.getItem() instanceof Tooltip tooltip) {
            tooltip.append(stack, context, display, player, tooltipFlag, builder);
        }

        ItemCallbacks.INJECT_TOOLTIP.invoker().append(stack, context, display, player, tooltipFlag, builder);
    }

    @Inject(
            method = "inventoryTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/Item;inventoryTick(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/EquipmentSlot;)V"
            )
    )
    private void arboreal$ItemCallbacks$InventoryTick(Level level, Entity owner, EquipmentSlot slot, CallbackInfo ci) {
        ItemStack stack = (ItemStack) (Object) this;
        ItemCallbacks.INVENTORY_TICK.invoker().tick(stack, level, owner, slot);
    }
}
