package logictechcorp.netherex.registry;

import logictechcorp.netherex.NetherExConstants;
import logictechcorp.netherex.platform.registration.RegistrationProvider;
import logictechcorp.netherex.platform.registration.RegistryObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.stream.Stream;

public class NetherExCreativeTabs
{
    public static final RegistrationProvider<CreativeModeTab> CREATIVE_TABS = RegistrationProvider.get(BuiltInRegistries.CREATIVE_MODE_TAB, NetherExConstants.MOD_ID);

    public static final RegistryObject<CreativeModeTab, CreativeModeTab> DEFAULT = CREATIVE_TABS.register("default", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
            .icon(() -> new ItemStack(Items.NETHERRACK))
            .title(Component.translatable("creative_mode_tab.netherex.default"))
            .displayItems((itemDisplayParameters, output) -> {
                getSortedItemEntries().forEach(output::accept);
            })
            .build()

    );

    public static void initialize()
    {

    }

    private static List<ItemLike> getSortedItemEntries()
    {
        return List.of(
                NetherExBlocks.GLOOMY_NETHERRACK.get(),
                NetherExBlocks.GLOOMY_QUARTZ_ORE.get(),
                NetherExBlocks.GLOOMY_GOLD_ORE.get(),
                NetherExBlocks.GLOOMY_NETHERRACK_PATH.get(),
                NetherExBlocks.GLOOMY_NETHER_BRICKS.get(),
                NetherExBlocks.CRACKED_GLOOMY_NETHER_BRICKS.get(),
                NetherExBlocks.CHISELED_GLOOMY_NETHER_BRICKS.get(),
                NetherExBlocks.GLOOMY_NETHER_BRICK_FENCE.get(),
                NetherExBlocks.GLOOMY_NETHER_BRICK_FENCE_GATE.get(),
                NetherExBlocks.GLOOMY_NETHER_BRICK_SLAB.get(),
                NetherExBlocks.GLOOMY_NETHER_BRICK_STAIRS.get(),
                NetherExBlocks.GLOOMY_NETHER_BRICK_WALL.get(),
                NetherExBlocks.POLISHED_GLOOMY_NETHERRACK.get(),
                NetherExBlocks.POLISHED_GLOOMY_NETHERRACK_FENCE.get(),
                NetherExBlocks.POLISHED_GLOOMY_NETHERRACK_FENCE_GATE.get(),
                NetherExBlocks.POLISHED_GLOOMY_NETHERRACK_SLAB.get(),
                NetherExBlocks.POLISHED_GLOOMY_NETHERRACK_STAIRS.get(),
                NetherExBlocks.POLISHED_GLOOMY_NETHERRACK_WALL.get(),
                NetherExBlocks.CHISELED_POLISHED_GLOOMY_NETHERRACK.get(),

                NetherExBlocks.THORNSTALK.get(),

                NetherExBlocks.FIERY_NETHERRACK.get(),
                NetherExBlocks.FIERY_QUARTZ_ORE.get(),
                NetherExBlocks.FIERY_GOLD_ORE.get(),
                NetherExBlocks.FIERY_NETHERRACK_PATH.get(),
                NetherExBlocks.FIERY_NETHER_BRICKS.get(),
                NetherExBlocks.CRACKED_FIERY_NETHER_BRICKS.get(),
                NetherExBlocks.CHISELED_FIERY_NETHER_BRICKS.get(),
                NetherExBlocks.FIERY_NETHER_BRICK_FENCE.get(),
                NetherExBlocks.FIERY_NETHER_BRICK_FENCE_GATE.get(),
                NetherExBlocks.FIERY_NETHER_BRICK_SLAB.get(),
                NetherExBlocks.FIERY_NETHER_BRICK_STAIRS.get(),
                NetherExBlocks.FIERY_NETHER_BRICK_WALL.get(),
                NetherExBlocks.POLISHED_FIERY_NETHERRACK.get(),
                NetherExBlocks.POLISHED_FIERY_NETHERRACK_FENCE.get(),
                NetherExBlocks.POLISHED_FIERY_NETHERRACK_FENCE_GATE.get(),
                NetherExBlocks.POLISHED_FIERY_NETHERRACK_SLAB.get(),
                NetherExBlocks.POLISHED_FIERY_NETHERRACK_STAIRS.get(),
                NetherExBlocks.POLISHED_FIERY_NETHERRACK_WALL.get(),
                NetherExBlocks.CHISELED_POLISHED_FIERY_NETHERRACK.get(),


                NetherExBlocks.LIVELY_NETHERRACK.get(),
                NetherExBlocks.LIVELY_QUARTZ_ORE.get(),
                NetherExBlocks.LIVELY_GOLD_ORE.get(),
                NetherExBlocks.LIVELY_NETHERRACK_PATH.get(),
                NetherExBlocks.LIVELY_NETHER_BRICKS.get(),
                NetherExBlocks.CRACKED_LIVELY_NETHER_BRICKS.get(),
                NetherExBlocks.CHISELED_LIVELY_NETHER_BRICKS.get(),
                NetherExBlocks.LIVELY_NETHER_BRICK_FENCE.get(),
                NetherExBlocks.LIVELY_NETHER_BRICK_FENCE_GATE.get(),
                NetherExBlocks.LIVELY_NETHER_BRICK_SLAB.get(),
                NetherExBlocks.LIVELY_NETHER_BRICK_STAIRS.get(),
                NetherExBlocks.LIVELY_NETHER_BRICK_WALL.get(),
                NetherExBlocks.POLISHED_LIVELY_NETHERRACK.get(),
                NetherExBlocks.POLISHED_LIVELY_NETHERRACK_FENCE.get(),
                NetherExBlocks.POLISHED_LIVELY_NETHERRACK_FENCE_GATE.get(),
                NetherExBlocks.POLISHED_LIVELY_NETHERRACK_SLAB.get(),
                NetherExBlocks.POLISHED_LIVELY_NETHERRACK_STAIRS.get(),
                NetherExBlocks.POLISHED_LIVELY_NETHERRACK_WALL.get(),
                NetherExBlocks.CHISELED_POLISHED_LIVELY_NETHERRACK.get(),
                NetherExBlocks.ELDER_NYLIUM.get(),
                NetherExBlocks.BROWN_ELDER_MUSHROOM.get(),
                NetherExBlocks.BROWN_ELDER_MUSHROOM_BLOCK.get(),
                NetherExBlocks.RED_ELDER_MUSHROOM.get(),
                NetherExBlocks.RED_ELDER_MUSHROOM_BLOCK.get(),
                NetherExBlocks.ELDER_MUSHROOM_STEM.get(),

                NetherExBlocks.GLOWING_OBSIDIAN.get(),
                NetherExBlocks.POLISHED_NETHERRACK.get(),
                NetherExBlocks.CHISELED_POLISHED_NETHERRACK.get(),
                NetherExBlocks.POLISHED_NETHERRACK_FENCE.get(),
                NetherExBlocks.POLISHED_NETHERRACK_FENCE_GATE.get(),
                NetherExBlocks.POLISHED_NETHERRACK_SLAB.get(),
                NetherExBlocks.POLISHED_NETHERRACK_STAIRS.get(),
                NetherExBlocks.POLISHED_NETHERRACK_WALL.get(),

                NetherExBlocks.POLISHED_GLOWSTONE.get(),
                NetherExBlocks.CHISELED_POLISHED_GLOWSTONE.get(),
                NetherExBlocks.POLISHED_GLOWSTONE_FENCE.get(),
                NetherExBlocks.POLISHED_GLOWSTONE_FENCE_GATE.get(),
                NetherExBlocks.POLISHED_GLOWSTONE_SLAB.get(),
                NetherExBlocks.POLISHED_GLOWSTONE_STAIRS.get(),
                NetherExBlocks.POLISHED_GLOWSTONE_WALL.get(),

                NetherExBlocks.NETHER_BRICK_FENCE_GATE.get(),
                NetherExBlocks.CRACKED_CRIMSON_NETHER_BRICKS.get(),
                NetherExBlocks.CHISELED_CRIMSON_NETHER_BRICKS.get(),
                NetherExBlocks.CRIMSON_NETHER_BRICK_FENCE.get(),
                NetherExBlocks.CRIMSON_NETHER_BRICK_FENCE_GATE.get(),

                NetherExBlocks.CRIMSON_NYLIUM_PATH.get(),
                NetherExBlocks.WARPED_NYLIUM_PATH.get(),
                NetherExBlocks.CRIMSON_ROOT_THATCH.get(),
                NetherExBlocks.WARPED_ROOT_THATCH.get(),
                NetherExBlocks.TWISTED_SHROOMLIGHT.get(),
                NetherExBlocks.HOLLOW_SHROOMLIGHT.get(),
                NetherExBlocks.HOLLOW_TWISTED_SHROOMLIGHT.get(),

                NetherExBlocks.ASHEN_NETHER_BRICKS.get(),
                NetherExBlocks.CRACKED_ASHEN_NETHER_BRICKS.get(),
                NetherExBlocks.CHISELED_ASHEN_NETHER_BRICKS.get(),
                NetherExBlocks.ASHEN_NETHER_BRICK_FENCE.get(),
                NetherExBlocks.ASHEN_NETHER_BRICK_FENCE_GATE.get(),
                NetherExBlocks.ASHEN_NETHER_BRICK_SLAB.get(),
                NetherExBlocks.ASHEN_NETHER_BRICK_STAIRS.get(),
                NetherExBlocks.ASHEN_NETHER_BRICK_WALL.get(),

                NetherExBlocks.WARPED_NETHER_BRICKS.get(),
                NetherExBlocks.CRACKED_WARPED_NETHER_BRICKS.get(),
                NetherExBlocks.CHISELED_WARPED_NETHER_BRICKS.get(),
                NetherExBlocks.WARPED_NETHER_BRICK_FENCE.get(),
                NetherExBlocks.WARPED_NETHER_BRICK_FENCE_GATE.get(),
                NetherExBlocks.WARPED_NETHER_BRICK_SLAB.get(),
                NetherExBlocks.WARPED_NETHER_BRICK_STAIRS.get(),
                NetherExBlocks.WARPED_NETHER_BRICK_WALL.get(),

                NetherExBlocks.BOOMSTONE.get(),
                NetherExBlocks.ASH_BLOCK.get(),
                NetherExBlocks.WITHER_BONE_BLOCK.get(),
                NetherExBlocks.BASALT_FUMAROLE.get(),
                NetherExBlocks.BLACKSTONE_FUMAROLE.get(),
                NetherExBlocks.KILN.get(),

                NetherExItems.GLOOMY_NETHER_BRICK.get(),
                NetherExItems.FIERY_NETHER_BRICK.get(),
                NetherExItems.LIVELY_NETHER_BRICK.get(),
                NetherExBlocks.WARPED_WART.get(),
                NetherExBlocks.SHROOMSTEM.get(),
                NetherExBlocks.TWISTED_SHROOMSTEM.get(),
                NetherExItems.NETHERITE_NUGGET.get(),
                NetherExItems.NETHERITE_HORSE_ARMOR.get(),
                NetherExItems.WITHER_BONE.get(),
                NetherExItems.WITHER_BONE_MEAL.get(),
                NetherExItems.HOGLIN_TUSK.get(),
                NetherExItems.RIBS.get(),
                NetherExItems.COOKED_RIBS.get(),
                NetherExItems.SHROOMFRUIT.get(),
                NetherExItems.TWISTED_SHROOMFRUIT.get(),
                NetherExItems.STRIDER_BUCKET.get(),
                NetherExItems.ASH.get(),
                NetherExItems.ASHEN_ARROW.get(),

                NetherExItems.SPINOUT_SPAWN_EGG.get(),
                NetherExItems.WISP_SPAWN_EGG.get(),
                NetherExItems.SALAMANDER_SPAWN_EGG.get(),
                NetherExItems.MOGUS_SPAWN_EGG.get(),
                NetherExItems.FLAEMOTH_SPAWN_EGG.get()
                );
    }
}
