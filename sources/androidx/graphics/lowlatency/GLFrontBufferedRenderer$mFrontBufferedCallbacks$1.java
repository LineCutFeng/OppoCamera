package androidx.graphics.lowlatency;

import androidx.graphics.lowlatency.GLFrontBufferedRenderer;
import androidx.graphics.opengl.FrameBuffer;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import androidx.graphics.opengl.egl.EGLManager;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.if8;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GLFrontBufferedRenderer.kt */
@Metadata(d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0016"}, d2 = {"androidx/graphics/lowlatency/GLFrontBufferedRenderer$mFrontBufferedCallbacks$1", "Landroidx/graphics/opengl/GLFrameBufferRenderer$Callback;", "onDrawComplete", "", "targetSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "transaction", "Landroidx/graphics/surface/SurfaceControlCompat$Transaction;", "frameBuffer", "Landroidx/graphics/opengl/FrameBuffer;", "syncFence", "Landroidx/hardware/SyncFenceCompat;", "onDrawFrame", "eglManager", "Landroidx/graphics/opengl/egl/EGLManager;", "width", "", "height", "bufferInfo", "Landroidx/graphics/lowlatency/BufferInfo;", "transform", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGLFrontBufferedRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLFrontBufferedRenderer.kt\nandroidx/graphics/lowlatency/GLFrontBufferedRenderer$mFrontBufferedCallbacks$1\n+ 2 ParamQueue.kt\nandroidx/graphics/lowlatency/ParamQueue\n*L\n1#1,956:1\n63#2,7:957\n*S KotlinDebug\n*F\n+ 1 GLFrontBufferedRenderer.kt\nandroidx/graphics/lowlatency/GLFrontBufferedRenderer$mFrontBufferedCallbacks$1\n*L\n100#1:957,7\n*E\n"})
/* loaded from: classes.dex */
public final class GLFrontBufferedRenderer$mFrontBufferedCallbacks$1 implements GLFrameBufferRenderer.Callback {
    final /* synthetic */ GLFrontBufferedRenderer.Callback<T> $callback;
    final /* synthetic */ GLFrontBufferedRenderer<T> this$0;

    public GLFrontBufferedRenderer$mFrontBufferedCallbacks$1(GLFrontBufferedRenderer<T> gLFrontBufferedRenderer, GLFrontBufferedRenderer.Callback<T> callback) {
        this.this$0 = gLFrontBufferedRenderer;
        this.$callback = callback;
    }

    /* access modifiers changed from: private */
    public static final int onDrawFrame$lambda$0(int i) {
        return Math.max(i - 1, 0);
    }

    @Override // androidx.graphics.opengl.GLFrameBufferRenderer.Callback
    public void onDrawComplete(SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction, FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "targetSurfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
        GLFrontBufferedRenderer.access$getMFrontBufferSyncStrategy$p(this.this$0).setVisible(true);
        GLFrontBufferedRenderer.access$setMFrontLayerBuffer$p(this.this$0, frameBuffer);
        transaction.setLayer(surfaceControlCompat, Integer.MAX_VALUE);
        transaction.setBuffer(surfaceControlCompat, frameBuffer.getHardwareBuffer(), syncFenceCompat, new Function1<SyncFenceCompat, Unit>(this.this$0) { // from class: androidx.graphics.lowlatency.GLFrontBufferedRenderer$mFrontBufferedCallbacks$1$onDrawComplete$1
            final /* synthetic */ GLFrontBufferedRenderer<T> this$0;

            {
                this.this$0 = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SyncFenceCompat syncFenceCompat2) {
                invoke(syncFenceCompat2);
                return Unit.INSTANCE;
            }

            public final void invoke(SyncFenceCompat syncFenceCompat2) {
                Intrinsics.checkNotNullParameter(syncFenceCompat2, "releaseFence");
                SyncFenceCompat syncFenceCompat3 = this.this$0.mFrontBufferReleaseFence;
                if (syncFenceCompat3 != null) {
                    syncFenceCompat3.close();
                }
                ((GLFrontBufferedRenderer) this.this$0).mFrontBufferReleaseFence = syncFenceCompat2;
            }
        });
        this.$callback.onFrontBufferedLayerRenderComplete(surfaceControlCompat, transaction);
    }

    @Override // androidx.graphics.opengl.GLFrameBufferRenderer.Callback
    public void onDrawFrame(EGLManager eGLManager, int i, int i2, BufferInfo bufferInfo, float[] fArr) {
        GLFrameBufferRenderer access$getMFrontBufferedRenderer$p;
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
        Intrinsics.checkNotNullParameter(bufferInfo, "bufferInfo");
        Intrinsics.checkNotNullParameter(fArr, "transform");
        if (GLFrontBufferedRenderer.access$getMPendingClear$p(this.this$0).compareAndSet(true, false)) {
            GLFrontBufferedRenderer.access$waitForFrontBufferFence(this.this$0);
            GLFrontBufferedRenderer.access$clearContents(this.this$0, i, i2);
        }
        int updateAndGet = GLFrontBufferedRenderer.access$getMPendingRenderCount$p(this.this$0).updateAndGet(new if8());
        ParamQueue access$getMActiveSegment$p = GLFrontBufferedRenderer.access$getMActiveSegment$p(this.this$0);
        GLFrontBufferedRenderer.Callback<T> callback = this.$callback;
        ReentrantLock reentrantLock = access$getMActiveSegment$p.mLock;
        reentrantLock.lock();
        try {
            if (access$getMActiveSegment$p.mIndex < access$getMActiveSegment$p.mParams.size()) {
                ArrayList arrayList = access$getMActiveSegment$p.mParams;
                int i3 = access$getMActiveSegment$p.mIndex;
                access$getMActiveSegment$p.mIndex = i3 + 1;
                callback.onDrawFrontBufferedLayer(eGLManager, i, i2, bufferInfo, fArr, arrayList.get(i3));
            }
            Unit unit = Unit.INSTANCE;
            if (updateAndGet > 0 && (access$getMFrontBufferedRenderer$p = GLFrontBufferedRenderer.access$getMFrontBufferedRenderer$p(this.this$0)) != null) {
                access$getMFrontBufferedRenderer$p.render();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
