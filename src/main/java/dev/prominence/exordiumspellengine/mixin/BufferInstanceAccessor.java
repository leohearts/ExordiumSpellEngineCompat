package dev.prominence.exordiumspellengine.mixin;

import dev.tr7zw.exordium.components.BufferInstance;
import dev.tr7zw.exordium.render.BufferedComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = BufferInstance.class, remap = false)
public interface BufferInstanceAccessor {
    @Accessor("buffer")
    BufferedComponent exordium_spell_engine$component();
}
