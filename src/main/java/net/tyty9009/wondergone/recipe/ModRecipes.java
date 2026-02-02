package net.tyty9009.wondergone.recipe;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tyty9009.wondergone.Wondergone;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, Wondergone.MODID);


    public static final RegistryObject<RecipeSerializer<BakingStationRecipe>> BAKING_STATION_SERIALIZER =
            SERIALIZERS.register("baking_station",()-> BakingStationRecipe.Serializer.INSTANCE);


    public static void register(IEventBus eventBus) {SERIALIZERS.register(eventBus);}
}
