package com.haoling.farmingmode.mixin;

import com.haoling.farmingmode.GroundAction;
import com.mojang.serialization.Codec;
import java.util.function.IntFunction;
import mekanism.api.gear.ICustomModule;
import mekanism.api.gear.ModuleData;
import mekanism.api.gear.config.ModuleConfig;
import mekanism.api.gear.config.ModuleEnumConfig;
import mekanism.common.content.gear.mekatool.ModuleFarmingUnit;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** 耕作ユニットの「耕作半径」の直後に、地面への動作の切り替えを追加する。 */
@Mixin(value = ModuleData.ModuleDataBuilder.class, remap = false)
public abstract class ModuleDataBuilderMixin<MODULE extends ICustomModule<MODULE>> {
    @Inject(method = "addInstalledCountConfig(Ljava/util/function/IntFunction;Ljava/util/function/IntFunction;Ljava/util/function/IntFunction;)Lmekanism/api/gear/ModuleData$ModuleDataBuilder;",
          at = @At("RETURN"))
    private <TYPE, CONFIG extends ModuleConfig<TYPE>> void farmingmode$addGroundAction(IntFunction<CONFIG> defaultConfig, IntFunction<Codec<CONFIG>> codec,
          IntFunction<StreamCodec<? super RegistryFriendlyByteBuf, CONFIG>> streamCodec, CallbackInfoReturnable<ModuleData.ModuleDataBuilder<MODULE>> cir) {
        if (defaultConfig.apply(1).name().equals(ModuleFarmingUnit.FARMING_RADIUS)) {
            cir.getReturnValue().addConfig(GroundAction.defaultConfig(), ModuleEnumConfig.codec(GroundAction.CODEC), ModuleEnumConfig.streamCodec(GroundAction.STREAM_CODEC));
        }
    }
}
