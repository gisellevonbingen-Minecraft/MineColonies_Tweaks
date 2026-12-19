package steve_gall.minecolonies_tweaks.mixin.common.minecraft;

import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.minecolonies.core.blocks.MinecoloniesCropBlock;

import net.minecraft.world.level.block.state.BlockState;

@Mixin(targets = "net.minecraft.world.entity.animal.Bee$BeeGrowCropGoal", remap = true)
public abstract class BeeGrowCropGoalMixin
{
	@Inject(method = "tick()V", remap = true, slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/tags/BlockTags;BEE_GROWABLES:Lnet/minecraft/tags/TagKey;", remap = true)), at = @At(value = "JUMP", opcode = Opcodes.IFNULL, ordinal = 0, shift = At.Shift.BEFORE))
	private void minecolonies_tweaks$growCrop(CallbackInfo ci, @Local(ordinal = 0) BlockState state, @Local(ordinal = 1) LocalRef<BlockState> state1Ref)
	{
		if (state.getBlock() instanceof MinecoloniesCropBlock crop && !crop.isMaxAge(state))
		{
			var age = state.getValue(MinecoloniesCropBlock.AGE);
			state1Ref.set(state.setValue(MinecoloniesCropBlock.AGE, age + 1));
		}

	}

}
