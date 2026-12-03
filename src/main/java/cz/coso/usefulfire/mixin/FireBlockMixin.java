package cz.coso.usefulfire.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import cz.coso.usefulfire.ModBlocks;

@Mixin(FireBlock.class)
public class FireBlockMixin {

    @Redirect(
            method = "checkBurnOut",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;removeBlock(Lnet/minecraft/core/BlockPos;Z)Z"
            )
    )
    private boolean turnIntoCoal(Level level, BlockPos pos, boolean moving) {
        BlockState oldState = level.getBlockState(pos);

        if (oldState.isAir()) {
            return false;
        }

        level.setBlockAndUpdate(pos, ModBlocks.ASH_BLOCK.defaultBlockState());

        for (Direction direction : Direction.values()) {
            BlockPos adjacent = pos.relative(direction);

            if (level.getBlockState(adjacent).is(Blocks.FIRE)) {
                level.removeBlock(adjacent, false);
            }
        }

        return true;
    }
}