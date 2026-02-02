package net.tyty9009.wondergone.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.tyty9009.wondergone.Wondergone;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Wondergone.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(Wondergone.CHESH_COIN,"coins");
        simpleItem(Wondergone.PRISMATIC_COIN,"coins");
        simpleItem(Wondergone.CLOCKWORK_COIN_COPPER,"coins");
        simpleItem(Wondergone.CLOCKWORK_COIN_SILVER,"coins");
        simpleItem(Wondergone.CLOCKWORK_COIN_GOLD,"coins");
        simpleItem(Wondergone.CLOCKWORK_COIN_PLATINUM,"coins");
        simpleItem(Wondergone.GARDEN_COIN_COPPER,"coins");
        simpleItem(Wondergone.GARDEN_COIN_SILVER,"coins");
        simpleItem(Wondergone.GARDEN_COIN_GOLD,"coins");
        simpleItem(Wondergone.GARDEN_COIN_PLATINUM,"coins");
        simpleItem(Wondergone.MUSHROOM_COIN_COPPER,"coins");
        simpleItem(Wondergone.MUSHROOM_COIN_SILVER,"coins");
        simpleItem(Wondergone.MUSHROOM_COIN_GOLD,"coins");
        simpleItem(Wondergone.MUSHROOM_COIN_PLATINUM,"coins");
        simpleItem(Wondergone.QUEEN_COIN_COPPER,"coins");
        simpleItem(Wondergone.QUEEN_COIN_SILVER,"coins");
        simpleItem(Wondergone.QUEEN_COIN_GOLD,"coins");
        simpleItem(Wondergone.QUEEN_COIN_PLATINUM,"coins");
        simpleItem(Wondergone.TEA_COIN_COPPER,"coins");
        simpleItem(Wondergone.TEA_COIN_SILVER,"coins");
        simpleItem(Wondergone.TEA_COIN_GOLD,"coins");
        simpleItem(Wondergone.TEA_COIN_PLATINUM,"coins");

        simpleItem(Wondergone.HAZELNUT_CAKE_WHITE,"hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_ORANGE,"hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_MAGENTA, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_LIGHT_BLUE, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_YELLOW, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_LIME, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_PINK, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_GRAY, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_LIGHT_GRAY, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_CYAN, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_PURPLE, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_BLUE, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_BROWN, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_GREEN, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_RED, "hazelnutcake");
        simpleItem(Wondergone.HAZELNUT_CAKE_BLACK, "hazelnutcake");

        simpleItem(Wondergone.STRAWBERRY_CAKE_WHITE,"strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_ORANGE,"strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_MAGENTA, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_LIGHT_BLUE, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_YELLOW, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_LIME, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_PINK, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_GRAY, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_LIGHT_GRAY, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_CYAN, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_PURPLE, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_BLUE, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_BROWN, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_GREEN, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_RED, "strawberrycake");
        simpleItem(Wondergone.STRAWBERRY_CAKE_BLACK, "strawberrycake");

        simpleItem(Wondergone.SWIRL_COOKIE_WHITE,"swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_ORANGE,"swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_MAGENTA, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_LIGHT_BLUE, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_YELLOW, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_LIME, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_PINK, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_GRAY, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_LIGHT_GRAY, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_CYAN, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_PURPLE, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_BLUE, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_BROWN, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_GREEN, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_RED, "swirlcookie");
        simpleItem(Wondergone.SWIRL_COOKIE_BLACK, "swirlcookie");

        simpleItem(Wondergone.LOAF_CAKE_WHITE,"loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_ORANGE,"loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_MAGENTA, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_LIGHT_BLUE, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_YELLOW, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_LIME, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_PINK, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_GRAY, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_LIGHT_GRAY, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_CYAN, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_PURPLE, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_BLUE, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_BROWN, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_GREEN, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_RED, "loafcakeslice");
        simpleItem(Wondergone.LOAF_CAKE_BLACK, "loafcakeslice");

        simpleItem(Wondergone.MACRONS_WHITE,"macrons");
        simpleItem(Wondergone.MACRONS_ORANGE,"macrons");
        simpleItem(Wondergone.MACRONS_MAGENTA, "macrons");
        simpleItem(Wondergone.MACRONS_LIGHT_BLUE, "macrons");
        simpleItem(Wondergone.MACRONS_YELLOW, "macrons");
        simpleItem(Wondergone.MACRONS_LIME, "macrons");
        simpleItem(Wondergone.MACRONS_PINK, "macrons");
        simpleItem(Wondergone.MACRONS_GRAY, "macrons");
        simpleItem(Wondergone.MACRONS_LIGHT_GRAY, "macrons");
        simpleItem(Wondergone.MACRONS_CYAN, "macrons");
        simpleItem(Wondergone.MACRONS_PURPLE, "macrons");
        simpleItem(Wondergone.MACRONS_BLUE, "macrons");
        simpleItem(Wondergone.MACRONS_BROWN, "macrons");
        simpleItem(Wondergone.MACRONS_GREEN, "macrons");
        simpleItem(Wondergone.MACRONS_RED, "macrons");
        simpleItem(Wondergone.MACRONS_BLACK, "macrons");

        simpleItem(Wondergone.MANGO_CAKE_WHITE,"mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_ORANGE,"mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_MAGENTA, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_LIGHT_BLUE, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_YELLOW, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_LIME, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_PINK, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_GRAY, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_LIGHT_GRAY, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_CYAN, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_PURPLE, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_BLUE, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_BROWN, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_GREEN, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_RED, "mangocakeslice");
        simpleItem(Wondergone.MANGO_CAKE_BLACK, "mangocakeslice");

        simpleItem(Wondergone.CAT_CAKE_WHITE,"catcake");
        simpleItem(Wondergone.CAT_CAKE_ORANGE,"catcake");
        simpleItem(Wondergone.CAT_CAKE_MAGENTA, "catcake");
        simpleItem(Wondergone.CAT_CAKE_LIGHT_BLUE, "catcake");
        simpleItem(Wondergone.CAT_CAKE_YELLOW, "catcake");
        simpleItem(Wondergone.CAT_CAKE_LIME, "catcake");
        simpleItem(Wondergone.CAT_CAKE_PINK, "catcake");
        simpleItem(Wondergone.CAT_CAKE_GRAY, "catcake");
        simpleItem(Wondergone.CAT_CAKE_LIGHT_GRAY, "catcake");
        simpleItem(Wondergone.CAT_CAKE_CYAN, "catcake");
        simpleItem(Wondergone.CAT_CAKE_PURPLE, "catcake");
        simpleItem(Wondergone.CAT_CAKE_BLUE, "catcake");
        simpleItem(Wondergone.CAT_CAKE_BROWN, "catcake");
        simpleItem(Wondergone.CAT_CAKE_GREEN, "catcake");
        simpleItem(Wondergone.CAT_CAKE_RED, "catcake");
        simpleItem(Wondergone.CAT_CAKE_BLACK, "catcake");

        simpleItem(Wondergone.CAKE_ROLL_WHITE,"cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_ORANGE,"cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_MAGENTA, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_LIGHT_BLUE, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_YELLOW, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_LIME, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_PINK, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_GRAY, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_LIGHT_GRAY, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_CYAN, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_PURPLE, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_BLUE, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_BROWN, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_GREEN, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_RED, "cakeroll");
        simpleItem(Wondergone.CAKE_ROLL_BLACK, "cakeroll");

        simpleItem(Wondergone.BERRY_CAKE_WHITE,"berrycake");
        simpleItem(Wondergone.BERRY_CAKE_ORANGE,"berrycake");
        simpleItem(Wondergone.BERRY_CAKE_MAGENTA, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_LIGHT_BLUE, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_YELLOW, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_LIME, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_PINK, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_GRAY, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_LIGHT_GRAY, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_CYAN, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_PURPLE, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_BLUE, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_BROWN, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_GREEN, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_RED, "berrycake");
        simpleItem(Wondergone.BERRY_CAKE_BLACK, "berrycake");

        simpleItem(Wondergone.ORANGE_CAKE_WHITE,"orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_ORANGE,"orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_MAGENTA, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_LIGHT_BLUE, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_YELLOW, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_LIME, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_PINK, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_GRAY, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_LIGHT_GRAY, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_CYAN, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_PURPLE, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_BLUE, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_BROWN, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_GREEN, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_RED, "orangecake");
        simpleItem(Wondergone.ORANGE_CAKE_BLACK, "orangecake");

        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_WHITE,"chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_ORANGE,"chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_MAGENTA, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_LIGHT_BLUE, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_YELLOW, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_LIME, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_PINK, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_GRAY, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_LIGHT_GRAY, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_CYAN, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_PURPLE, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_BLUE, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_BROWN, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_GREEN, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_RED, "chocolatecoveredstrawberry");
        simpleItem(Wondergone.CHOCOLATE_COVERED_STRAWBERRY_BLACK, "chocolatecoveredstrawberry");

        simpleItem(Wondergone.CUPCAKE_CHOCOLATE, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_COOKIES_AND_CREME, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_COSMIC, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_LAVENDER, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_LEMON, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_MATCHA, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_PEACH, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_RED_VELVET, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_STRAWBERRY, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_TRIPLE_CHOCOLATE, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_UNICORN, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_VANILLA, "cupcakes");
        simpleItem(Wondergone.CUPCAKE_WATERMELON, "cupcakes");

        simpleItem(Wondergone.PANCAKES,"pancakes");
        simpleItem(Wondergone.PANCAKES_BERRIES_AND_CREAM,"pancakes");
        simpleItem(Wondergone.PANCAKES_BLUEBERRY, "pancakes");
        simpleItem(Wondergone.PANCAKES_BREAKFAST, "pancakes");
        simpleItem(Wondergone.PANCAKES_CHOCOLATE, "pancakes");
        simpleItem(Wondergone.PANCAKES_MATCHA, "pancakes");
        simpleItem(Wondergone.PANCAKES_STRAWBERRY, "pancakes");


        simpleItem(Wondergone.WONDER_ESSENCE, "items");
        simpleItem(Wondergone.WARRENS_WATCH, "items");
        simpleItem(Wondergone.BASE_WATCH, "items");
        simpleItem(Wondergone.BRUSH_WATCH, "items");
        simpleItem(Wondergone.BADMANS_WATCH, "items");
        simpleItem(Wondergone.PLATE, "items");
        simpleItem(Wondergone.BUTTER, "items");
        simpleItem(Wondergone.SALT, "items");
        simpleItem(Wondergone.COCOA_POWDER, "items");
        simpleItem(Wondergone.INVISIBLE_FEATHER, "items");


    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item, String folder) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(Wondergone.MODID,"item/"+ folder + "/" + item.getId().getPath()));
    }
}
