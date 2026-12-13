package net.fel.who_am_i_forked.mixinapi;

import net.zhaiji.chestcavitybeyond.mixinapi.IMobEffectInstance;

public interface IHeresyMobEffectInstance extends IMobEffectInstance {
    boolean isHeresyEnhanced();

    void setHeresyEnhanced(boolean heresyEnhanced);
}
