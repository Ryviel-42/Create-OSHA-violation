package com.livia.oshaviolations.infrastructure.data;

import com.livia.oshaviolations.AllBlocks;
import com.simibubi.create.AllItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.nbt.Tag;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.concurrent.CompletableFuture;

public class OSHARecipeProvider extends RecipeProvider {
    public OSHARecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries){
        super(output,registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output){
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AllBlocks.EXIT_SIGN.get())
                .pattern("NGN")
                .pattern("NDN")
                .pattern("SLS")
                .define('N', Items.IRON_NUGGET)
                .define('G', Tags.Items.GLASS_PANES)
                .define('S', AllItems.IRON_SHEET)
                .define('D', Items.GREEN_DYE)
                .define('L', Items.GLOWSTONE_DUST)
                .unlockedBy("has_sheet",has(AllItems.IRON_SHEET))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, com.livia.oshaviolations.AllItems.BRASS_TIPPED_BOOTS.get())
                .pattern("L L")
                .pattern("BIB")
                .define('L',Items.LEATHER)
                .define('B',AllItems.BRASS_SHEET)
                .define('I',Items.IRON_NUGGET)
                .unlockedBy("has_brass",has(AllItems.BRASS_INGOT))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, com.livia.oshaviolations.AllItems.HARD_HAT.get())
                .pattern("III")
                .pattern("IYI")
                .pattern("S S")
                .define('I',Items.IRON_INGOT)
                .define('Y',Items.YELLOW_DYE)
                .define('S',Items.STRING)
                .unlockedBy("has_iron",has(Items.IRON_INGOT))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, com.livia.oshaviolations.AllItems.HI_VIS.get())
                .pattern("S S")
                .pattern("WGW")
                .pattern("WWW")
                .define('S',Items.STRING)
                .define('W',Items.YELLOW_WOOL)
                .define('G',Items.GLOW_INK_SAC)
                .unlockedBy("has_glow_ink_sac",has(Items.GLOW_INK_SAC))
                .save(output);
    }
}
