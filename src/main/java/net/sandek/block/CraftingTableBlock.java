package net.sandek.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.stat.Stats;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.screen.TickedCraftingScreenHandler;

import java.util.List;

public class CraftingTableBlock extends Block {
    public static final MutableText METAL_BONUS_TOOLTIP = Text.translatable("block.tooltip.metal_crafting_table_addition");
    private final int level;

    public CraftingTableBlock(int level, Settings settings) {
        super(settings);
        this.level = level;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (world.isClient) return ActionResult.SUCCESS;
        else {
            player.openHandledScreen(state.createScreenHandlerFactory(world, pos));
            if (player.currentScreenHandler instanceof TickedCraftingScreenHandler tickedCraftingScreenHandler) {
                ((PlayerDataAccessor) player).getCraftingHandler().onScreenHandlerOpen(tickedCraftingScreenHandler);
            }

            player.incrementStat(Stats.INTERACT_WITH_CRAFTING_TABLE);
            return ActionResult.CONSUME;
        }
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.sandek.crafting_level_hint" + getLevel()).formatted(Formatting.DARK_GREEN));
        if (level > 1) tooltip.add(METAL_BONUS_TOOLTIP.formatted(Formatting.DARK_GREEN));
    }

    @Override
    protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
        return new SimpleNamedScreenHandlerFactory((syncId, inventory, player) ->
                new TickedCraftingScreenHandler(syncId, getLevel(), inventory, ScreenHandlerContext.create(world, pos)),
                Text.translatable(state.getBlock().getTranslationKey())
        );
    }

    public int getLevel() {
        return level;
    }
}
