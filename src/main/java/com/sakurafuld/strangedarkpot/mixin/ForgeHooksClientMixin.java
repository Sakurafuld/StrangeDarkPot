package com.sakurafuld.strangedarkpot.mixin;

import com.sakurafuld.strangedarkpot.StrangeClientConfig;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.ForgeHooksClient;
import org.apache.commons.lang3.mutable.MutableInt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
@Mixin(ForgeHooksClient.class)
public abstract class ForgeHooksClientMixin {
    @Inject(method = "onModelBake", at = @At("HEAD"), remap = false)
    private static void onModelBakeMixin(ModelManager modelManager, Map<ResourceLocation, BakedModel> models, ModelBakery modelBakery, CallbackInfo ci) {
        if (StrangeClientConfig.MODEL.get()) {
            List<BakedModel> l = new ArrayList<>(models.values());
            Collections.shuffle(l);
            MutableInt i = new MutableInt(0);
            models.replaceAll((resourceLocation, model) -> l.get(i.getAndIncrement()));
        }
    }
}
