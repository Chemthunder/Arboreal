package xyz.chemthunder.arboreal.api.enchantment;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Unit;
import net.minecraft.world.item.enchantment.Enchantment;
import org.jetbrains.annotations.ApiStatus;
import xyz.chemthunder.arboreal.api.util.objects.GenericListBuilder;

import java.util.List;

/**
 * An experimental early-access form of creating enchantments via a class-based system.
 *
 * @author Chemthunder
 */
@ApiStatus.Experimental
@SuppressWarnings("unused")
public interface ArborealEnchantment {
    void bootstrap(BootstrapContext<Enchantment> bootstrapContext);

    Identifier identifier();

    interface Complex extends ArborealEnchantment {
        Enchantment.Builder builder(BootstrapContext<Enchantment> bootstrapContext);

        default void bootstrap(BootstrapContext<Enchantment> bootstrapContext) {
            bootstrapContext.register(
                    ResourceKey.create(Registries.ENCHANTMENT, this.identifier()),
                    this.builder(bootstrapContext).build(this.identifier())
            );
        }
    }

    interface Simple extends ArborealEnchantment {
        Enchantment.EnchantmentDefinition define(BootstrapContext<Enchantment> bootstrapContext);

        default List<DataComponentType<Unit>> effects(GenericListBuilder<DataComponentType<Unit>> builder) {
            return builder.build();
        }

        default void bootstrap(BootstrapContext<Enchantment> bootstrapContext) {
            Enchantment.Builder builder = Enchantment.enchantment(this.define(bootstrapContext));

            for (DataComponentType<Unit> unit : this.effects(GenericListBuilder.create())) {
                builder.withEffect(unit);
            }

            bootstrapContext.register(
                    ResourceKey.create(Registries.ENCHANTMENT, this.identifier()),
                    builder.build(this.identifier())
            );
        }
    }
}