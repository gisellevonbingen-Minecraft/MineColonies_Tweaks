package steve_gall.minecolonies_tweaks.mixin.client.minecolonies;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.minecolonies.api.crafting.ItemStorage;
import com.minecolonies.core.colony.buildings.views.LivingBuildingView;

import net.minecraft.world.item.Item;
import steve_gall.minecolonies_tweaks.core.common.item.FoodUtils2;

@Mixin(value = LivingBuildingView.class, remap = false)
public abstract class LivingBuildingViewMixin
{
	@Redirect(method = "checkColonyMenu", remap = false, at = @At(value = "INVOKE", target = "Lcom/minecolonies/api/crafting/ItemStorage;getItem()Lnet/minecraft/world/item/Item;", remap = false))
	private static Item checkColonyMenu_getItem(ItemStorage foodStack)
	{
		return FoodUtils2.getTierRepresentedFood(foodStack.getItemStack());
	}

}
