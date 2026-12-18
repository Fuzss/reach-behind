package fuzs.reachbehind.common.init;

import fuzs.reachbehind.common.ReachBehind;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        /**
         * The hanging blocks that are permitted to pass clicks to the block they attach to.
         */
        public static final TagKey<Block> PASSES_CLICKS_THROUGH_BLOCK_TAG = register("passes_clicks_through");
        /**
         * Blocks that do not accept passed-through clicks from hanging blocks or entities.
         */
        public static final TagKey<Block> REQUIRES_DIRECT_CLICKS_BLOCK_TAG = register("requires_direct_clicks");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, ReachBehind.id(name));
        }
    }

    public static class EntityTypes {
        /**
         * The hanging entities that are permitted to pass clicks to the block they attach to.
         */
        public static final TagKey<EntityType<?>> PASSES_CLICKS_THROUGH_ENTITY_TYPE_TAG = register(
                "passes_clicks_through");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, ReachBehind.id(name));
        }
    }
}
