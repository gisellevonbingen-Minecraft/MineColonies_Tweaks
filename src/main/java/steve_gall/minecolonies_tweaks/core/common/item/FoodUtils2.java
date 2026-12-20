package steve_gall.minecolonies_tweaks.core.common.item;

import com.minecolonies.api.items.IMinecoloniesFoodItem;
import com.minecolonies.api.items.ModItems;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import steve_gall.minecolonies_tweaks.core.common.init.MCTweaksTags;

public class FoodUtils2
{
	public static Item getTierRepresentedFood(ItemStack foodStack)
	{
		return getTierRepresentedFood(getTaggedFoodTier(foodStack), foodStack.getItem());
	}

	public static int getTaggedFoodTier(ItemStack foodStack)
	{
		if (foodStack.isEmpty() || foodStack.getItem() instanceof IMinecoloniesFoodItem)
		{
			return 0;
		}

		var tier = MCTweaksTags.Items.getFoodTier(foodStack::is);
		return tier > 0 && foodStack.getFoodProperties(null) != null ? tier : 0;
	}

	public static Item getTierRepresentedFood(int tier, Item fallback)
	{
		if (tier == 3)
		{
			return ModItems.hand_pie;
		}
		else if (tier == 2)
		{
			return ModItems.muffin;
		}
		else if (tier == 1)
		{
			return ModItems.cheddar_cheese;
		}
		else
		{
			return fallback;
		}

	}

	private FoodUtils2()
	{

	}

}
