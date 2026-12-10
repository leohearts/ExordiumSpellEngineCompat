package dev.prominence.exordiumspellengine.mixin;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.components.BufferComponent;
import dev.tr7zw.exordium.components.BufferInstance;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.spell_engine.client.gui.HudRenderHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HudRenderHelper.class, remap = false)
public abstract class SpellEngineHudMixin {
    @Unique
    private static BufferInstance<Void> exordium_spell_engine$buffer;

    @Inject(method = "render(Lnet/minecraft/class_332;FZ)V", at = @At("HEAD"), cancellable = true)
    private static void exordium_spell_engine$render(class_332 graphics, float tickDelta, boolean mock, CallbackInfo ci) {
        if (mock || !exordium_spell_engine$visible()) return;
        BufferInstance<Void> buffer = exordium_spell_engine$getBuffer();
        if (buffer != null && buffer.renderBuffer(null, graphics)) ci.cancel();
    }

    @Inject(method = "render(Lnet/minecraft/class_332;FZ)V", at = @At("RETURN"))
    private static void exordium_spell_engine$finish(class_332 graphics, float tickDelta, boolean mock, CallbackInfo ci) {
        if (mock || !exordium_spell_engine$visible()) return;
        BufferInstance<Void> buffer = exordium_spell_engine$getBuffer();
        if (buffer != null) buffer.postRender(null, graphics);
    }

    @Unique
    private static boolean exordium_spell_engine$visible() {
        class_310 client = class_310.method_1551();
        return client.field_1724 != null && !client.field_1724.method_7325();
    }

    @Unique
    @SuppressWarnings("unchecked")
    private static BufferInstance<Void> exordium_spell_engine$getBuffer() {
        if (exordium_spell_engine$buffer != null) return exordium_spell_engine$buffer;
        ExordiumModBase exordium = ExordiumModBase.instance;
        if (exordium == null) return null;
        class_2960 id = new class_2960("exordium", "spell_engine");
        BufferInstance<Void> buffer = exordium.getBufferManager().getBufferInstance(id, Void.class);
        if (buffer == null) {
            buffer = (BufferInstance<Void>) exordium.getBufferManager().registerBuffer(id, new BufferComponent<Void>() {
                @Override
                public void captureState(Void ignored) {
                }

                @Override
                public boolean hasChanged(Void ignored) {
                    return true;
                }
            }, () -> ((dev.prominence.exordiumspellengine.SpellEngineSettingsAccess) (Object) exordium.config)
                    .exordium_spell_engine$settings());
        }
        dev.prominence.exordiumspellengine.SpellEngineBufferState.register(buffer);
        exordium_spell_engine$buffer = buffer;
        return buffer;
    }
}
