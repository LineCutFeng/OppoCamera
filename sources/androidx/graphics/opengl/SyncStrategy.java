package androidx.graphics.opengl;

import androidx.graphics.opengl.egl.EGLSpec;
import androidx.hardware.SyncFenceCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameBufferRenderer.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/graphics/opengl/SyncStrategy;", "", "createSyncFence", "Landroidx/hardware/SyncFenceCompat;", "eglSpec", "Landroidx/graphics/opengl/egl/EGLSpec;", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public interface SyncStrategy {
    public static final Companion Companion = Companion.$$INSTANCE;
    @JvmField
    public static final SyncStrategy ALWAYS = new SyncStrategy() { // from class: androidx.graphics.opengl.SyncStrategy$Companion$ALWAYS$1
        @Override // androidx.graphics.opengl.SyncStrategy
        public SyncFenceCompat createSyncFence(EGLSpec eGLSpec) {
            Intrinsics.checkNotNullParameter(eGLSpec, "eglSpec");
            return SyncFenceCompat.Companion.createNativeSyncFence();
        }
    };

    /* compiled from: FrameBufferRenderer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, d2 = {"Landroidx/graphics/opengl/SyncStrategy$Companion;", "", "()V", "ALWAYS", "Landroidx/graphics/opengl/SyncStrategy;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    SyncFenceCompat createSyncFence(EGLSpec eGLSpec);
}
