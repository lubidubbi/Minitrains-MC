package minitrains;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class MiniTrains implements ModInitializer {
    @Override
    public void onInitialize() {
        for (String name : new String[] {"straight_track", "curved_track", "crossing_track", "buffer_stop"}) {
            register(name);
        }
    }

    private static void register(String name) {
        Identifier id = Identifier.fromNamespaceAndPath("minitrains", name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey,
                new TrackBlock(BlockBehaviour.Properties.of().setId(blockKey).strength(1.0f).noOcclusion()));
        Registry.register(BuiltInRegistries.ITEM, itemKey,
                new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));
    }
}
