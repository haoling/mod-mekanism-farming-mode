package com.haoling.farmingmode;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import java.util.Locale;
import mekanism.api.gear.IModule;
import mekanism.api.gear.IModuleHelper;
import mekanism.api.gear.config.ModuleConfig;
import mekanism.api.gear.config.ModuleEnumConfig;
import mekanism.api.text.IHasTextComponent;
import mekanism.common.content.gear.mekatool.ModuleFarmingUnit;
import mekanism.common.registries.MekanismModules;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;

/** 地面を右クリックしたときの動作。 */
public enum GroundAction implements IHasTextComponent, StringRepresentable {
    OFF,
    PATH,
    FARMLAND;

    /** 設定がまだ保存されていないユニットの値。1 回目の右クリックが Mekanism 本来と同じ「道」になる。 */
    public static final GroundAction DEFAULT = PATH;

    public static final Codec<GroundAction> CODEC = StringRepresentable.fromEnum(GroundAction::values);
    public static final StreamCodec<ByteBuf, GroundAction> STREAM_CODEC = ByteBufCodecs.idMapper(
          ByIdMap.continuous(GroundAction::ordinal, values(), ByIdMap.OutOfBoundsStrategy.WRAP), GroundAction::ordinal);

    private final String serializedName = name().toLowerCase(Locale.ROOT);
    private final Component label = Component.translatable("farmingmode.ground_action." + serializedName);

    public static ModuleEnumConfig<GroundAction> defaultConfig() {
        return ModuleEnumConfig.create(FarmingModeMod.GROUND_ACTION, DEFAULT);
    }

    /** アイテムに付いている耕作ユニットの設定を読む。 */
    public static GroundAction get(ItemStack stack) {
        IModule<ModuleFarmingUnit> module = IModuleHelper.INSTANCE.getModule(stack, MekanismModules.FARMING_UNIT);
        ModuleConfig<GroundAction> config = module == null ? null : module.getConfig(FarmingModeMod.GROUND_ACTION);
        return config == null ? DEFAULT : config.get();
    }

    @Override
    public Component getTextComponent() {
        return label;
    }

    @Override
    public String getSerializedName() {
        return serializedName;
    }
}
