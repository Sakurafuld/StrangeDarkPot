package com.sakurafuld.strangedarkpot.content.strangedarkpot;

import com.sakurafuld.strangedarkpot.StrangeCommonConfig;
import com.sakurafuld.strangedarkpot.StrangeDarkPot;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityEvent;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.CreativeModeTabRegistry;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

@Mod.EventBusSubscriber(modid = StrangeDarkPot.ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class StrangeDarkPotHandler {
    public static boolean reloaded = true;
    private static final List<Consumer<StrangeDarkPotBlockEntity>> STRANGES = new ArrayList<>();

    @SubscribeEvent
    public static void config(ModConfigEvent event) {
        if (event.getConfig().getSpec() == StrangeCommonConfig.SPEC) {
            reloaded = true;
            StrangeDarkPot.LOG.debug("SDPConfigReloaded!");
        }
    }

    @Nullable
    public static Consumer<StrangeDarkPotBlockEntity> makeStrange(RandomSource random) {
        if (reloaded) {
            List<ItemStack> stacks = CreativeModeTabRegistry.getSortedCreativeModeTabs().stream()
                    .filter(tab -> !StrangeCommonConfig.ITEM_TAB_BLACKLIST.get().contains(CreativeModeTabRegistry.getName(tab).toString()))
                    .flatMap(tab -> tab.getDisplayItems().stream())
                    .toList();
            if (stacks.isEmpty()) {
                StrangeDarkPot.LOG.debug("MakeStrangeCancel!");
                return null;
            }
            reloaded = false;
            STRANGES.clear();
            STRANGES.addAll(stacks.stream()
                    .filter(stack -> !StrangeCommonConfig.ITEM_BLACKLIST.get().contains(ForgeRegistries.ITEMS.getKey(stack.getItem()).toString()))
                    .map(stack -> (Consumer<StrangeDarkPotBlockEntity>) pot -> {
                        Block.popResourceFromFace(pot.getLevel(), pot.getBlockPos(), Direction.UP, stack.copy());
                        Vec3 center = pot.getBlockPos().getCenter();
                        ((ServerLevel) pot.getLevel()).sendParticles(ParticleTypes.POOF, center.x(), center.y() + 0.75, center.z(), 4, 0, 0, 0, 0.06);
                    })
                    .toList());
            StrangeDarkPot.LOG.debug("TabEnd!:{}", STRANGES.size());
            STRANGES.addAll(ForgeRegistries.ENTITY_TYPES.getValues().stream()
                    .filter(type -> !StrangeCommonConfig.ENTITY_BLACKLIST.get().contains(ForgeRegistries.ENTITY_TYPES.getKey(type).toString()))
                    .map(type -> (Consumer<StrangeDarkPotBlockEntity>) pot -> {
                        if (pot.getLevel() instanceof ServerLevel level) {
                            Entity entity = type.spawn(level, null, e -> e.setDeltaMovement(new Vec3(Mth.nextDouble(level.getRandom(), -0.25, 0.25), 0.5, Mth.nextDouble(level.getRandom(), -0.25, 0.25))), pot.getBlockPos().above(), MobSpawnType.MOB_SUMMONED, false, false);
                            if (entity != null) {
                                level.broadcastEntityEvent(entity, EntityEvent.POOF);
                            }
                        }
                    })
                    .toList());
            StrangeDarkPot.LOG.debug("AllEnd!:{}", STRANGES.size());
        }

        if (STRANGES.isEmpty()) {
            return null;
        } else {
            return STRANGES.get(random.nextInt(STRANGES.size()));
        }
    }
}
