package com.crystalplayz.ironmanmod.mixin;

import com.crystalplayz.ironmanmod.XRayClientState;
import net.minecraft.client.renderer.chunk.SectionCompiler;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SectionCompiler.class)
public abstract class SectionCompilerMixin {
    @Redirect(
            method = "compile",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"
            )
    )
    private boolean ironmanmod$hideNonOreBlocks(BlockState state) {
        return state.isAir()
                || (XRayClientState.isEnabled() && !XRayClientState.isOre(state));
    }
}