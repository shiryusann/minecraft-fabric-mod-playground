package mod.physics.mixin;

import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.material.WaterFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WaterFluid.class)
public class WaterFluidMixin {
	// Vanilla default is 5 ticks; higher value means slower water spreading.
	private static final int WATER_TICK_DELAY = 10;

	@Inject(method = "getTickDelay", at = @At("HEAD"), cancellable = true)
	private void physicsTest$modifyWaterTickDelay(LevelReader level, CallbackInfoReturnable<Integer> cir) {
		cir.setReturnValue(WATER_TICK_DELAY);
	}
}
