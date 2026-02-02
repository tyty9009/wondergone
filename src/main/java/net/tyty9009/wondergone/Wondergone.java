package net.tyty9009.wondergone;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tyty9009.wondergone.block.custom.BakingStation;
import net.tyty9009.wondergone.block.entity.ModBlockEntities;
import net.tyty9009.wondergone.item.ModFoods;
import net.tyty9009.wondergone.item.custom.CoinPouch;
import net.tyty9009.wondergone.item.custom.WonderEssence;
import net.tyty9009.wondergone.recipe.ModRecipes;
import net.tyty9009.wondergone.screen.BakingStationScreen;
import net.tyty9009.wondergone.screen.ModMenuTypes;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Wondergone.MODID)
public class Wondergone {

    // Define mod id in a common place for everything to reference
    public static final String MODID = "wondergone";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold Blocks which will all be registered under the "wondergone" namespace
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "wondergone" namespace
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "wondergone" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Creates a new Block with the id "wondergone:example_block", combining the namespace and path
    public static final RegistryObject<Block> WHITE_ROSE_BUSH = BLOCKS.register("white_rose_bush", () -> new TallFlowerBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> BLOODY_ROSE_BUSH = BLOCKS.register("bloody_rose_bush", () -> new TallFlowerBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> BAKING_STATION = BLOCKS.register("baking_station", () -> new BakingStation(BlockBehaviour.Properties.copy(Blocks.BARREL).noOcclusion()));




    public static final RegistryObject<Item> COIN_POUCH = ITEMS.register("coin_pouch", () -> new CoinPouch(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WONDER_ESSENCE = ITEMS.register("wonder_essence", () -> new WonderEssence(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> ROSE_CANE = ITEMS.register("rose_cane", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WARRENS_WATCH = ITEMS.register("warrens_watch", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> BASE_WATCH = ITEMS.register("base_watch", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> BRUSH_WATCH = ITEMS.register("brush_watch", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> BADMANS_WATCH = ITEMS.register("badmans_watch", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> PLATE = ITEMS.register("plate", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BUTTER = ITEMS.register("butter", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SALT = ITEMS.register("salt", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COCOA_POWDER = ITEMS.register("cocoa_powder", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> INVISIBLE_FEATHER = ITEMS.register("invisible_feather", () -> new Item(new Item.Properties()));


    public static final RegistryObject<Item> WHITE_ROSE_BUSH_ITEM = ITEMS.register("white_rose_bush", () -> new BlockItem(WHITE_ROSE_BUSH.get(), new Item.Properties()));
    public static final RegistryObject<Item> BLOODY_ROSE_BUSH_ITEM = ITEMS.register("bloody_rose_bush", () -> new BlockItem(BLOODY_ROSE_BUSH.get(), new Item.Properties()));
    public static final RegistryObject<Item> BAKING_STATION_ITEM = ITEMS.register("baking_station", () -> new BlockItem(BAKING_STATION.get(), new Item.Properties()));



    // food items
    // HAZELNUT
    public static final RegistryObject<Item> HAZELNUT_CAKE_WHITE = ITEMS.register("hazelnut_cake_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_ORANGE = ITEMS.register("hazelnut_cake_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_MAGENTA = ITEMS.register("hazelnut_cake_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_LIGHT_BLUE = ITEMS.register("hazelnut_cake_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_YELLOW = ITEMS.register("hazelnut_cake_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_LIME = ITEMS.register("hazelnut_cake_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_PINK = ITEMS.register("hazelnut_cake_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_GRAY = ITEMS.register("hazelnut_cake_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_LIGHT_GRAY = ITEMS.register("hazelnut_cake_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_CYAN = ITEMS.register("hazelnut_cake_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_PURPLE = ITEMS.register("hazelnut_cake_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_BLUE = ITEMS.register("hazelnut_cake_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_BROWN = ITEMS.register("hazelnut_cake_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_GREEN = ITEMS.register("hazelnut_cake_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_RED = ITEMS.register("hazelnut_cake_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> HAZELNUT_CAKE_BLACK = ITEMS.register("hazelnut_cake_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    //  STRAWBERRY
    public static final RegistryObject<Item> STRAWBERRY_CAKE_WHITE = ITEMS.register("strawberry_cake_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_ORANGE = ITEMS.register("strawberry_cake_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_MAGENTA = ITEMS.register("strawberry_cake_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_LIGHT_BLUE = ITEMS.register("strawberry_cake_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_YELLOW = ITEMS.register("strawberry_cake_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_LIME = ITEMS.register("strawberry_cake_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_PINK = ITEMS.register("strawberry_cake_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_GRAY = ITEMS.register("strawberry_cake_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_LIGHT_GRAY = ITEMS.register("strawberry_cake_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_CYAN = ITEMS.register("strawberry_cake_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_PURPLE = ITEMS.register("strawberry_cake_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_BLUE = ITEMS.register("strawberry_cake_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_BROWN = ITEMS.register("strawberry_cake_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_GREEN = ITEMS.register("strawberry_cake_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_RED = ITEMS.register("strawberry_cake_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> STRAWBERRY_CAKE_BLACK = ITEMS.register("strawberry_cake_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> SWIRL_COOKIE_WHITE = ITEMS.register("swirl_cookie_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_ORANGE = ITEMS.register("swirl_cookie_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_MAGENTA = ITEMS.register("swirl_cookie_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_LIGHT_BLUE = ITEMS.register("swirl_cookie_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_YELLOW = ITEMS.register("swirl_cookie_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_LIME = ITEMS.register("swirl_cookie_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_PINK = ITEMS.register("swirl_cookie_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_GRAY = ITEMS.register("swirl_cookie_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_LIGHT_GRAY = ITEMS.register("swirl_cookie_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_CYAN = ITEMS.register("swirl_cookie_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_PURPLE = ITEMS.register("swirl_cookie_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_BLUE = ITEMS.register("swirl_cookie_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_BROWN = ITEMS.register("swirl_cookie_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_GREEN = ITEMS.register("swirl_cookie_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_RED = ITEMS.register("swirl_cookie_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> SWIRL_COOKIE_BLACK = ITEMS.register("swirl_cookie_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> LOAF_CAKE_WHITE = ITEMS.register("loaf_cake_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_ORANGE = ITEMS.register("loaf_cake_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_MAGENTA = ITEMS.register("loaf_cake_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_LIGHT_BLUE = ITEMS.register("loaf_cake_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_YELLOW = ITEMS.register("loaf_cake_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_LIME = ITEMS.register("loaf_cake_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_PINK = ITEMS.register("loaf_cake_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_GRAY = ITEMS.register("loaf_cake_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_LIGHT_GRAY = ITEMS.register("loaf_cake_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_CYAN = ITEMS.register("loaf_cake_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_PURPLE = ITEMS.register("loaf_cake_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_BLUE = ITEMS.register("loaf_cake_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_BROWN = ITEMS.register("loaf_cake_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_GREEN = ITEMS.register("loaf_cake_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_RED = ITEMS.register("loaf_cake_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> LOAF_CAKE_BLACK = ITEMS.register("loaf_cake_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> MACRONS_WHITE = ITEMS.register("macrons_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_ORANGE = ITEMS.register("macrons_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_MAGENTA = ITEMS.register("macrons_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_LIGHT_BLUE = ITEMS.register("macrons_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_YELLOW = ITEMS.register("macrons_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_LIME = ITEMS.register("macrons_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_PINK = ITEMS.register("macrons_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_GRAY = ITEMS.register("macrons_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_LIGHT_GRAY = ITEMS.register("macrons_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_CYAN = ITEMS.register("macrons_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_PURPLE = ITEMS.register("macrons_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_BLUE = ITEMS.register("macrons_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_BROWN = ITEMS.register("macrons_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_GREEN = ITEMS.register("macrons_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_RED = ITEMS.register("macrons_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MACRONS_BLACK = ITEMS.register("macrons_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> MANGO_CAKE_WHITE = ITEMS.register("mango_cake_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_ORANGE = ITEMS.register("mango_cake_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_MAGENTA = ITEMS.register("mango_cake_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_LIGHT_BLUE = ITEMS.register("mango_cake_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_YELLOW = ITEMS.register("mango_cake_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_LIME = ITEMS.register("mango_cake_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_PINK = ITEMS.register("mango_cake_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_GRAY = ITEMS.register("mango_cake_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_LIGHT_GRAY = ITEMS.register("mango_cake_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_CYAN = ITEMS.register("mango_cake_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_PURPLE = ITEMS.register("mango_cake_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_BLUE = ITEMS.register("mango_cake_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_BROWN = ITEMS.register("mango_cake_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_GREEN = ITEMS.register("mango_cake_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_RED = ITEMS.register("mango_cake_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> MANGO_CAKE_BLACK = ITEMS.register("mango_cake_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> CAT_CAKE_WHITE = ITEMS.register("cat_cake_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_ORANGE = ITEMS.register("cat_cake_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_MAGENTA = ITEMS.register("cat_cake_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_LIGHT_BLUE = ITEMS.register("cat_cake_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_YELLOW = ITEMS.register("cat_cake_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_LIME = ITEMS.register("cat_cake_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_PINK = ITEMS.register("cat_cake_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_GRAY = ITEMS.register("cat_cake_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_LIGHT_GRAY = ITEMS.register("cat_cake_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_CYAN = ITEMS.register("cat_cake_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_PURPLE = ITEMS.register("cat_cake_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_BLUE = ITEMS.register("cat_cake_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_BROWN = ITEMS.register("cat_cake_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_GREEN = ITEMS.register("cat_cake_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_RED = ITEMS.register("cat_cake_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAT_CAKE_BLACK = ITEMS.register("cat_cake_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> CAKE_ROLL_WHITE = ITEMS.register("cake_roll_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_ORANGE = ITEMS.register("cake_roll_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_MAGENTA = ITEMS.register("cake_roll_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_LIGHT_BLUE = ITEMS.register("cake_roll_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_YELLOW = ITEMS.register("cake_roll_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_LIME = ITEMS.register("cake_roll_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_PINK = ITEMS.register("cake_roll_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_GRAY = ITEMS.register("cake_roll_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_LIGHT_GRAY = ITEMS.register("cake_roll_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_CYAN = ITEMS.register("cake_roll_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_PURPLE = ITEMS.register("cake_roll_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_BLUE = ITEMS.register("cake_roll_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_BROWN = ITEMS.register("cake_roll_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_GREEN = ITEMS.register("cake_roll_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_RED = ITEMS.register("cake_roll_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CAKE_ROLL_BLACK = ITEMS.register("cake_roll_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> BERRY_CAKE_WHITE = ITEMS.register("berry_cake_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_ORANGE = ITEMS.register("berry_cake_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_MAGENTA = ITEMS.register("berry_cake_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_LIGHT_BLUE = ITEMS.register("berry_cake_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_YELLOW = ITEMS.register("berry_cake_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_LIME = ITEMS.register("berry_cake_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_PINK = ITEMS.register("berry_cake_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_GRAY = ITEMS.register("berry_cake_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_LIGHT_GRAY = ITEMS.register("berry_cake_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_CYAN = ITEMS.register("berry_cake_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_PURPLE = ITEMS.register("berry_cake_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_BLUE = ITEMS.register("berry_cake_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_BROWN = ITEMS.register("berry_cake_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_GREEN = ITEMS.register("berry_cake_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_RED = ITEMS.register("berry_cake_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> BERRY_CAKE_BLACK = ITEMS.register("berry_cake_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> ORANGE_CAKE_WHITE = ITEMS.register("orange_cake_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_ORANGE = ITEMS.register("orange_cake_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_MAGENTA = ITEMS.register("orange_cake_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_LIGHT_BLUE = ITEMS.register("orange_cake_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_YELLOW = ITEMS.register("orange_cake_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_LIME = ITEMS.register("orange_cake_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_PINK = ITEMS.register("orange_cake_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_GRAY = ITEMS.register("orange_cake_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_LIGHT_GRAY = ITEMS.register("orange_cake_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_CYAN = ITEMS.register("orange_cake_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_PURPLE = ITEMS.register("orange_cake_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_BLUE = ITEMS.register("orange_cake_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_BROWN = ITEMS.register("orange_cake_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_GREEN = ITEMS.register("orange_cake_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_RED = ITEMS.register("orange_cake_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> ORANGE_CAKE_BLACK = ITEMS.register("orange_cake_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_WHITE = ITEMS.register("chocolate_covered_strawberry_white", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_ORANGE = ITEMS.register("chocolate_covered_strawberry_orange", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_MAGENTA = ITEMS.register("chocolate_covered_strawberry_magenta", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_LIGHT_BLUE = ITEMS.register("chocolate_covered_strawberry_light_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_YELLOW = ITEMS.register("chocolate_covered_strawberry_yellow", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_LIME = ITEMS.register("chocolate_covered_strawberry_lime", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_PINK = ITEMS.register("chocolate_covered_strawberry_pink", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_GRAY = ITEMS.register("chocolate_covered_strawberry_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_LIGHT_GRAY = ITEMS.register("chocolate_covered_strawberry_light_gray", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_CYAN = ITEMS.register("chocolate_covered_strawberry_cyan", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_PURPLE = ITEMS.register("chocolate_covered_strawberry_purple", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_BLUE = ITEMS.register("chocolate_covered_strawberry_blue", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_BROWN = ITEMS.register("chocolate_covered_strawberry_brown", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_GREEN = ITEMS.register("chocolate_covered_strawberry_green", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_RED = ITEMS.register("chocolate_covered_strawberry_red", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CHOCOLATE_COVERED_STRAWBERRY_BLACK = ITEMS.register("chocolate_covered_strawberry_black", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> CUPCAKE_CHOCOLATE = ITEMS.register("cupcake_chocolate", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_COOKIES_AND_CREME = ITEMS.register("cupcake_cookies_and_creme", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_COSMIC = ITEMS.register("cupcake_cosmic", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_LAVENDER = ITEMS.register("cupcake_lavender", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_LEMON = ITEMS.register("cupcake_lemon", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_MATCHA = ITEMS.register("cupcake_matcha", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_PEACH = ITEMS.register("cupcake_peach", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_RED_VELVET = ITEMS.register("cupcake_red_velvet", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_STRAWBERRY = ITEMS.register("cupcake_strawberry", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_TRIPLE_CHOCOLATE = ITEMS.register("cupcake_triple_chocolate", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_UNICORN = ITEMS.register("cupcake_unicorn", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_VANILLA = ITEMS.register("cupcake_vanilla", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> CUPCAKE_WATERMELON = ITEMS.register("cupcake_watermelon", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> PANCAKES = ITEMS.register("pancakes", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> PANCAKES_BERRIES_AND_CREAM = ITEMS.register("pancakes_berries_and_cream", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> PANCAKES_BLUEBERRY = ITEMS.register("pancakes_blueberry", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> PANCAKES_BREAKFAST = ITEMS.register("pancakes_breakfast", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> PANCAKES_CHOCOLATE = ITEMS.register("pancakes_chocolate", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> PANCAKES_MATCHA = ITEMS.register("pancakes_matcha", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));
    public static final RegistryObject<Item> PANCAKES_STRAWBERRY = ITEMS.register("pancakes_strawberry", () -> new Item(new Item.Properties().food(ModFoods.HAZELNUT_CAKE)));

    public static final RegistryObject<Item> CHESH_COIN = ITEMS.register("chesh_coin", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PRISMATIC_COIN = ITEMS.register("prismatic_coin", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CLOCKWORK_COIN_COPPER = ITEMS.register("clockwork_coin_copper", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CLOCKWORK_COIN_SILVER = ITEMS.register("clockwork_coin_silver", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CLOCKWORK_COIN_GOLD = ITEMS.register("clockwork_coin_gold", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CLOCKWORK_COIN_PLATINUM = ITEMS.register("clockwork_coin_platinum", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GARDEN_COIN_COPPER = ITEMS.register("garden_coin_copper", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GARDEN_COIN_SILVER = ITEMS.register("garden_coin_silver", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GARDEN_COIN_GOLD = ITEMS.register("garden_coin_gold", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GARDEN_COIN_PLATINUM = ITEMS.register("garden_coin_platinum", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MUSHROOM_COIN_COPPER = ITEMS.register("mushroom_coin_copper", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MUSHROOM_COIN_SILVER = ITEMS.register("mushroom_coin_silver", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MUSHROOM_COIN_GOLD = ITEMS.register("mushroom_coin_gold", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MUSHROOM_COIN_PLATINUM = ITEMS.register("mushroom_coin_platinum", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> QUEEN_COIN_COPPER = ITEMS.register("queen_coin_copper", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> QUEEN_COIN_SILVER = ITEMS.register("queen_coin_silver", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> QUEEN_COIN_GOLD = ITEMS.register("queen_coin_gold", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> QUEEN_COIN_PLATINUM = ITEMS.register("queen_coin_platinum", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TEA_COIN_COPPER = ITEMS.register("tea_coin_copper", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TEA_COIN_SILVER = ITEMS.register("tea_coin_silver", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TEA_COIN_GOLD = ITEMS.register("tea_coin_gold", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TEA_COIN_PLATINUM = ITEMS.register("tea_coin_platinum", () -> new Item(new Item.Properties()));


    // Creates a creative tab with the id "wondergone:example_tab" for the example item, that is placed after the combat tab
    public static final RegistryObject<CreativeModeTab> WONDERGONE_TAB = CREATIVE_MODE_TABS.register("wondergone_tab", () -> CreativeModeTab.builder().withTabsBefore(CreativeModeTabs.COMBAT).icon(() -> HAZELNUT_CAKE_WHITE.get().getDefaultInstance()).displayItems((parameters, output) -> {
        output.accept(WHITE_ROSE_BUSH_ITEM.get());
        output.accept(BLOODY_ROSE_BUSH_ITEM.get());

        output.accept(COIN_POUCH.get());
        output.accept(BAKING_STATION_ITEM.get());
        output.accept(ROSE_CANE.get());
        output.accept(WONDER_ESSENCE.get());


        output.accept(WARRENS_WATCH.get());
        output.accept(BASE_WATCH.get());
        output.accept(BRUSH_WATCH.get());
        output.accept(BADMANS_WATCH.get());
        output.accept(PLATE.get());
        output.accept(BUTTER.get());
        output.accept(SALT.get());
        output.accept(COCOA_POWDER.get());

        output.accept(CHESH_COIN.get());
        output.accept(PRISMATIC_COIN.get());

        output.accept(CLOCKWORK_COIN_COPPER.get());
        output.accept(CLOCKWORK_COIN_SILVER.get());
        output.accept(CLOCKWORK_COIN_GOLD.get());
        output.accept(CLOCKWORK_COIN_PLATINUM.get());
        output.accept(GARDEN_COIN_COPPER.get());
        output.accept(GARDEN_COIN_SILVER.get());
        output.accept(GARDEN_COIN_GOLD.get());
        output.accept(GARDEN_COIN_PLATINUM.get());
        output.accept(MUSHROOM_COIN_COPPER.get());
        output.accept(MUSHROOM_COIN_SILVER.get());
        output.accept(MUSHROOM_COIN_GOLD.get());
        output.accept(MUSHROOM_COIN_PLATINUM.get());
        output.accept(QUEEN_COIN_COPPER.get());
        output.accept(QUEEN_COIN_SILVER.get());
        output.accept(QUEEN_COIN_GOLD.get());
        output.accept(QUEEN_COIN_PLATINUM.get());
        output.accept(TEA_COIN_COPPER.get());
        output.accept(TEA_COIN_SILVER.get());
        output.accept(TEA_COIN_GOLD.get());
        output.accept(TEA_COIN_PLATINUM.get());



        output.accept(HAZELNUT_CAKE_WHITE.get());
        output.accept(HAZELNUT_CAKE_ORANGE.get());
        output.accept(HAZELNUT_CAKE_MAGENTA.get());
        output.accept(HAZELNUT_CAKE_LIGHT_BLUE.get());
        output.accept(HAZELNUT_CAKE_YELLOW.get());
        output.accept(HAZELNUT_CAKE_LIME.get());
        output.accept(HAZELNUT_CAKE_PINK.get());
        output.accept(HAZELNUT_CAKE_GRAY.get());
        output.accept(HAZELNUT_CAKE_LIGHT_GRAY.get());
        output.accept(HAZELNUT_CAKE_CYAN.get());
        output.accept(HAZELNUT_CAKE_PURPLE.get());
        output.accept(HAZELNUT_CAKE_BLUE.get());
        output.accept(HAZELNUT_CAKE_BROWN.get());
        output.accept(HAZELNUT_CAKE_GREEN.get());
        output.accept(HAZELNUT_CAKE_RED.get());
        output.accept(HAZELNUT_CAKE_BLACK.get());

        output.accept(STRAWBERRY_CAKE_WHITE.get());
        output.accept(STRAWBERRY_CAKE_ORANGE.get());
        output.accept(STRAWBERRY_CAKE_MAGENTA.get());
        output.accept(STRAWBERRY_CAKE_LIGHT_BLUE.get());
        output.accept(STRAWBERRY_CAKE_YELLOW.get());
        output.accept(STRAWBERRY_CAKE_LIME.get());
        output.accept(STRAWBERRY_CAKE_PINK.get());
        output.accept(STRAWBERRY_CAKE_GRAY.get());
        output.accept(STRAWBERRY_CAKE_LIGHT_GRAY.get());
        output.accept(STRAWBERRY_CAKE_CYAN.get());
        output.accept(STRAWBERRY_CAKE_PURPLE.get());
        output.accept(STRAWBERRY_CAKE_BLUE.get());
        output.accept(STRAWBERRY_CAKE_BROWN.get());
        output.accept(STRAWBERRY_CAKE_GREEN.get());
        output.accept(STRAWBERRY_CAKE_RED.get());
        output.accept(STRAWBERRY_CAKE_BLACK.get());

        output.accept(SWIRL_COOKIE_WHITE.get());
        output.accept(SWIRL_COOKIE_ORANGE.get());
        output.accept(SWIRL_COOKIE_MAGENTA.get());
        output.accept(SWIRL_COOKIE_LIGHT_BLUE.get());
        output.accept(SWIRL_COOKIE_YELLOW.get());
        output.accept(SWIRL_COOKIE_LIME.get());
        output.accept(SWIRL_COOKIE_PINK.get());
        output.accept(SWIRL_COOKIE_GRAY.get());
        output.accept(SWIRL_COOKIE_LIGHT_GRAY.get());
        output.accept(SWIRL_COOKIE_CYAN.get());
        output.accept(SWIRL_COOKIE_PURPLE.get());
        output.accept(SWIRL_COOKIE_BLUE.get());
        output.accept(SWIRL_COOKIE_BROWN.get());
        output.accept(SWIRL_COOKIE_GREEN.get());
        output.accept(SWIRL_COOKIE_RED.get());
        output.accept(SWIRL_COOKIE_BLACK.get());

        output.accept(LOAF_CAKE_WHITE.get()); // Add the example item to the tab. For your own tabs, this method is preferred over the event
        output.accept(LOAF_CAKE_ORANGE.get());
        output.accept(LOAF_CAKE_MAGENTA.get());
        output.accept(LOAF_CAKE_LIGHT_BLUE.get());
        output.accept(LOAF_CAKE_YELLOW.get());
        output.accept(LOAF_CAKE_LIME.get());
        output.accept(LOAF_CAKE_PINK.get());
        output.accept(LOAF_CAKE_GRAY.get());
        output.accept(LOAF_CAKE_LIGHT_GRAY.get());
        output.accept(LOAF_CAKE_CYAN.get());
        output.accept(LOAF_CAKE_PURPLE.get());
        output.accept(LOAF_CAKE_BLUE.get());
        output.accept(LOAF_CAKE_BROWN.get());
        output.accept(LOAF_CAKE_GREEN.get());
        output.accept(LOAF_CAKE_RED.get());
        output.accept(LOAF_CAKE_BLACK.get());

        output.accept(MACRONS_WHITE.get());
        output.accept(MACRONS_ORANGE.get());
        output.accept(MACRONS_MAGENTA.get());
        output.accept(MACRONS_LIGHT_BLUE.get());
        output.accept(MACRONS_YELLOW.get());
        output.accept(MACRONS_LIME.get());
        output.accept(MACRONS_PINK.get());
        output.accept(MACRONS_GRAY.get());
        output.accept(MACRONS_LIGHT_GRAY.get());
        output.accept(MACRONS_CYAN.get());
        output.accept(MACRONS_PURPLE.get());
        output.accept(MACRONS_BLUE.get());
        output.accept(MACRONS_BROWN.get());
        output.accept(MACRONS_GREEN.get());
        output.accept(MACRONS_RED.get());
        output.accept(MACRONS_BLACK.get());

        output.accept(MANGO_CAKE_WHITE.get());
        output.accept(MANGO_CAKE_ORANGE.get());
        output.accept(MANGO_CAKE_MAGENTA.get());
        output.accept(MANGO_CAKE_LIGHT_BLUE.get());
        output.accept(MANGO_CAKE_YELLOW.get());
        output.accept(MANGO_CAKE_LIME.get());
        output.accept(MANGO_CAKE_PINK.get());
        output.accept(MANGO_CAKE_GRAY.get());
        output.accept(MANGO_CAKE_LIGHT_GRAY.get());
        output.accept(MANGO_CAKE_CYAN.get());
        output.accept(MANGO_CAKE_PURPLE.get());
        output.accept(MANGO_CAKE_BLUE.get());
        output.accept(MANGO_CAKE_BROWN.get());
        output.accept(MANGO_CAKE_GREEN.get());
        output.accept(MANGO_CAKE_RED.get());
        output.accept(MANGO_CAKE_BLACK.get());

        output.accept(CAT_CAKE_WHITE.get());
        output.accept(CAT_CAKE_ORANGE.get());
        output.accept(CAT_CAKE_MAGENTA.get());
        output.accept(CAT_CAKE_LIGHT_BLUE.get());
        output.accept(CAT_CAKE_YELLOW.get());
        output.accept(CAT_CAKE_LIME.get());
        output.accept(CAT_CAKE_PINK.get());
        output.accept(CAT_CAKE_GRAY.get());
        output.accept(CAT_CAKE_LIGHT_GRAY.get());
        output.accept(CAT_CAKE_CYAN.get());
        output.accept(CAT_CAKE_PURPLE.get());
        output.accept(CAT_CAKE_BLUE.get());
        output.accept(CAT_CAKE_BROWN.get());
        output.accept(CAT_CAKE_GREEN.get());
        output.accept(CAT_CAKE_RED.get());
        output.accept(CAT_CAKE_BLACK.get());

        output.accept(CAKE_ROLL_WHITE.get());
        output.accept(CAKE_ROLL_ORANGE.get());
        output.accept(CAKE_ROLL_MAGENTA.get());
        output.accept(CAKE_ROLL_LIGHT_BLUE.get());
        output.accept(CAKE_ROLL_YELLOW.get());
        output.accept(CAKE_ROLL_LIME.get());
        output.accept(CAKE_ROLL_PINK.get());
        output.accept(CAKE_ROLL_GRAY.get());
        output.accept(CAKE_ROLL_LIGHT_GRAY.get());
        output.accept(CAKE_ROLL_CYAN.get());
        output.accept(CAKE_ROLL_PURPLE.get());
        output.accept(CAKE_ROLL_BLUE.get());
        output.accept(CAKE_ROLL_BROWN.get());
        output.accept(CAKE_ROLL_GREEN.get());
        output.accept(CAKE_ROLL_RED.get());
        output.accept(CAKE_ROLL_BLACK.get());

        output.accept(BERRY_CAKE_WHITE.get());
        output.accept(BERRY_CAKE_ORANGE.get());
        output.accept(BERRY_CAKE_MAGENTA.get());
        output.accept(BERRY_CAKE_LIGHT_BLUE.get());
        output.accept(BERRY_CAKE_YELLOW.get());
        output.accept(BERRY_CAKE_LIME.get());
        output.accept(BERRY_CAKE_PINK.get());
        output.accept(BERRY_CAKE_GRAY.get());
        output.accept(BERRY_CAKE_LIGHT_GRAY.get());
        output.accept(BERRY_CAKE_CYAN.get());
        output.accept(BERRY_CAKE_PURPLE.get());
        output.accept(BERRY_CAKE_BLUE.get());
        output.accept(BERRY_CAKE_BROWN.get());
        output.accept(BERRY_CAKE_GREEN.get());
        output.accept(BERRY_CAKE_RED.get());
        output.accept(BERRY_CAKE_BLACK.get());

        output.accept(ORANGE_CAKE_WHITE.get());
        output.accept(ORANGE_CAKE_ORANGE.get());
        output.accept(ORANGE_CAKE_MAGENTA.get());
        output.accept(ORANGE_CAKE_LIGHT_BLUE.get());
        output.accept(ORANGE_CAKE_YELLOW.get());
        output.accept(ORANGE_CAKE_LIME.get());
        output.accept(ORANGE_CAKE_PINK.get());
        output.accept(ORANGE_CAKE_GRAY.get());
        output.accept(ORANGE_CAKE_LIGHT_GRAY.get());
        output.accept(ORANGE_CAKE_CYAN.get());
        output.accept(ORANGE_CAKE_PURPLE.get());
        output.accept(ORANGE_CAKE_BLUE.get());
        output.accept(ORANGE_CAKE_BROWN.get());
        output.accept(ORANGE_CAKE_GREEN.get());
        output.accept(ORANGE_CAKE_RED.get());
        output.accept(ORANGE_CAKE_BLACK.get());

        output.accept(CHOCOLATE_COVERED_STRAWBERRY_WHITE.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_ORANGE.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_MAGENTA.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_LIGHT_BLUE.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_YELLOW.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_LIME.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_PINK.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_GRAY.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_LIGHT_GRAY.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_CYAN.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_PURPLE.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_BLUE.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_BROWN.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_GREEN.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_RED.get());
        output.accept(CHOCOLATE_COVERED_STRAWBERRY_BLACK.get());

        output.accept(CUPCAKE_CHOCOLATE.get());
        output.accept(CUPCAKE_COOKIES_AND_CREME.get());
        output.accept(CUPCAKE_COSMIC.get());
        output.accept(CUPCAKE_LAVENDER.get());
        output.accept(CUPCAKE_LEMON.get());
        output.accept(CUPCAKE_MATCHA.get());
        output.accept(CUPCAKE_PEACH.get());
        output.accept(CUPCAKE_RED_VELVET.get());
        output.accept(CUPCAKE_STRAWBERRY.get());
        output.accept(CUPCAKE_TRIPLE_CHOCOLATE.get());
        output.accept(CUPCAKE_UNICORN.get());
        output.accept(CUPCAKE_VANILLA.get());
        output.accept(CUPCAKE_WATERMELON.get());

        output.accept(PANCAKES.get());
        output.accept(PANCAKES_BERRIES_AND_CREAM.get());
        output.accept(PANCAKES_BLUEBERRY.get());
        output.accept(PANCAKES_BREAKFAST.get());
        output.accept(PANCAKES_CHOCOLATE.get());
        output.accept(PANCAKES_MATCHA.get());
        output.accept(PANCAKES_STRAWBERRY.get());
    }).build());

    public Wondergone() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so blocks get registered
        BLOCKS.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModRecipes.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ITEMS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        CREATIVE_MODE_TABS.register(modEventBus);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }


    private void commonSetup(final FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");
        LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

        if (Config.logDirtBlock) LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) event.accept(STRAWBERRY_CAKE_BLUE);
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }


    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());



            MenuScreens.register(ModMenuTypes.BAKING_STATION_MENU.get(), BakingStationScreen::new);
        }
    }

}
