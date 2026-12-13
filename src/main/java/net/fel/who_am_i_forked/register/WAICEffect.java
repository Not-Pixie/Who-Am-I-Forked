package net.fel.who_am_i_forked.register;

import net.fel.who_am_i_forked.WhoAmIForked;
import net.fel.who_am_i_forked.effect.DragonPowerEffect;
import net.fel.who_am_i_forked.effect.OverloadEffect;
import net.fel.who_am_i_forked.effect.SweetnessEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

public class WAICEffect {
    public static final DeferredRegister<MobEffect> EFFECT = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, WhoAmIForked.MOD_ID);

    public static final Holder<MobEffect> FIRE_DRAGON_POWER = EFFECT.register(
        "fire_dragon_power",
        () -> new DragonPowerEffect(MobEffectCategory.BENEFICIAL, 0xFF4500)
    );

    public static final Holder<MobEffect> ICE_DRAGON_POWER = EFFECT.register(
        "ice_dragon_power",
        () -> new DragonPowerEffect(MobEffectCategory.BENEFICIAL, 0x00BFFF)
    );

    public static final Holder<MobEffect> LIGHTNING_DRAGON_POWER = EFFECT.register(
        "lightning_dragon_power",
        () -> new DragonPowerEffect(MobEffectCategory.BENEFICIAL, 0xE27CCC)
    );

    public static final Holder<MobEffect> DRAGON_POWER = EFFECT.register(
        "dragon_power",
        () -> new DragonPowerEffect(MobEffectCategory.BENEFICIAL, 0x800080)
    );

    public static final Holder<MobEffect> SWEETNESS = EFFECT.register(
        "sweetness",
        () -> new SweetnessEffect(MobEffectCategory.BENEFICIAL, 0xFFB6C1)
    );

    public static final Holder<MobEffect> OVERLOAD = EFFECT.register(
        "overload",
        () -> new OverloadEffect(MobEffectCategory.BENEFICIAL, 0x00CED1)
    );
}
