package dev.prominence.exordiumspellengine.mixin;

import dev.prominence.exordiumspellengine.SpellEngineBufferState;
import dev.tr7zw.exordium.render.BufferedComponent;
import dev.tr7zw.exordium.util.DelayedRenderCallManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = DelayedRenderCallManager.class, remap = false)
public abstract class DelayedRenderCallManagerMixin {
    @Inject(method = "addBufferedComponent", at = @At("HEAD"), cancellable = true)
    private void exordium_spell_engine$renderSeparately(BufferedComponent component, CallbackInfo ci) {
        if (SpellEngineBufferState.renderNow(component)) ci.cancel();
    }
}
