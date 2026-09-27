package net.goldfeesh.potentialmod.food;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.level.Level;


public class ModFoods {


    public static final FoodProperties MEGUMI = new FoodProperties.Builder().nutrition(0).saturationModifier(0f).alwaysEdible().build();



    public static final ConsumeEffect MEGUMI_EFFECT = new ConsumeEffect() {

        @Override
        public boolean apply(Level level, ItemStack stack, LivingEntity entity) {

            if (level.getRandom().nextFloat() < 0.01) {
                // 50% chance: Effect 1
                entity.addEffect(
                        new MobEffectInstance(
                                MobEffects.RESISTANCE,
                                1200,
                                4
                        )
                );
            } else {
                // 50% chance: Effect 2
                entity.addEffect(
                        new MobEffectInstance(
                                MobEffects.INSTANT_DAMAGE,
                                99999,
                                28
                        )
                );
            }

            return true;
        }

        @Override
        public ConsumeEffect.Type<?> getType() {
            return MEGUMI_EFFECT_TYPE;
        }
    };

    public static final ConsumeEffect.Type<ConsumeEffect> MEGUMI_EFFECT_TYPE =
            new ConsumeEffect.Type<>(
                    MapCodec.unit(MEGUMI_EFFECT),
                    StreamCodec.unit(MEGUMI_EFFECT)
            );

    public static final Consumable MEGUMI_CONSUMABLE =
            Consumables.defaultFood()
                    .consumeSeconds(1.6f)
                    .hasConsumeParticles(false)
                    .onConsume(MEGUMI_EFFECT)
                    .build();
}
