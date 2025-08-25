package com.sakurafuld.strangedarkpot.content;

import com.sakurafuld.strangedarkpot.StrangeDarkPot;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Function;

public class StrangeItems {
    public static final DeferredRegister<Item> REGISTRY
            = DeferredRegister.create(ForgeRegistries.ITEMS, StrangeDarkPot.ID);

    public static RegistryObject<Item> register(String name, Function<Item.Properties, ? extends Item> func) {
        return REGISTRY.register(name, () -> func.apply(new Item.Properties()));
    }
}
