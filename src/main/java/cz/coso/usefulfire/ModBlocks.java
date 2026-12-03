package cz.coso.usefulfire;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {

    public static final ResourceKey<Block> ASH_BLOCK_KEY =
            ResourceKey.create(
                    Registries.BLOCK,
                    Identifier.fromNamespaceAndPath("useful-fire", "ash_block")
            );

    public static final Block ASH_BLOCK = Registry.register(
            BuiltInRegistries.BLOCK,
            ASH_BLOCK_KEY,
            new AshBlock(
                    BlockBehaviour.Properties.of()
                            .setId(ASH_BLOCK_KEY)
            )
    );

    public static final ResourceKey<Item> ASH_BLOCK_ITEM_KEY =
            ResourceKey.create(
                    Registries.ITEM,
                    Identifier.fromNamespaceAndPath("useful-fire", "ash_block")
            );

    public static final BlockItem ASH_BLOCK_ITEM = Registry.register(
            BuiltInRegistries.ITEM,
            ASH_BLOCK_ITEM_KEY,
            new BlockItem(
                    ASH_BLOCK,
                    new Item.Properties()
                            .useBlockDescriptionPrefix()
                            .setId(ASH_BLOCK_ITEM_KEY)
            )
    );

    public static void initialize() {
        // Loads this class and registers the block
    }
}