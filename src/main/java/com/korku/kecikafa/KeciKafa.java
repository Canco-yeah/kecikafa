package com.korku.kecikafa;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;

public class KeciKafa implements ModInitializer {
    public static final String MOD_ID = "kecikafa";

    public static final ResourceKey<EntityType<?>> GOAT_STALKER_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, id("goat_stalker"));

    public static final EntityType<GoatStalker> GOAT_STALKER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, GOAT_STALKER_KEY,
            EntityType.Builder.<GoatStalker>of(GoatStalker::new, MobCategory.MONSTER)
                    .sized(0.9F, 2.6F)
                    .eyeHeight(2.1F)
                    .build(GOAT_STALKER_KEY));

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(GOAT_STALKER, GoatStalker.createAttributes());
        SpawnPlacements.register(GOAT_STALKER, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GoatStalker::canSpawn);
        // Doğma sıklığı: ağırlık 15, her seferde 1 tane
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER,
                GOAT_STALKER, 15, 1, 1);
    }
}
