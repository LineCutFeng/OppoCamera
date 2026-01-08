package androidx.graphics.opengl;

import android.annotation.SuppressLint;
import android.opengl.EGLConfig;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import androidx.graphics.opengl.GLRenderer;
import androidx.graphics.opengl.egl.EGLManager;
import androidx.graphics.opengl.egl.EGLSpec;
import androidx.hardware.SyncFenceCompat;
import androidx.opengl.EGLExt;
import androidx.opengl.EGLSyncKHR;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FrameBufferRenderer.kt */
@RequiresApi(26)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J2\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\f\u0010\u0019\u001a\u00020\u001a*\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/graphics/opengl/FrameBufferRenderer;", "Landroidx/graphics/opengl/GLRenderer$RenderCallback;", "frameBufferRendererCallbacks", "Landroidx/graphics/opengl/FrameBufferRenderer$RenderCallback;", "syncStrategy", "Landroidx/graphics/opengl/SyncStrategy;", "(Landroidx/graphics/opengl/FrameBufferRenderer$RenderCallback;Landroidx/graphics/opengl/SyncStrategy;)V", "mClear", "Ljava/util/concurrent/atomic/AtomicBoolean;", IndexProtocol.METHOD_CLEAR, "", "onDrawFrame", "eglManager", "Landroidx/graphics/opengl/egl/EGLManager;", "onSurfaceCreated", "Landroid/opengl/EGLSurface;", "spec", "Landroidx/graphics/opengl/egl/EGLSpec;", "config", "Landroid/opengl/EGLConfig;", "surface", "Landroid/view/Surface;", "width", "", "height", "supportsNativeAndroidFence", "", "Companion", "RenderCallback", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameBufferRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameBufferRenderer.kt\nandroidx/graphics/opengl/FrameBufferRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n1#2:230\n*E\n"})
/* loaded from: classes.dex */
public final class FrameBufferRenderer implements GLRenderer.RenderCallback {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "FrameBufferRenderer";
    private final RenderCallback frameBufferRendererCallbacks;
    private final AtomicBoolean mClear;
    private final SyncStrategy syncStrategy;

    /* compiled from: FrameBufferRenderer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/graphics/opengl/FrameBufferRenderer$Companion;", "", "()V", "TAG", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: FrameBufferRenderer.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/graphics/opengl/FrameBufferRenderer$RenderCallback;", "", "obtainFrameBuffer", "Landroidx/graphics/opengl/FrameBuffer;", "egl", "Landroidx/graphics/opengl/egl/EGLSpec;", "onDraw", "", "eglManager", "Landroidx/graphics/opengl/egl/EGLManager;", "onDrawComplete", "frameBuffer", "syncFenceCompat", "Landroidx/hardware/SyncFenceCompat;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface RenderCallback {
        @SuppressLint({"CallbackMethodName"})
        FrameBuffer obtainFrameBuffer(EGLSpec eGLSpec);

        void onDraw(EGLManager eGLManager);

        void onDrawComplete(FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat);
    }

    public FrameBufferRenderer(RenderCallback renderCallback, @SuppressLint({"ListenerLast"}) SyncStrategy syncStrategy) {
        Intrinsics.checkNotNullParameter(renderCallback, "frameBufferRendererCallbacks");
        Intrinsics.checkNotNullParameter(syncStrategy, "syncStrategy");
        this.frameBufferRendererCallbacks = renderCallback;
        this.syncStrategy = syncStrategy;
        this.mClear = new AtomicBoolean(false);
    }

    private final boolean supportsNativeAndroidFence(EGLManager eGLManager) {
        if (!eGLManager.isExtensionSupported(EGLExt.EGL_KHR_FENCE_SYNC) || !eGLManager.isExtensionSupported(EGLExt.EGL_ANDROID_NATIVE_FENCE_SYNC)) {
            return false;
        }
        return true;
    }

    public final void clear() {
        this.mClear.set(true);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x0039 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: androidx.hardware.SyncFenceCompat */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // androidx.graphics.opengl.GLRenderer.RenderCallback
    public void onDrawFrame(EGLManager eGLManager) {
        FrameBuffer frameBuffer;
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
        EGLSpec eGLSpec = eGLManager.getEGLSpec();
        try {
            Result.Companion companion = Result.Companion;
            frameBuffer = Result.m99constructorimpl(this.frameBufferRendererCallbacks.obtainFrameBuffer(eGLSpec));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            frameBuffer = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(frameBuffer);
        if (r4 != null) {
            Log.e(TAG, "[onDrawFrame] error", r4);
        }
        SyncFenceCompat r42 = Result.m102exceptionOrNullimpl(frameBuffer);
        if (r42 == 0) {
            try {
                frameBuffer = frameBuffer;
                r42 = 0;
                r4 = null;
                r4 = null;
                r4 = null;
                r4 = null;
                SyncFenceCompat syncFenceCompat = null;
                try {
                    frameBuffer.makeCurrent();
                    if (this.mClear.getAndSet(false)) {
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                        GLES20.glClear(16384);
                    } else {
                        this.frameBufferRendererCallbacks.onDraw(eGLManager);
                    }
                    if (supportsNativeAndroidFence(eGLManager)) {
                        syncFenceCompat = this.syncStrategy.createSyncFence(eGLSpec);
                    } else if (eGLManager.isExtensionSupported(EGLExt.EGL_KHR_FENCE_SYNC)) {
                        EGLSyncKHR eglCreateSyncKHR = eGLSpec.eglCreateSyncKHR(EGLExt.EGL_SYNC_FENCE_KHR, null);
                        if (eglCreateSyncKHR != null) {
                            GLES20.glFlush();
                            int eglClientWaitSyncKHR = eGLSpec.eglClientWaitSyncKHR(eglCreateSyncKHR, 1, -1);
                            if (eglClientWaitSyncKHR != 12534) {
                                Log.w(TAG, "warning waiting on sync object: " + eglClientWaitSyncKHR);
                            }
                        } else {
                            Log.w(TAG, "Unable to create EGLSync");
                            GLES20.glFinish();
                        }
                    } else {
                        Log.w(TAG, "Device does not support creation of any fences");
                        GLES20.glFinish();
                    }
                } catch (Exception e) {
                    Log.w(TAG, "Error attempting to render to frame buffer: " + e.getMessage());
                }
            } finally {
                this.frameBufferRendererCallbacks.onDrawComplete(frameBuffer, r42);
            }
        }
    }

    @Override // androidx.graphics.opengl.GLRenderer.RenderCallback
    public EGLSurface onSurfaceCreated(EGLSpec eGLSpec, EGLConfig eGLConfig, Surface surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(eGLSpec, "spec");
        Intrinsics.checkNotNullParameter(eGLConfig, "config");
        Intrinsics.checkNotNullParameter(surface, "surface");
        return null;
    }

    public /* synthetic */ FrameBufferRenderer(RenderCallback renderCallback, SyncStrategy syncStrategy, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(renderCallback, (i & 2) != 0 ? SyncStrategy.ALWAYS : syncStrategy);
    }
}
