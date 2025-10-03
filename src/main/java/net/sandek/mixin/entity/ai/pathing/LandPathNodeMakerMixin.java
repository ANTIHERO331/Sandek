package net.sandek.mixin.entity.ai.pathing;

import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.ai.pathing.PathNodeMaker;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LandPathNodeMaker.class)
public abstract class LandPathNodeMakerMixin extends PathNodeMaker {
    @Shadow protected abstract @Nullable PathNode getPathNode(int x, int y, int z, int maxYStep, double prevFeetY, Direction direction, PathNodeType nodeType);

    @Shadow protected abstract PathNodeType getNodeType(int x, int y, int z);

    @Shadow protected abstract double getFeetY(BlockPos pos);

    @Shadow protected abstract boolean isValidAdjacentSuccessor(@Nullable PathNode node, PathNode successor);

    @Inject(method = "getSuccessors", at = @At("TAIL"), cancellable = true)
    private void sandek$strengthenSuccessors(PathNode[] successors, PathNode currentNode, CallbackInfoReturnable<Integer> cir) {
        int i = cir.getReturnValueI();
        PathNodeType pathNodeType = this.getNodeType(currentNode.x, currentNode.y + 1, currentNode.z);
        PathNodeType pathNodeType2 = this.getNodeType(currentNode.x, currentNode.y, currentNode.z);
        double feetY = getFeetY(new BlockPos(currentNode.x, currentNode.y, currentNode.z));
        int stepHeight = this.entity.getPathfindingPenalty(pathNodeType) >= 0.0F && pathNodeType2 != PathNodeType.STICKY_HONEY ? 0 : MathHelper.floor(Math.max(1.0F, this.entity.getStepHeight()));
        for (Direction direction : Direction.Type.VERTICAL) {
            PathNode next = getPathNode(currentNode.x, currentNode.y + direction.getOffsetY(), currentNode.z,
                    stepHeight, feetY, direction, pathNodeType2);
            if (this.isValidAdjacentSuccessor(next, currentNode)) {
                successors[i++] = next;
            }

            for (Direction horizontal : Direction.Type.HORIZONTAL) {
                PathNode vertHoriNext = getPathNode(currentNode.x + horizontal.getOffsetX(), currentNode.y + direction.getOffsetY(), currentNode.z + horizontal.getOffsetZ(),
                        stepHeight, feetY, horizontal, pathNodeType2);
                if (this.isValidAdjacentSuccessor(vertHoriNext, currentNode)) {
                    successors[i++] = vertHoriNext;
                }
            }
        }

        cir.setReturnValue(i);
    }
}
