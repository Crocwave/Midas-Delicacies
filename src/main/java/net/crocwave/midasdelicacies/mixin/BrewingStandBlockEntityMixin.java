package net.crocwave.midasdelicacies.mixin;

import net.crocwave.midasdelicacies.item.ModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BrewingStandBlockEntity.class)
public class BrewingStandBlockEntityMixin {
    @Inject(method = "canPlaceItem", at = @At("HEAD"), cancellable = true)
    private void allowGoblet(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (slot < 3
                && ((BrewingStandBlockEntity) (Object) this).getItem(slot).isEmpty()
                && (stack.is(ModItems.GOLDEN_GOBLET)
                || stack.is(ModItems.EMPTY_GOLDEN_GOBLET))) {
            cir.setReturnValue(true);
        }
    }
}
