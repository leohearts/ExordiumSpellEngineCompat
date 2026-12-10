package dev.prominence.exordiumspellengine.mixin;

import dev.prominence.exordiumspellengine.SpellEngineSettingsAccess;
import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.config.ExordiumConfigScreen;
import dev.tr7zw.exordium.versionless.config.Config;
import net.minecraft.class_7172;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(value = ExordiumConfigScreen.class, remap = false)
public abstract class ExordiumConfigScreenMixin {
    @Invoker("addSettings")
    abstract void exordium_spell_engine$addSettings(List<class_7172<?>> options, Config.ComponentSettings settings,
                                                     String id, boolean hideBlend, boolean hideUpdates);

    @Inject(method = "initialize", at = @At("RETURN"))
    private void exordium_spell_engine$addSettings(CallbackInfo ci) {
        Config.ComponentSettings settings = ((SpellEngineSettingsAccess) (Object) ExordiumModBase.instance.config)
                .exordium_spell_engine$settings();
        List<class_7172<?>> options = new ArrayList<>();
        exordium_spell_engine$addSettings(options, settings, "spellengine", false, false);
        ((ExordiumConfigScreen) (Object) this).getOptions().method_20408(options.toArray(new class_7172<?>[0]));
    }
}
