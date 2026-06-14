package com.yhuhh.mekaimmunity;

import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.Event.Result;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

public class EffectImmunityHandler {
    private static final Logger LOGGER = LogUtils.getLogger();

    @SubscribeEvent
    public void onMobEffectApplied(MobEffectEvent.Applicable event) {
        if (!(event.getEntity() instanceof Player player)) return;

        MobEffect effect = event.getEffectInstance().getEffect();
        MobEffectCategory category = effect.getCategory();

        ItemStack helmet = player.getInventory().armor.get(3);
        if (helmet.isEmpty()) return;

        String helmetRegName = helmet.getItem().builtInRegistryHolder().key().location().toString();
        if (!"mekanism:mekasuit_helmet".equals(helmetRegName)) return;

        ModuleConfig config = ModuleHelper.getPurificationConfig(helmet);
        if (config == null) return;

        boolean shouldCancel = false;
        if (category == MobEffectCategory.HARMFUL && config.removeNegative) {
            shouldCancel = true;
        } else if (category == MobEffectCategory.NEUTRAL && config.removeNeutral) {
            shouldCancel = true;
        } else if (category == MobEffectCategory.BENEFICIAL && config.removePositive) {
            shouldCancel = true;
        }

        if (shouldCancel) {
            event.setResult(Result.DENY);
            // 每 30 秒发送一次消息，避免刷屏
            if (player.tickCount % 600 == 0) {
                player.displayClientMessage(Component.translatable("mekaimmunity.message.blocked"), true);
            }
            LOGGER.info("Blocked effect {} for player {}", effect.getDisplayName().getString(), player.getName().getString());
        }
    }

    public static class ModuleConfig {
        public boolean removeNegative;
        public boolean removeNeutral;
        public boolean removePositive;
    }
}