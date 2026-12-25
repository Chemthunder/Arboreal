package xyz.chemthunder.arboreal.api.event.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import xyz.chemthunder.arboreal.api.event.ArborealEvent;
import xyz.chemthunder.arboreal.api.util.EventUtil;

/**
 * @author Chemthunder
 */
@Environment(EnvType.CLIENT)
public interface UpdateRenderStateCallback extends ArborealEvent {
    Event<UpdateRenderStateCallback> EVENT = EventFactory.createArrayBacked(UpdateRenderStateCallback.class,
            events -> (
                    entity,
                    renderState
            ) -> {
                for (UpdateRenderStateCallback event : EventUtil.sortAndCollectEvents(events, UpdateRenderStateCallback::getPriority)) {
                    event.updateRenderState(entity, renderState);
                }
            }
    );

    void updateRenderState(LivingEntity living, LivingEntityRenderState renderState);
}