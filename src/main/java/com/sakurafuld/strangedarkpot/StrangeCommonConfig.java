package com.sakurafuld.strangedarkpot;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public class StrangeCommonConfig {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.IntValue REQUIRED;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ITEM_BLACKLIST;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ITEM_TAB_BLACKLIST;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ENTITY_BLACKLIST;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        REQUIRED = builder
                .comment("Default: 530000")
                .defineInRange("Required energy", 530000, 0, Integer.MAX_VALUE);
        ITEM_BLACKLIST = builder
                .comment("Default: [  ]")
                .defineList("Item blacklist", List.of(), object -> object instanceof String string && ResourceLocation.isValidResourceLocation(string));
        ITEM_TAB_BLACKLIST = builder
                .comment("Default: [ ae2:facades, enderio:blocks ]")
                .defineList("Item tab blacklist", List.of("ae2:facades", "enderio:blocks"), object -> object instanceof String string && ResourceLocation.isValidResourceLocation(string));
        ENTITY_BLACKLIST = builder
                .comment("Default: [  ]")
                .defineList("Entity blacklist", List.of(), object -> object instanceof String string && ResourceLocation.isValidResourceLocation(string));

        SPEC = builder.build();
    }
}
