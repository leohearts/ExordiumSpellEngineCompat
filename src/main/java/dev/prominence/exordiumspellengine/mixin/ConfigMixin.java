package dev.prominence.exordiumspellengine.mixin;

import dev.prominence.exordiumspellengine.SpellEngineSettingsAccess;
import dev.tr7zw.exordium.versionless.config.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Config.class, remap = false)
public abstract class ConfigMixin implements SpellEngineSettingsAccess {
    public Config.ComponentSettings spellEngineSettings;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void exordium_spell_engine$initialize(CallbackInfo ci) {
        this.spellEngineSettings = new Config.ComponentSettings(true, 5);
    }

    @Unique
    @Override
    public Config.ComponentSettings exordium_spell_engine$settings() {
        return this.spellEngineSettings;
    }
}
