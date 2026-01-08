package androidx.graphics.lowlatency;

import android.opengl.GLES20;
import androidx.graphics.lowlatency.GLFrontBufferedRenderer;
import androidx.graphics.opengl.FrameBuffer;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import androidx.graphics.opengl.egl.EGLManager;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.jf8;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GLFrontBufferedRenderer.kt */
@Metadata(d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J*\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J0\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¨\u0006\u0018"}, d2 = {"androidx/graphics/lowlatency/GLFrontBufferedRenderer$mMultiBufferedRenderCallbacks$1", "Landroidx/graphics/opengl/GLFrameBufferRenderer$Callback;", "onBufferReleased", "", "frameBuffer", "Landroidx/graphics/opengl/FrameBuffer;", "releaseFence", "Landroidx/hardware/SyncFenceCompat;", "onDrawComplete", "targetSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "transaction", "Landroidx/graphics/surface/SurfaceControlCompat$Transaction;", "syncFence", "onDrawFrame", "eglManager", "Landroidx/graphics/opengl/egl/EGLManager;", "width", "", "height", "bufferInfo", "Landroidx/graphics/lowlatency/BufferInfo;", "transform", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GLFrontBufferedRenderer$mMultiBufferedRenderCallbacks$1 implements GLFrameBufferRenderer.Callback {
    final /* synthetic */ GLFrontBufferedRenderer.Callback<T> $callback;
    final /* synthetic */ GLFrontBufferedRenderer<T> this$0;

    public GLFrontBufferedRenderer$mMultiBufferedRenderCallbacks$1(GLFrontBufferedRenderer.Callback<T> callback, GLFrontBufferedRenderer<T> gLFrontBufferedRenderer) {
        this.$callback = callback;
        this.this$0 = gLFrontBufferedRenderer;
    }

    /* access modifiers changed from: private */
    public static final int onBufferReleased$lambda$2(int i) {
        return Math.max(i - 1, 0);
    }

    @Override // androidx.graphics.opengl.GLFrameBufferRenderer.Callback
    public void onBufferReleased(FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat) {
        GLFrameBufferRenderer access$getMFrontBufferedRenderer$p;
        Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
        if (this.this$0.isValid()) {
            GLFrontBufferedRenderer.access$getMPendingClear$p(this.this$0).set(true);
            if (GLFrontBufferedRenderer.access$getMCommitCount$p(this.this$0).updateAndGet(new jf8()) != 0) {
                GLFrontBufferedRenderer.access$commitInternal(this.this$0);
            } else if (GLFrontBufferedRenderer.access$getMPendingRenderCount$p(this.this$0).get() > 0 && (access$getMFrontBufferedRenderer$p = GLFrontBufferedRenderer.access$getMFrontBufferedRenderer$p(this.this$0)) != null) {
                access$getMFrontBufferedRenderer$p.render();
            }
            if (!GLFrontBufferedRenderer.access$getMFrontBufferSyncStrategy$p(this.this$0).isVisible()) {
                GLFrontBufferedRenderer.access$getMClearFrontBufferRunnable$p(this.this$0).run();
            }
        }
    }

    @Override // androidx.graphics.opengl.GLFrameBufferRenderer.Callback
    public void onDrawComplete(SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction, FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "targetSurfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
        GLFrontBufferedRenderer.access$getMFrontBufferSyncStrategy$p(this.this$0).setVisible(false);
        GLFrontBufferedRenderer<T> gLFrontBufferedRenderer = this.this$0;
        GLFrontBufferedRenderer.Callback<T> callback = this.$callback;
        SurfaceControlCompat access$getMFrontBufferedLayerSurfaceControl$p = GLFrontBufferedRenderer.access$getMFrontBufferedLayerSurfaceControl$p(gLFrontBufferedRenderer);
        if (access$getMFrontBufferedLayerSurfaceControl$p != null) {
            transaction.setVisibility(access$getMFrontBufferedLayerSurfaceControl$p, false);
            SurfaceControlCompat.Transaction.setBuffer$default(transaction, access$getMFrontBufferedLayerSurfaceControl$p, null, null, null, 12, null);
            callback.onMultiBufferedLayerRenderComplete(access$getMFrontBufferedLayerSurfaceControl$p, surfaceControlCompat, transaction);
        }
    }

    @Override // androidx.graphics.opengl.GLFrameBufferRenderer.Callback
    public void onDrawFrame(EGLManager eGLManager, int i, int i2, BufferInfo bufferInfo, float[] fArr) {
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
        Intrinsics.checkNotNullParameter(bufferInfo, "bufferInfo");
        Intrinsics.checkNotNullParameter(fArr, "transform");
        GLES20.glViewport(0, 0, bufferInfo.getWidth(), bufferInfo.getHeight());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLFrontBufferedRenderer.Callback<T> callback = this.$callback;
        List list = (Collection) GLFrontBufferedRenderer.access$getMSegments$p(this.this$0).poll();
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        callback.onDrawMultiBufferedLayer(eGLManager, i, i2, bufferInfo, fArr, list);
    }
}
