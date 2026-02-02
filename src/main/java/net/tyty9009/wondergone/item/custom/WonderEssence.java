package net.tyty9009.wondergone.item.custom;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

public class WonderEssence extends Item {


    public WonderEssence(Properties pProperties) {
        super(pProperties);
    }



    public enum RainbowType {
        RAINBOW, TRANS, NONBI, BI, ACE, WEEZER, BRAZIL;


        public static RainbowType getFromString(String name) {
            if (name.contains("nonbi") || name.contains("non-bi")) {
                return NONBI;
            }else if (name.contains("trans")) {
                return TRANS;
            }else if (name.contains("bi")) {
                return BI;
            }else if (name.contains("asexual") || name.contains("ace")) {
                return ACE;
            }else if (name.contains("weezer")) {
                return WEEZER;
            }else if (name.contains("brazil")) {
                return BRAZIL;
            }
            return RAINBOW;
        }
    }
}

