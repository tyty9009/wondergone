package net.tyty9009.wondergone.block.entity;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tyty9009.wondergone.Wondergone;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Wondergone.MODID);

    public static final RegistryObject<BlockEntityType<BakingStationBlockEntity>> BAKING_STATION_BE =
            BLOCK_ENTITIES.register("baking_station_be", () ->
                    BlockEntityType.Builder.of(BakingStationBlockEntity::new, Wondergone.BAKING_STATION.get()).build(null));

    public static void register(IEventBus eventBus){
        BLOCK_ENTITIES.register(eventBus);
    }
}
