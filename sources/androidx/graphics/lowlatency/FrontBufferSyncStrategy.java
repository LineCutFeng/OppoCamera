package androidx.graphics.lowlatency;

import android.opengl.GLES20;
import androidx.graphics.opengl.SyncStrategy;
import androidx.graphics.opengl.egl.EGLSpec;
import androidx.hardware.SyncFenceCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrontBufferSyncStrategy.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/graphics/lowlatency/FrontBufferSyncStrategy;", "Landroidx/graphics/opengl/SyncStrategy;", "usageFlags", "", "(J)V", "visibility", "", "isVisible", "()Z", "setVisible", "(Z)V", "mFrontBufferVisible", "supportsFrontBufferUsage", "createSyncFence", "Landroidx/hardware/SyncFenceCompat;", "eglSpec", "Landroidx/graphics/opengl/egl/EGLSpec;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FrontBufferSyncStrategy implements SyncStrategy {
    private boolean mFrontBufferVisible;
    private final boolean supportsFrontBufferUsage;

    public FrontBufferSyncStrategy(long j) {
        boolean z;
        if ((j & 4294967296L) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.supportsFrontBufferUsage = z;
    }

    @Override // androidx.graphics.opengl.SyncStrategy
    public SyncFenceCompat createSyncFence(EGLSpec eGLSpec) {
        Intrinsics.checkNotNullParameter(eGLSpec, "eglSpec");
        if (!isVisible()) {
            return SyncFenceCompat.Companion.createNativeSyncFence();
        }
        if (this.supportsFrontBufferUsage) {
            GLES20.glFlush();
            return null;
        }
        SyncFenceCompat.Companion.createNativeSyncFence().close();
        return null;
    }

    public final boolean isVisible() {
        return this.mFrontBufferVisible;
    }

    public final void setVisible(boolean z) {
        this.mFrontBufferVisible = z;
    }
}
