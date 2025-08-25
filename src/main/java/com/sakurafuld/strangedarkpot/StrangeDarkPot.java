package com.sakurafuld.strangedarkpot;

import com.sakurafuld.strangedarkpot.content.StrangeBlockEntities;
import com.sakurafuld.strangedarkpot.content.StrangeBlocks;
import com.sakurafuld.strangedarkpot.content.StrangeItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(StrangeDarkPot.ID)
public class StrangeDarkPot {
    public static final String ID = "strangedarkpot";
    public static final Logger LOG = LoggerFactory.getLogger(ID);

    @SuppressWarnings("removal")
    public StrangeDarkPot() {
        this(FMLJavaModLoadingContext.get());
    }

    public StrangeDarkPot(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();

        bus.addListener(this::tab);

        StrangeBlockEntities.REGISTRY.register(bus);
        StrangeBlocks.REGISTRY.register(bus);
        StrangeItems.REGISTRY.register(bus);

        context.registerConfig(ModConfig.Type.COMMON, StrangeCommonConfig.SPEC);
        context.registerConfig(ModConfig.Type.CLIENT, StrangeClientConfig.SPEC);
    }

    private void tab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(StrangeBlocks.STRANGE_DARK_POT.get());
        }
    }
}
