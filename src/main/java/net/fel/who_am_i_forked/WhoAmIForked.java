package net.fel.who_am_i_forked;

import net.fel.who_am_i_forked.config.WhoAmIClientConfig;
import net.fel.who_am_i_forked.event.CommonEventManager;
import net.fel.who_am_i_forked.register.WAICAttachment;
import net.fel.who_am_i_forked.register.WAICAttribute;
import net.fel.who_am_i_forked.register.WAICCreativeModeTab;
import net.fel.who_am_i_forked.register.WAICEffect;
import net.fel.who_am_i_forked.register.WAICEntity;
import net.fel.who_am_i_forked.register.WAICFluid;
import net.fel.who_am_i_forked.register.WAICItem;
import net.fel.who_am_i_forked.register.WAICRecipe;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;

@Mod(WhoAmIForked.MOD_ID)
public class WhoAmIForked {
    public static final String MOD_ID = "who_am_i_forked";

    public WhoAmIForked(IEventBus modEventBus, ModContainer modContainer) {
        // 注册客户端配置
        modContainer.registerConfig(ModConfig.Type.CLIENT, WhoAmIClientConfig.SPEC);

        // 注册
        WAICItem.ITEM.register(modEventBus);
        WAICFluid.FLUIDS.register(modEventBus);
        WAICFluid.FLUID_TYPES.register(modEventBus);
        WAICCreativeModeTab.CREATIVE_MODE_TAB.register(modEventBus);
        WAICAttribute.ATTRIBUTE.register(modEventBus);
        WAICEntity.ENTITY.register(modEventBus);
        WAICEffect.EFFECT.register(modEventBus);
        WAICAttachment.ATTACHMENT_TYPE.register(modEventBus);
        WAICRecipe.RECIPE_SERIALIZER.register(modEventBus);

        // 注册游戏事件处理器到 NeoForge 事件总线
        CommonEventManager.init(modEventBus, NeoForge.EVENT_BUS);
    }

    /**
     * 创建资源位置的工具方法
     *
     * @param path 路径
     * @return 资源位置
     */
    public static ResourceLocation of(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
