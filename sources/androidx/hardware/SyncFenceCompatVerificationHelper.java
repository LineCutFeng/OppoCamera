package androidx.hardware;

import android.hardware.SyncFence;
import android.opengl.EGL14;
import android.opengl.EGL15;
import android.opengl.EGLDisplay;
import android.opengl.EGLSync;
import android.opengl.GLES20;
import androidx.annotation.RequiresApi;
import androidx.opengl.EGLExt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SyncFenceCompat.kt */
@RequiresApi(33)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/hardware/SyncFenceCompatVerificationHelper;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SyncFenceCompatVerificationHelper {
    public static final Companion Companion = new Companion(null);
    private static final long[] mEmptyAttributes = {12344};

    /* compiled from: SyncFenceCompat.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/hardware/SyncFenceCompatVerificationHelper$Companion;", "", "()V", "mEmptyAttributes", "", "createSyncFenceCompatV33", "Landroidx/hardware/SyncFenceCompat;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @RequiresApi(33)
        public final SyncFenceCompat createSyncFenceCompatV33() {
            EGLDisplay eglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
            if (Intrinsics.areEqual(eglGetCurrentDisplay, EGL15.EGL_NO_DISPLAY)) {
                throw new RuntimeException("no EGL display");
            } else if (EGL14.eglGetError() == 12288) {
                EGLSync eglCreateSync = EGL15.eglCreateSync(eglGetCurrentDisplay, EGLExt.EGL_SYNC_NATIVE_FENCE_ANDROID, SyncFenceCompatVerificationHelper.mEmptyAttributes, 0);
                GLES20.glFlush();
                SyncFence eglDupNativeFenceFDANDROID = android.opengl.EGLExt.eglDupNativeFenceFDANDROID(eglGetCurrentDisplay, eglCreateSync);
                Intrinsics.checkNotNullExpressionValue(eglDupNativeFenceFDANDROID, "eglDupNativeFenceFDANDROID(display, eglSync)");
                SyncFenceCompat syncFenceCompat = new SyncFenceCompat(eglDupNativeFenceFDANDROID);
                EGL15.eglDestroySync(eglGetCurrentDisplay, eglCreateSync);
                return syncFenceCompat;
            } else {
                throw new RuntimeException("eglGetPlatformDisplay failed");
            }
        }

        private Companion() {
        }
    }

    private SyncFenceCompatVerificationHelper() {
    }
}
