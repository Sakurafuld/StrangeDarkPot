package com.sakurafuld.strangedarkpot.content;

import com.sakurafuld.strangedarkpot.StrangeDarkPot;
import com.sakurafuld.strangedarkpot.content.strangedarkpot.StrangeDarkPotBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class StrangeBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTRY
            = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, StrangeDarkPot.ID);

    public static final RegistryObject<BlockEntityType<StrangeDarkPotBlockEntity>> STRANGE_DARK_POT;

    static {
        STRANGE_DARK_POT = REGISTRY.register(StrangeDarkPot.ID, () -> BlockEntityType.Builder.of(StrangeDarkPotBlockEntity::new, StrangeBlocks.STRANGE_DARK_POT.get()).build(null));
    }
}
