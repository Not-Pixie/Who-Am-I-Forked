package net.fel.who_am_i_forked.datagen;

import net.fel.who_am_i_forked.WhoAmIForked;
import net.fel.who_am_i_forked.organ.WAICOrgans;
import net.fel.who_am_i_forked.register.WAICItem;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ItemModelProvider extends net.neoforged.neoforge.client.model.generators.ItemModelProvider {
    public ItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, WhoAmIForked.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (DeferredHolder<Item, ? extends Item> entry : WAICItem.ITEM.getEntries()) {
            Item item = entry.get();
            if (item == WAICOrgans.FRANKENSTEIN_HEART.get()) {
                // 先生成 active 和 super_active 的基础模型（这样 getExistingFile 不会报错）
                basicItem(ResourceLocation.fromNamespaceAndPath(WhoAmIForked.MOD_ID, "frankenstein_heart_active"));
                basicItem(ResourceLocation.fromNamespaceAndPath(WhoAmIForked.MOD_ID, "frankenstein_heart_super_active"));

                // 弗兰肯斯坦心脏：带 overrides 的模型
                getBuilder("frankenstein_heart").parent(new ModelFile.UncheckedModelFile("item/generated"))
                    .texture("layer0", modLoc("item/frankenstein_heart"))
                    // 激活
                    .override()
                    .predicate(WhoAmIForked.of("frankenstein_heart_active"), 1.0F)
                    .model(getExistingFile(modLoc("item/frankenstein_heart_active")))
                    .end()
                    // 超级激活
                    .override()
                    .predicate(WhoAmIForked.of("frankenstein_heart_super_active"), 1.0F)
                    .model(getExistingFile(modLoc("item/frankenstein_heart_super_active")))
                    .end();
            } else if (item == WAICOrgans.SWORD_BONE.get()) {
                handheldItem(item);
            } else {
                basicItem(item);
            }
        }
    }
}
