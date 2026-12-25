package xyz.chemthunder.arboreal.api.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/**
 * @author Chemthunder
 */
@SuppressWarnings("unused")
public abstract class Constants {
    public static final ResourceKey<Level> DIM_OVERWORLD = ResourceKey.create(Registries.DIMENSION, Identifier.withDefaultNamespace("overworld"));
    public static final ResourceKey<Level> DIM_NETHER = ResourceKey.create(Registries.DIMENSION, Identifier.withDefaultNamespace("the_nether"));
    public static final ResourceKey<Level> DIM_END = ResourceKey.create(Registries.DIMENSION, Identifier.withDefaultNamespace("the_end"));
}