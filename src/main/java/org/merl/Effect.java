package org.merl;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class Effect extends MobEffect {
    protected Effect() {
        super(MobEffectCategory.BENEFICIAL, 0xffaaff);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 20 == 0;
    }

    @Override
    public boolean applyEffectTick(@NotNull ServerLevel world, @NotNull LivingEntity entity, int amplifier) {
        return true;
    }

}

