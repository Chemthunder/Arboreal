package xyz.chemthunder.arboreal.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import xyz.chemthunder.arboreal.api.event.client.LeftClickCallback;
import xyz.chemthunder.arboreal.core.networking.c2s.SetRightClickDownPayload;

/**
 * @author Chemthunder
 */
@Environment(EnvType.CLIENT)
@Mixin(value = Minecraft.class)
public abstract class MinecraftMixin {
    @Shadow @Final public Options options;

    @Unique private boolean arboreal$rightClickDown = false;

    @WrapOperation(
            method = "handleKeybinds",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/Minecraft;continueAttack(Z)V"
            )
    )
    private void arboreal$LeftClickCallback(Minecraft instance, boolean down, Operation<Void> original) {
        if (this.options.keyAttack.isDown()) {
            LeftClickCallback.EVENT.invoker().onLeftClick((Minecraft) (Object) this);
        }

        boolean rightClick = this.options.keyUse.isDown();
        
        if (rightClick != this.arboreal$rightClickDown) {
            this.arboreal$rightClickDown = rightClick;
            ClientPlayNetworking.send(new SetRightClickDownPayload(rightClick));
        }
        original.call(instance, down);
    }
}
