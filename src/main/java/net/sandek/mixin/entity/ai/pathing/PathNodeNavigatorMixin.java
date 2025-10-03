package net.sandek.mixin.entity.ai.pathing;

import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.ai.pathing.PathNodeMaker;
import net.minecraft.entity.ai.pathing.PathNodeNavigator;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PathNodeNavigator.class)
public abstract class PathNodeNavigatorMixin {
    @Mutable
    @Shadow @Final private PathNode[] successors;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void sandek$initializeSuccessorSize(PathNodeMaker pathNodeMaker, int range, CallbackInfo ci) {
        this.successors = new PathNode[64];
    }
}
