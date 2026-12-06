package com.iiampanda.morph.api;

import com.iiampanda.morph.api.morph.MorphVariant;
import com.iiampanda.morph.common.mode.MorphMode;
import net.minecraft.network.chat.Component;

import java.util.function.Supplier;

public final class AddonApi
{
    public interface VariantProvider
    {
        default String group(MorphVariant variant)
        {
            return null;
        }

        default Component name(MorphVariant variant)
        {
            return null;
        }

        default String label(MorphVariant variant)
        {
            return null;
        }

        default boolean visible(MorphVariant variant)
        {
            return true;
        }

        default boolean keepVariant(MorphVariant variant)
        {
            return false;
        }

        default Component groupName(MorphVariant variant)
        {
            return null;
        }

        default float guiPitch(net.minecraft.world.entity.LivingEntity entity)
        {
            return 10F;
        }

        default float guiYaw(net.minecraft.world.entity.LivingEntity entity)
        {
            return 0F;
        }

        default float guiScale(net.minecraft.world.entity.LivingEntity entity)
        {
            return 1F;
        }
    }

    public static volatile boolean keysDisabled = false;
    public static volatile boolean hideResourceBar = false;
    /** Players for whom the server should not apply the "floating too long" kick (addons that hold players in midair). */
    public static volatile java.util.function.Predicate<net.minecraft.world.entity.player.Player> keepAirborne = p -> false;
    public static volatile java.util.function.ToDoubleFunction<com.iiampanda.morph.common.save.PlayerData> maxOverride = null;
    public static final java.util.Set<String> hiddenUpgrades = java.util.concurrent.ConcurrentHashMap.newKeySet();
    public static volatile String resourceNameKey = "morph.hud.biomass";
    public static volatile String resourceAmountKey = "morph.gui.biomass.amount";
    public static volatile int barFill = 0xFFB03A2E;
    public static volatile int barBack = 0xFF2A1A1A;
    public static volatile int barLabel = 0xFFFFCCCC;
    public static volatile String costUnit = "BM";
    public static volatile boolean biomassAlwaysUnlocked = false;
    public static volatile Supplier<MorphMode> modeFactory = null;
    public static volatile VariantProvider provider = new VariantProvider() {};

    private AddonApi()
    {
    }

    public static void reset()
    {
        keysDisabled = false;
        hideResourceBar = false;
        maxOverride = null;
        resourceNameKey = "morph.hud.biomass";
        resourceAmountKey = "morph.gui.biomass.amount";
        barFill = 0xFFB03A2E;
        barBack = 0xFF2A1A1A;
        barLabel = 0xFFFFCCCC;
        costUnit = "BM";
        biomassAlwaysUnlocked = false;
        modeFactory = null;
        provider = new VariantProvider() {};
    }
}
