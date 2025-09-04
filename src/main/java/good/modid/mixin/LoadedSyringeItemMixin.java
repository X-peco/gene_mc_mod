package good.modid.mixin;

import good.modid.Good;
import good.modid.item.LoadedSyringeItem;
import good.modid.item.ModItems;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Random;

@Mixin(LoadedSyringeItem.class)
public class LoadedSyringeItemMixin {

    private static final List<StatusEffect> POSSIBLE_EFFECTS = List.of(
            StatusEffects.LUCK,
            StatusEffects.SPEED,
            StatusEffects.REGENERATION,
            StatusEffects.STRENGTH,
            StatusEffects.SATURATION
    );

    @Inject(method = "finishUsing", at = @At("HEAD"), cancellable = true)
    private void injectRandomEffectForFolate(ItemStack stack, World world, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        Good.LOGGER.info("LoadedSyringeItemMixin is being called for item: " + stack.getItem().toString());
        // Check if the item is the one we want to modify
        if (stack.isOf(ModItems.LOADED_SYRINGE_FOLATE)) {
            Good.LOGGER.info("Item is LOADED_SYRINGE_FOLATE, applying custom logic.");
            if (user instanceof PlayerEntity player) {
                if (!world.isClient) {
                    // Select and apply a random effect
                    Random random = new Random();
                    StatusEffect chosenEffect = POSSIBLE_EFFECTS.get(random.nextInt(POSSIBLE_EFFECTS.size()));
                    player.addStatusEffect(new StatusEffectInstance(chosenEffect, 1200, 0)); // 60 seconds
                    player.playSound(SoundEvents.ENTITY_GENERIC_DRINK, 1.0f, 1.0f);
                }

                // Consume the item and return an empty syringe if not in creative mode
                if (!player.getAbilities().creativeMode) {
                    cir.setReturnValue(new ItemStack(ModItems.SYRINGE));
                } else {
                    cir.setReturnValue(stack);
                }
            } else {
                // For non-player entities, just return the stack
            cir.setReturnValue(stack);
        }
    }
        // If it's not our special syringe, do nothing and let the original method run
    }
}
