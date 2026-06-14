package com.war.registry;

import com.war.War;
import com.war.entity.Wind;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        return Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(War.MOD_ID, name)),
                builder.build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(War.MOD_ID, name))));
    }
    public static final EntityType<Wind> WIND = register(
            "wind",
            EntityType.Builder.of(Wind::new, MobCategory.MISC)
                    .sized(0.8F, 0.3F)
                    .eyeHeight(0.3F)
    );
    public static void initialize(){

    }
}
