package net.fel.who_am_i_forked.organ;

import net.fel.who_am_i_forked.register.WAICItem;
import net.fel.who_am_i_forked.util.FDBossesOrganUtil;
import net.minecraft.world.item.Item;
import net.zhaiji.chestcavitybeyond.api.capability.Organ;
import net.zhaiji.chestcavitybeyond.register.InitAttribute;

import java.util.function.Supplier;

public class FDBossesOrgans {
    // 火焰王国战士之心
    public static final Supplier<Item> FIRE_MALKUTH_WARRIOR_HEART = WAICItem.ITEM.register(
        "fire_malkuth_warrior_heart",
        () -> Organ.builder()
            .addValueAttribute(InitAttribute.HEALTH, 2)
            .addValueAttribute(InitAttribute.FIRE_RESISTANCE, 4)
            .build()
    );

    // 冰霜王国战士之心
    public static final Supplier<Item> ICE_MALKUTH_WARRIOR_HEART = WAICItem.ITEM.register(
        "ice_malkuth_warrior_heart",
        () -> Organ.builder()
            .addValueAttribute(InitAttribute.HEALTH, 2)
            .addValueAttribute(InitAttribute.FROST_RESISTANCE, 4)
            .build()
    );

    // 王国
    public static final Supplier<Item> MALKUTH = WAICItem.ITEM.register(
        "malkuth",
        () -> Organ.builder()
            .addValueAttribute(InitAttribute.HEALTH, 5)
            .addValueAttribute(InitAttribute.FIRE_RESISTANCE, 10)
            .addValueAttribute(InitAttribute.FROST_RESISTANCE, 10)
            .build()
    );

    // 慈悲
    public static final Supplier<Item> CHESED = WAICItem.ITEM.register(
        "chesed",
        () -> Organ.builder()
            .addValueAttribute(InitAttribute.HEALTH, 5)
            .addValueAttribute(InitAttribute.NERVES, 4)
            .addValueAttribute(InitAttribute.DEFENSE, 2)
            .attack(FDBossesOrganUtil::chesedAttack)
            .build()
    );

    // 严厉
    public static final Supplier<Item> GEBURAH = WAICItem.ITEM.register(
        "geburah",
        () -> Organ.builder()
            .addValueAttribute(InitAttribute.HEALTH, 5)
            .addValueAttribute(InitAttribute.STRENGTH, 4)
            .addValueAttribute(InitAttribute.DEFENSE, 2)
            .attack(FDBossesOrganUtil::geburahAttack)
            .build()
    );

    public static void register() {
    }
}
