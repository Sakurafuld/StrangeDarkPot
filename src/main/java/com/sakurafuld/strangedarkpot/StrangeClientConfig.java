package com.sakurafuld.strangedarkpot;

import net.minecraftforge.common.ForgeConfigSpec;

public class StrangeClientConfig {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue MODEL;
    public static final ForgeConfigSpec.BooleanValue LANGUAGE;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        MODEL = builder
                .comment("Default: false")
                .define("Make models strange", false);
        LANGUAGE = builder
                .comment("Default: false")
                .define("Make lang strange", false);

        SPEC = builder.build();
    }
}
