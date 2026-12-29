package net.crocwave.midasdelicacies.potion;

import net.crocwave.midasdelicacies.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.Properties;

public class EmptyGoldenGobletItem extends Item {
    public EmptyGoldenGobletItem(Properties properties) {
        super(properties);
    }

    // water source block functionality
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);

        if (hit.getType() == HitResult.Type.BLOCK
                && level.getFluidState(hit.getBlockPos()).is(FluidTags.WATER)) {
            ItemStack filled = fill(level, player, hand);
            return InteractionResult.SUCCESS.heldItemTransformedTo(filled);
        }
        return InteractionResult.PASS;
    }

    // water cauldron functionality
    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);

        if (!state.is(Blocks.WATER_CAULDRON)) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            LayeredCauldronBlock.lowerFillLevel(state, level, pos);
        }
        Player player = context.getPlayer();
        player.setItemInHand(context.getHand(), fill(level, player, context.getHand()));
        return InteractionResult.SUCCESS;
    }

    private ItemStack fill(Level level, Player player, InteractionHand hand) {
        level.playSound(player, player.blockPosition(), SoundEvents.BOTTLE_FILL,
                SoundSource.PLAYERS, 1.0f, 1.0f);
        return ItemUtils.createFilledResult(player.getItemInHand(hand), player,
                new ItemStack(ModItems.GOLDEN_GOBLET));
    }
}