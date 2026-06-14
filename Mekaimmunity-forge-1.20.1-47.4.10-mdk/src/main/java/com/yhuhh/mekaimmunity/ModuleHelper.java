package com.yhuhh.mekaimmunity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

public class ModuleHelper {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static EffectImmunityHandler.ModuleConfig getPurificationConfig(ItemStack helmet) {
        EffectImmunityHandler.ModuleConfig config = new EffectImmunityHandler.ModuleConfig();
        config.removeNegative = false;
        config.removeNeutral = false;
        config.removePositive = false;

        CompoundTag tag = helmet.getTag();
        if (tag == null) {
            LOGGER.debug("Helmet has no NBT tag");
            return config;
        }

        if (!tag.contains("mekData")) return config;
        CompoundTag mekData = tag.getCompound("mekData");
        if (!mekData.contains("modules")) return config;
        CompoundTag modules = mekData.getCompound("modules");
        String moduleId = "mekanism:inhalation_purification_unit";
        if (!modules.contains(moduleId)) return config;
        CompoundTag moduleData = modules.getCompound(moduleId);

        // 根据实际 NBT 字段名读取
        if (moduleData.contains("harmful_effects")) {
            config.removeNegative = moduleData.getBoolean("harmful_effects");
        }
        if (moduleData.contains("neutral_effects")) {
            config.removeNeutral = moduleData.getBoolean("neutral_effects");
        }
        if (moduleData.contains("beneficial_effects")) {
            config.removePositive = moduleData.getBoolean("beneficial_effects");
        }
        LOGGER.info("Module config from NBT: removeNegative={}, removeNeutral={}, removePositive={}",
                config.removeNegative, config.removeNeutral, config.removePositive);
        return config;
    }
}