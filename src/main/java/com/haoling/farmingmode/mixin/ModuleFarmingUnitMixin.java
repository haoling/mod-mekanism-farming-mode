package com.haoling.farmingmode.mixin;

import com.haoling.farmingmode.GroundAction;
import mekanism.api.energy.IEnergyContainer;
import mekanism.common.content.gear.mekatool.ModuleFarmingUnit;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.util.Lazy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** 選んだ動作以外（道にする・農地にする）を飛ばす。斧の動作と焚き火の消火はそのまま。 */
@Mixin(value = ModuleFarmingUnit.class, remap = false)
public abstract class ModuleFarmingUnitMixin {
    @Inject(method = "flattenAOE", at = @At("HEAD"), cancellable = true)
    private void farmingmode$onlyPath(UseOnContext context, Lazy<BlockState> state, IEnergyContainer energy, int diameter, CallbackInfoReturnable<InteractionResult> cir) {
        if (GroundAction.get(context.getItemInHand()) != GroundAction.PATH) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }

    @Inject(method = "tillAOE", at = @At("HEAD"), cancellable = true)
    private void farmingmode$onlyFarmland(UseOnContext context, Lazy<BlockState> state, IEnergyContainer energy, int diameter, CallbackInfoReturnable<InteractionResult> cir) {
        if (GroundAction.get(context.getItemInHand()) != GroundAction.FARMLAND) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }
}
