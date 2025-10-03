package net.sandek.mixin.world.gen.chunk;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.registry.Registry;
import net.minecraft.structure.StructureStart;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.structure.Structure;
import net.sandek.main.registry.SandekRegistries;
import net.sandek.world.gen.SandekGeneratorConditions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.function.Consumer;

@Mixin(ChunkGenerator.class)
public abstract class ChunkGeneratorMixin {
    @ModifyArg(method = "generateFeatures", at = @At(value = "INVOKE", target = "Ljava/util/List;forEach(Ljava/util/function/Consumer;)V"))
    private Consumer<StructureStart> sandek$checkGeneration(Consumer<StructureStart> par1, @Local(argsOnly = true) StructureWorldAccess world, @Local(name = "registry") Registry<Structure> registry, @Local(name = "structure") Structure structure) {
        SandekGeneratorConditions.Condition condition = SandekRegistries.GENERATION_CODITION.get(registry.getKey(structure).orElse(null));
        if (condition != null) {
//            return condition.test();
        }
        return par1;
    }
}
