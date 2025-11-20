package net.tyty9009.wondergone.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.tyty9009.wondergone.Wondergone;

public class ModTags {
    public static  class Items{
        public static final TagKey<Item> COIN_POUCH_WHITELIST = tag("coin_pouch_whitelist");


        private static TagKey<Item> tag(String name){

            return ItemTags.create(new ResourceLocation(Wondergone.MODID, name));
        }

    }
}
