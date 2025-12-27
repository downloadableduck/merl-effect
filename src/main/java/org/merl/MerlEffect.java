package org.merl;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MerlEffect implements ModInitializer {
    public static final String MOD_ID = "merleffect";
    public static final Holder<@NotNull MobEffect> MERL = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Identifier.fromNamespaceAndPath(MerlEffect.MOD_ID, "merl"), new Effect());

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Potion MERL_POTION =
            Registry.register(BuiltInRegistries.POTION,
                    Identifier.fromNamespaceAndPath(MOD_ID, "merl"),
                    new Potion("merl",
                            new MobEffectInstance(MerlEffect.MERL, 2400, 0)));


    @Override
    public void onInitialize() {
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> builder.addMix(
                Potions.WATER,
                Items.NETHER_STAR,
                BuiltInRegistries.POTION.wrapAsHolder(MERL_POTION)
        ));

        LOGGER.info("I don't know.");
    }
}