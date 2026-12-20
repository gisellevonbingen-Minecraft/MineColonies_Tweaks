package steve_gall.minecolonies_tweaks.mixin.client.minecolonies;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.minecolonies.api.crafting.ItemStorage;
import com.minecolonies.core.client.gui.modules.building.RestaurantMenuModuleWindow;

import net.minecraft.world.item.Item;
import steve_gall.minecolonies_tweaks.core.common.item.FoodUtils2;

@Mixin(value = RestaurantMenuModuleWindow.class, remap = false)
public abstract class RestaurantMenuModuleWindowMixin
{
	@Redirect(method = "updateStockList", remap = false, at = @At(value = "INVOKE", target = "Lcom/minecolonies/api/crafting/ItemStorage;getItem()Lnet/minecraft/world/item/Item;", remap = false))
	private Item updateStockList_getItem(ItemStorage foodStack)
	{
		return FoodUtils2.getTierRepresentedFood(foodStack.getItemStack());
	}

}
