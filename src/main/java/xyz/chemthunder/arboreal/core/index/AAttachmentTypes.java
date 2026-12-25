package xyz.chemthunder.arboreal.core.index;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;
import xyz.chemthunder.arboreal.api.core.task.record.AttachmentTask;
import xyz.chemthunder.arboreal.core.ArborealCore;

/**
 * @author Chemthunder
 */
public interface AAttachmentTypes {
    AttachmentTask TASK = ArborealCore.MAIN.createTask(AttachmentTask::new);

    AttachmentType<Boolean> RIGHT_CLICK_DOWN = TASK.create(
            "right_click_down",
            builder -> builder
                    .persistent(Codec.BOOL)
                    .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
                    .initializer(() -> false)
    );
}
