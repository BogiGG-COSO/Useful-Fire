package cz.coso.usefulfire;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class AshBlock extends FallingBlock {

    public AshBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public int getDustColor(
            BlockState state,
            BlockGetter level,
            BlockPos pos
    ) {
        return 0x777777;
    }
}