package net.tyty9009.wondergone.datagen;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.tyty9009.wondergone.Wondergone;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static net.tyty9009.wondergone.Wondergone.MODID;

public class ModBlockStateProvider extends BlockStateProvider{
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(Wondergone.BAKING_STATION.get(),
                new ModelFile.UncheckedModelFile(modLoc("block/baking_station")));
//        blockWithItem(Wondergone.WHITE_ROSE_BUSH);
//        makeCustomflowerBlock(Wondergone.WHITE_ROSE_BUSH.get(), "white_rose_bush_bottom","white_rose_bush_top");
//        makeCustomflowerBlock(Wondergone.BLOODY_ROSE_BUSH.get(), "bloody_rose_bush_bottom","bloody_rose_bush_top");

    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
    public void makeCustomflowerBlock(Block block, String lowerModelName, String upperModelName) {
        Function<BlockState, ConfiguredModel[]> function = state -> customflowerStates(state, block, lowerModelName, upperModelName);

        getVariantBuilder(block).forAllStates(function);
    }
    private ConfiguredModel[] customflowerStates(BlockState state, Block block, String lowerModelName, String upperModelName) {
        DoubleBlockHalf blockHalf = state.getValue(TallFlowerBlock.HALF);
        List<ConfiguredModel> models = new ArrayList<>();

        if (blockHalf == DoubleBlockHalf.LOWER) {
            models.add(new ConfiguredModel(models().cross(lowerModelName,
                    new ResourceLocation(MODID, "block/" + lowerModelName)).renderType("cutout")));
        } else if (blockHalf == DoubleBlockHalf.UPPER) {
            models.add(new ConfiguredModel(models().cross(upperModelName,
                    new ResourceLocation(MODID, "block/" + upperModelName)).renderType("cutout")));
        }

        return models.toArray(new ConfiguredModel[0]);
    }


}
