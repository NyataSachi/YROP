package net.mcreator.yourrequestourproblem.client.renderer.blockentity;

import java.util.EnumSet;
import java.util.Set;
import net.minecraft.core.Direction;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;

@OnlyIn(Dist.CLIENT)
public class CustomEndRenderState extends BlockEntityRenderState {
    public final Set<Direction> facesToShow = EnumSet.noneOf(Direction.class);
}