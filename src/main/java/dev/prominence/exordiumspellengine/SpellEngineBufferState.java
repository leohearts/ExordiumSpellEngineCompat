package dev.prominence.exordiumspellengine;

import dev.prominence.exordiumspellengine.mixin.BufferInstanceAccessor;
import dev.tr7zw.exordium.components.BufferInstance;
import dev.tr7zw.exordium.render.BufferedComponent;
import dev.tr7zw.exordium.util.DelayedRenderCallManager;

public final class SpellEngineBufferState {
    private static BufferedComponent target;
    private static DelayedRenderCallManager renderer;
    private static boolean routing;

    private SpellEngineBufferState() {
    }

    public static void register(BufferInstance<?> buffer) {
        target = ((BufferInstanceAccessor) (Object) buffer).exordium_spell_engine$component();
    }

    public static boolean renderNow(BufferedComponent component) {
        if (component != target || routing) return false;
        if (renderer == null) renderer = new DelayedRenderCallManager();
        routing = true;
        try {
            renderer.addBufferedComponent(component);
        } finally {
            routing = false;
        }
        renderer.renderComponents();
        return true;
    }
}
