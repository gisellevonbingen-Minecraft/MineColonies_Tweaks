package steve_gall.minecolonies_tweaks.mixin.common.minecolonies;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.minecolonies.api.crafting.ItemStorage;
import com.minecolonies.api.util.FoodUtils;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import steve_gall.minecolonies_tweaks.core.common.item.FoodUtils2;

@Mixin(value = FoodUtils.class, remap = false)
public abstract class FoodUtilsMixin
{
	@Inject(method = "getFoodTier", remap = false, at = @At("HEAD"), cancellable = true)
	private static void getFoodTier(ItemStack foodStack, CallbackInfoReturnable<Integer> cir)
	{
		var tier = FoodUtils2.getTaggedFoodTier(foodStack);
		if (tier > 0)
		{
			cir.setReturnValue(tier);
		}
	}

	@Redirect(method = "getFoodValue(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/food/FoodProperties;D)D", remap = false, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;", remap = true))
	private static Item getFoodValue(ItemStack foodStack)
	{
		return FoodUtils2.getTierRepresentedFood(foodStack);
	}

	@Redirect(method = "hasBestOptionInInv", remap = false, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;", remap = true, ordinal = 0))
	private static Item hasBestOptionInInv0(ItemStack foodStack)
	{
		return FoodUtils2.getTierRepresentedFood(foodStack);
	}

	@Redirect(method = {"hasBestOptionInInv", "getBestFoodForCitizen", "checkForFoodInBuilding"}, remap = false, at = @At(value = "INVOKE", target = "Lcom/minecolonies/api/crafting/ItemStorage;getItem()Lnet/minecraft/world/item/Item;", remap = false, ordinal = 0))
	private static Item getFoodCandidate(ItemStorage foodStack)
	{
		return FoodUtils2.getTierRepresentedFood(foodStack.getItemStack());
	}

	// The intervening getItem() supplies the real food identity to checkLastEaten.
	@Redirect(method = "getBestFoodForCitizen", remap = false, at = @At(value = "INVOKE", target = "Lcom/minecolonies/api/crafting/ItemStorage;getItem()Lnet/minecraft/world/item/Item;", remap = false, ordinal = 2))
	private static Item getBestFoodForCitizen2(ItemStorage foodStack)
	{
		return FoodUtils2.getTierRepresentedFood(foodStack.getItemStack());
	}

}
