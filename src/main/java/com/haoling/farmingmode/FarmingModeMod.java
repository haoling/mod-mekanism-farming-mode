package com.haoling.farmingmode;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.Mod;

/** メカツールの耕作ユニットに「無効 / 道 / 農地」の切り替えを足す mod（サーバー/クライアント両方に必要）。 */
@Mod(FarmingModeMod.MOD_ID)
public class FarmingModeMod {
    public static final String MOD_ID = "farmingmode";
    /** モジュール設定のキー。翻訳キーは module.farmingmode.ground_action に対応。 */
    public static final ResourceLocation GROUND_ACTION = ResourceLocation.fromNamespaceAndPath(MOD_ID, "ground_action");
}
