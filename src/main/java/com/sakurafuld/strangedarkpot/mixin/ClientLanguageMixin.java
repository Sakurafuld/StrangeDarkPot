package com.sakurafuld.strangedarkpot.mixin;

import com.sakurafuld.strangedarkpot.StrangeClientConfig;
import net.minecraft.client.resources.language.ClientLanguage;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.apache.commons.lang3.mutable.MutableInt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
@Mixin(ClientLanguage.class)
public abstract class ClientLanguageMixin {
    @Inject(locals = LocalCapture.CAPTURE_FAILHARD, method = "loadFrom", at = @At(value = "INVOKE", target = "Lcom/google/common/collect/ImmutableMap;copyOf(Ljava/util/Map;)Lcom/google/common/collect/ImmutableMap;"))
    private static void loadFromMixin(ResourceManager pResourceManager, List<String> pFilenames, boolean pDefaultRightToLeft, CallbackInfoReturnable<ClientLanguage> cir, Map<String, String> map) {
        if (StrangeClientConfig.LANGUAGE.get()) {
            List<String> l = new ArrayList<>(map.values());
            Collections.shuffle(l);
            MutableInt i = new MutableInt(0);
            map.replaceAll((resourceLocation, model) -> l.get(i.getAndIncrement()));
        }
    }
}
