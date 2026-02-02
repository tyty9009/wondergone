package net.tyty9009.wondergone.events;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.tyty9009.wondergone.Wondergone;


public class ModEvents {
    @Mod.EventBusSubscriber(modid = Wondergone.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ForgeServerEvents {
        private static final int DETECTION_RADIUS = 4;
        @SubscribeEvent
        public static void onLivingDeath(LivingDeathEvent event){
            Level level = event.getEntity().level();
            if (level.isClientSide) {
                return;
            }
            BlockPos deathPos = event.getEntity().blockPosition();

            BlockPos min = deathPos.offset(-DETECTION_RADIUS, -DETECTION_RADIUS, -DETECTION_RADIUS);
            BlockPos max = deathPos.offset(DETECTION_RADIUS, DETECTION_RADIUS, DETECTION_RADIUS);
            for (int x = -DETECTION_RADIUS; x <= DETECTION_RADIUS; x++) {
                for (int y = -DETECTION_RADIUS; y <= DETECTION_RADIUS; y++) {
                    for (int z = -DETECTION_RADIUS; z <= DETECTION_RADIUS; z++) {
                        BlockPos pos = deathPos.offset(x, y, z);
                        BlockState state = level.getBlockState(pos);
                        if (state.is(Wondergone.WHITE_ROSE_BUSH.get())){

                            DoubleBlockHalf half = state.getValue(DoublePlantBlock.HALF);
                            BlockPos otherHalfPos = (half == DoubleBlockHalf.LOWER)
                                    ? pos.above()
                                    : pos.below();

                            BlockState bloodyRoseBushTop = Wondergone.BLOODY_ROSE_BUSH.get().defaultBlockState()
                                    .setValue(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER);
                            BlockState bloodyRoseBushBottom = Wondergone.BLOODY_ROSE_BUSH.get().defaultBlockState()
                                    .setValue(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER);

                            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                            if (level.getBlockState(otherHalfPos).is(Blocks.AIR)){
                                level.setBlock(pos, bloodyRoseBushBottom, 3);
                                level.setBlock(otherHalfPos, bloodyRoseBushTop, 3);
                            }



                        }


                    }
                }
            }
        }
    }


    @Mod.EventBusSubscriber(modid = Wondergone.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientEvents {
        @SubscribeEvent
        public static void colorItems(RegisterColorHandlersEvent.Item event) {
            event.register((stack, value) -> value > 0 ? -1 : ((DyeableLeatherItem)stack.getItem()).getColor(stack), Wondergone.COIN_POUCH.get());
        }

    }

}
