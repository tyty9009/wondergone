package net.tyty9009.wondergone.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.tyty9009.wondergone.Wondergone;
import org.jetbrains.annotations.Nullable;

public class BakingStationRecipe implements Recipe<SimpleContainer> {

    protected final ResourceLocation id;
    protected final ItemStack output;
    protected final NonNullList<Ingredient> recipeItems;

    public BakingStationRecipe(NonNullList<Ingredient> recipeItems,ItemStack output,ResourceLocation id) {

        this.output = output;
        this.id = id;
        this.recipeItems = recipeItems;
//        for (int i = 0; i < Math.min(8, inputItems.size()); i++) {
//            this.inputItems.set(i, inputItems.get(i));
//        }
    }

    @Override
    public boolean matches(SimpleContainer pContainer, Level pLevel) {
        if(pLevel.isClientSide){
            return false;
        }

        for (int i = 0; i < 8; i++) {
            if (!recipeItems.get(i).test(pContainer.getItem(i))) return false;
        }
        if(!pLevel.isClientSide){
            return true;
        }
        return false;
    }

    @Override
    public ItemStack assemble(SimpleContainer pContainer, RegistryAccess pRegistryAccess) {
        return output;
    }

    @Override
    public boolean canCraftInDimensions(int pWidth, int pHeight) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess pRegistryAccess) {
        return output.copy();
    }


    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return this.recipeItems;
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeType<?> getType() {
        return Type.INSTANCE;
    }

    public static class Type implements RecipeType<BakingStationRecipe>{
        public static final Type INSTANCE = new Type();
        public static final String ID = "baking_station";
    }

    public static class Serializer implements RecipeSerializer<BakingStationRecipe>{
        public static final  Serializer INSTANCE = new Serializer();
        public static final ResourceLocation ID = new ResourceLocation(Wondergone.MODID, "baking_station");


        @Override // from Json
        public BakingStationRecipe fromJson(ResourceLocation pRecipeId, JsonObject pSerializedRecipe) {
            ItemStack output = ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(pSerializedRecipe, "output"));

            JsonArray ingredients = GsonHelper.getAsJsonArray(pSerializedRecipe,"ingredients");
            NonNullList<Ingredient> inputs = NonNullList.withSize(8, Ingredient.EMPTY);

            for (int i = 0; i < ingredients.size(); i++){
                inputs.set(i, Ingredient.fromJson(ingredients.get(i)));
            }
            return  new BakingStationRecipe(inputs,output,pRecipeId);

        }

        @Override
        public @Nullable BakingStationRecipe fromNetwork(ResourceLocation pRecipeId, FriendlyByteBuf pBuffer) {
            NonNullList<Ingredient> inputs = NonNullList.withSize(pBuffer.readInt(), Ingredient.EMPTY);
            for (int i = 0; i < inputs.size(); i++) {
                inputs.set(i, Ingredient.fromNetwork(pBuffer));
            }

            ItemStack output = pBuffer.readItem();
            return new BakingStationRecipe(inputs,output,pRecipeId);
        }

        @Override
        public void toNetwork(FriendlyByteBuf pBuffer, BakingStationRecipe pRecipe) {
            pBuffer.writeInt(pRecipe.getIngredients().size());

            for (Ingredient ingredient : pRecipe.getIngredients()){
                ingredient.toNetwork(pBuffer);
            }

            pBuffer.writeItemStack(pRecipe.getResultItem(null),false);
        }
    }
}
