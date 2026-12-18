package fuzs.reachbehind.common.data.tags;

import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagAppender;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import fuzs.reachbehind.common.init.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

public class ModBlockTagsProvider extends AbstractTagsProvider<Block> {

    public ModBlockTagsProvider(DataProviderContext context) {
        super(Registries.BLOCK, context);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {
        addCommonBlocks(this.tag(ModTags.Blocks.PASSES_CLICKS_THROUGH_BLOCK_TAG));
        this.tag(ModTags.Blocks.REQUIRES_DIRECT_CLICKS_BLOCK_TAG);
    }

    public static AbstractTagAppender<Block> addCommonBlocks(AbstractTagAppender<Block> tagAppender) {
        return tagAppender.addTag(BlockTags.WALL_SIGNS, BlockTags.BANNERS).addOptionalTag("fastitemframes:item_frames");
    }
}
