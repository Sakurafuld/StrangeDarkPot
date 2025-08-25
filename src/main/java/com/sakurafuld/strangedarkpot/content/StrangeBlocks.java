package com.sakurafuld.strangedarkpot.content;

import com.sakurafuld.strangedarkpot.StrangeDarkPot;
import com.sakurafuld.strangedarkpot.content.strangedarkpot.StrangeDarkPotBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class StrangeBlocks {
    public static final DeferredRegister<Block> REGISTRY
            = DeferredRegister.create(ForgeRegistries.BLOCKS, StrangeDarkPot.ID);

    public static final RegistryObject<Block> STRANGE_DARK_POT;

    static {
        STRANGE_DARK_POT = register(StrangeDarkPot.ID, () -> new StrangeDarkPotBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.MAGENTA).strength(4, 0xFFFFFF).requiresCorrectToolForDrops()));
    }

    public static <T extends Block> RegistryObject<T> register(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = REGISTRY.register(name, block);
        StrangeItems.register(name, properties -> new BlockItem(toReturn.get(), properties));
        return toReturn;
    }
}
