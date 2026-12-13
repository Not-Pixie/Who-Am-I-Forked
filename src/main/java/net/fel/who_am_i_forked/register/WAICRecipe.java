package net.fel.who_am_i_forked.register;

import net.fel.who_am_i_forked.WhoAmIForked;
import net.fel.who_am_i_forked.recipe.ClothTeddyBearCopyRecipe;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class WAICRecipe {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZER = DeferredRegister.create(
        BuiltInRegistries.RECIPE_SERIALIZER,
        WhoAmIForked.MOD_ID
    );

    public static final Supplier<RecipeSerializer<ClothTeddyBearCopyRecipe>> CLOTH_TEDDY_BEAR_COPY = RECIPE_SERIALIZER.register(
        "cloth_teddy_bear_copy",
        ClothTeddyBearCopyRecipe.Serializer::new
    );
}
