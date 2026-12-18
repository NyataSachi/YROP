package net.mcreator.yourrequestourproblem.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.Holder;

import net.mcreator.yourrequestourproblem.init.YourRequestOurProblemModBiomes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements YourRequestOurProblemModBiomes.YourRequestOurProblemModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> your_request_our_problem_dimensionTypeReference;

	@WrapMethod(method = "surfaceRule")
	public SurfaceRules.RuleSource surfaceRule(Operation<SurfaceRules.RuleSource> original) {
		SurfaceRules.RuleSource retval = original.call();
		if (this.your_request_our_problem_dimensionTypeReference != null) {
			retval = YourRequestOurProblemModBiomes.adaptSurfaceRule(retval, this.your_request_our_problem_dimensionTypeReference);
		}
		return retval;
	}

	@Override
	public void setyour_request_our_problemDimensionTypeReference(Holder<DimensionType> dimensionType) {
		this.your_request_our_problem_dimensionTypeReference = dimensionType;
	}
}