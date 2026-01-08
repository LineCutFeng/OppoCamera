package androidx.graphics.lowlatency;

import android.opengl.GLES20;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.graphics.lowlatency.FrontBufferUtils;
import androidx.graphics.lowlatency.GLFrontBufferedRenderer;
import androidx.graphics.opengl.FrameBuffer;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import androidx.graphics.opengl.GLRenderer;
import androidx.graphics.opengl.egl.EGLManager;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.df8;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.ff8;
import com.oplus.aiunit.vision.gf8;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GLFrontBufferedRenderer.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012*\u0004\u0016\u001d,6\b\u0007\u0018\u0000 X*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002WXB3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0006\u0010;\u001a\u00020<J\u0006\u0010=\u001a\u00020<J\u0018\u0010>\u001a\u00020<2\u0006\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020\nH\u0002J\b\u0010A\u001a\u00020<H\u0002J\u0006\u0010B\u001a\u00020<J\b\u0010C\u001a\u00020<H\u0002J'\u0010D\u001a\u00020<2\u0006\u0010E\u001a\u00020(2\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010GH\u0000¢\u0006\u0002\bHJ\u000e\u0010I\u001a\u00020<2\u0006\u0010J\u001a\u00020\u0011J\u0006\u0010K\u001a\u00020(J\"\u0010L\u001a\u00020<2\u0006\u0010E\u001a\u00020(2\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010GH\u0007J\u0013\u0010M\u001a\u00020<2\u0006\u0010N\u001a\u00028\u0000¢\u0006\u0002\u0010OJ\u0014\u0010P\u001a\u00020<2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u000004J%\u0010R\u001a\u00020<2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020\nH\u0000¢\u0006\u0002\bUJ\b\u0010V\u001a\u00020<H\u0002R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016X\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dX\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000,X\u0004¢\u0006\u0004\n\u0002\u0010-R\u0010\u0010.\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000403X\u0004¢\u0006\u0002\n\u0000R\u0016\u00105\u001a\b\u0012\u0004\u0012\u00028\u000006X\u0004¢\u0006\u0004\n\u0002\u00107R\u0010\u00108\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000¨\u0006Y"}, d2 = {"Landroidx/graphics/lowlatency/GLFrontBufferedRenderer;", ExifInterface.GPS_DIRECTION_TRUE, "", "surfaceView", "Landroid/view/SurfaceView;", Constants.METHOD_CALLBACK, "Landroidx/graphics/lowlatency/GLFrontBufferedRenderer$Callback;", "glRenderer", "Landroidx/graphics/opengl/GLRenderer;", "bufferFormat", "", "(Landroid/view/SurfaceView;Landroidx/graphics/lowlatency/GLFrontBufferedRenderer$Callback;Landroidx/graphics/opengl/GLRenderer;I)V", "getBufferFormat", "()I", "mActiveSegment", "Landroidx/graphics/lowlatency/ParamQueue;", "mCancelRunnable", "Ljava/lang/Runnable;", "mClearFrontBufferRunnable", "mCommitCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "mContextCallbacks", "androidx/graphics/lowlatency/GLFrontBufferedRenderer$mContextCallbacks$1", "Landroidx/graphics/lowlatency/GLFrontBufferedRenderer$mContextCallbacks$1;", "mFrontBufferReleaseFence", "Landroidx/hardware/SyncFenceCompat;", "mFrontBufferSyncStrategy", "Landroidx/graphics/lowlatency/FrontBufferSyncStrategy;", "mFrontBufferedCallbacks", "androidx/graphics/lowlatency/GLFrontBufferedRenderer$mFrontBufferedCallbacks$1", "Landroidx/graphics/lowlatency/GLFrontBufferedRenderer$mFrontBufferedCallbacks$1;", "mFrontBufferedLayerSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "mFrontBufferedRenderer", "Landroidx/graphics/opengl/GLFrameBufferRenderer;", "mFrontLayerBuffer", "Landroidx/graphics/opengl/FrameBuffer;", "mGLRenderer", "mHeight", "mIsManagingGLRenderer", "", "mIsReleased", "mMultiBufferedLayerSurfaceControl", "mMultiBufferedRenderCallbacks", "androidx/graphics/lowlatency/GLFrontBufferedRenderer$mMultiBufferedRenderCallbacks$1", "Landroidx/graphics/lowlatency/GLFrontBufferedRenderer$mMultiBufferedRenderCallbacks$1;", "mMultiBufferedRenderer", "mPendingClear", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mPendingRenderCount", "mSegments", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "", "mSurfaceCallbacks", "androidx/graphics/lowlatency/GLFrontBufferedRenderer$mSurfaceCallbacks$1", "Landroidx/graphics/lowlatency/GLFrontBufferedRenderer$mSurfaceCallbacks$1;", "mSurfaceView", "mTransform", "mWidth", TrackHelper.KEY_CANCEL, "", IndexProtocol.METHOD_CLEAR, "clearContents", "viewportWidth", "viewportHeight", "clearParamQueues", "commit", "commitInternal", "detachTargets", "cancelPending", "onReleaseComplete", "Lkotlin/Function0;", "detachTargets$graphics_core_release", "execute", "runnable", "isValid", "release", "renderFrontBufferedLayer", "param", "(Ljava/lang/Object;)V", "renderMultiBufferedLayer", "params", IndexProtocol.METHOD_UPDATE, "width", "height", "update$graphics_core_release", "waitForFrontBufferFence", "Callback", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RequiresApi(29)
@SourceDebugExtension({"SMAP\nGLFrontBufferedRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLFrontBufferedRenderer.kt\nandroidx/graphics/lowlatency/GLFrontBufferedRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,956:1\n1#2:957\n*E\n"})
/* loaded from: classes.dex */
public final class GLFrontBufferedRenderer<T> {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "GLFrontBufferedRenderer";
    private final int bufferFormat;
    private final ParamQueue<T> mActiveSegment;
    private final Runnable mCancelRunnable;
    private final Runnable mClearFrontBufferRunnable;
    private final AtomicInteger mCommitCount;
    private final GLFrontBufferedRenderer$mContextCallbacks$1 mContextCallbacks;
    private volatile SyncFenceCompat mFrontBufferReleaseFence;
    private final FrontBufferSyncStrategy mFrontBufferSyncStrategy;
    private final GLFrontBufferedRenderer$mFrontBufferedCallbacks$1 mFrontBufferedCallbacks;
    private SurfaceControlCompat mFrontBufferedLayerSurfaceControl;
    private GLFrameBufferRenderer mFrontBufferedRenderer;
    private FrameBuffer mFrontLayerBuffer;
    private final GLRenderer mGLRenderer;
    private int mHeight;
    private final boolean mIsManagingGLRenderer;
    private boolean mIsReleased;
    private SurfaceControlCompat mMultiBufferedLayerSurfaceControl;
    private final GLFrontBufferedRenderer$mMultiBufferedRenderCallbacks$1 mMultiBufferedRenderCallbacks;
    private GLFrameBufferRenderer mMultiBufferedRenderer;
    private final AtomicBoolean mPendingClear;
    private final AtomicInteger mPendingRenderCount;
    private final ConcurrentLinkedQueue<Collection<T>> mSegments;
    private final GLFrontBufferedRenderer$mSurfaceCallbacks$1 mSurfaceCallbacks;
    private SurfaceView mSurfaceView;
    private int mTransform;
    private int mWidth;

    /* compiled from: GLFrontBufferedRenderer.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J=\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0001H'¢\u0006\u0002\u0010\u000fJ>\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H'J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0017J \u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0017ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Landroidx/graphics/lowlatency/GLFrontBufferedRenderer$Callback;", ExifInterface.GPS_DIRECTION_TRUE, "", "onDrawFrontBufferedLayer", "", "eglManager", "Landroidx/graphics/opengl/egl/EGLManager;", "width", "", "height", "bufferInfo", "Landroidx/graphics/lowlatency/BufferInfo;", "transform", "", "param", "(Landroidx/graphics/opengl/egl/EGLManager;IILandroidx/graphics/lowlatency/BufferInfo;[FLjava/lang/Object;)V", "onDrawMultiBufferedLayer", "params", "", "onFrontBufferedLayerRenderComplete", "frontBufferedLayerSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "transaction", "Landroidx/graphics/surface/SurfaceControlCompat$Transaction;", "onMultiBufferedLayerRenderComplete", "multiBufferedLayerSurfaceControl", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface Callback<T> {

        /* compiled from: GLFrontBufferedRenderer.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class DefaultImpls {
            @WorkerThread
            @Deprecated
            public static <T> void onFrontBufferedLayerRenderComplete(Callback<T> callback, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction) {
                Intrinsics.checkNotNullParameter(surfaceControlCompat, "frontBufferedLayerSurfaceControl");
                Intrinsics.checkNotNullParameter(transaction, "transaction");
                Callback.super.onFrontBufferedLayerRenderComplete(surfaceControlCompat, transaction);
            }

            @WorkerThread
            @Deprecated
            public static <T> void onMultiBufferedLayerRenderComplete(Callback<T> callback, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat surfaceControlCompat2, SurfaceControlCompat.Transaction transaction) {
                Intrinsics.checkNotNullParameter(surfaceControlCompat, "frontBufferedLayerSurfaceControl");
                Intrinsics.checkNotNullParameter(surfaceControlCompat2, "multiBufferedLayerSurfaceControl");
                Intrinsics.checkNotNullParameter(transaction, "transaction");
                Callback.super.onMultiBufferedLayerRenderComplete(surfaceControlCompat, surfaceControlCompat2, transaction);
            }
        }

        @WorkerThread
        void onDrawFrontBufferedLayer(EGLManager eGLManager, int i, int i2, BufferInfo bufferInfo, float[] fArr, T t);

        @WorkerThread
        void onDrawMultiBufferedLayer(EGLManager eGLManager, int i, int i2, BufferInfo bufferInfo, float[] fArr, Collection<? extends T> collection);

        @WorkerThread
        default void onFrontBufferedLayerRenderComplete(SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction) {
            Intrinsics.checkNotNullParameter(surfaceControlCompat, "frontBufferedLayerSurfaceControl");
            Intrinsics.checkNotNullParameter(transaction, "transaction");
        }

        @WorkerThread
        default void onMultiBufferedLayerRenderComplete(SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat surfaceControlCompat2, SurfaceControlCompat.Transaction transaction) {
            Intrinsics.checkNotNullParameter(surfaceControlCompat, "frontBufferedLayerSurfaceControl");
            Intrinsics.checkNotNullParameter(surfaceControlCompat2, "multiBufferedLayerSurfaceControl");
            Intrinsics.checkNotNullParameter(transaction, "transaction");
        }
    }

    /* compiled from: GLFrontBufferedRenderer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/graphics/lowlatency/GLFrontBufferedRenderer$Companion;", "", "()V", "TAG", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GLFrontBufferedRenderer(SurfaceView surfaceView, Callback<T> callback) {
        this(surfaceView, callback, null, 0, 12, null);
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
    }

    /* access modifiers changed from: private */
    public final void clearContents(int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glFlush();
    }

    private final void clearParamQueues() {
        this.mActiveSegment.clear();
        this.mCommitCount.set(0);
        this.mSegments.clear();
        this.mPendingRenderCount.set(0);
    }

    /* access modifiers changed from: private */
    public final void commitInternal() {
        List list;
        if (isValid()) {
            this.mPendingRenderCount.set(0);
            ConcurrentLinkedQueue<Collection<T>> concurrentLinkedQueue = this.mSegments;
            if (this.mActiveSegment.isEmpty()) {
                list = CollectionsKt.emptyList();
            } else {
                list = this.mActiveSegment.release();
            }
            concurrentLinkedQueue.add(list);
            GLFrameBufferRenderer gLFrameBufferRenderer = this.mMultiBufferedRenderer;
            if (gLFrameBufferRenderer != null) {
                gLFrameBufferRenderer.render();
                return;
            }
            return;
        }
        Log.w(TAG, "Attempt to render to the multi buffered layer when GLFrontBufferedRenderer has been released");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.GLFrontBufferedRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void detachTargets$graphics_core_release$default(GLFrontBufferedRenderer gLFrontBufferedRenderer, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        gLFrontBufferedRenderer.detachTargets$graphics_core_release(z, function0);
    }

    /* access modifiers changed from: private */
    public static final void detachTargets$lambda$11(GLFrontBufferedRenderer gLFrontBufferedRenderer, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat surfaceControlCompat2, Function0 function0) {
        Intrinsics.checkNotNullParameter(gLFrontBufferedRenderer, "this$0");
        gLFrontBufferedRenderer.clearParamQueues();
        if (surfaceControlCompat != null && surfaceControlCompat.isValid() && surfaceControlCompat2 != null && surfaceControlCompat2.isValid()) {
            new SurfaceControlCompat.Transaction().reparent(surfaceControlCompat, (SurfaceControlCompat) null).reparent(surfaceControlCompat2, (SurfaceControlCompat) null).commit();
            surfaceControlCompat.release();
            surfaceControlCompat2.release();
        }
        SyncFenceCompat syncFenceCompat = gLFrontBufferedRenderer.mFrontBufferReleaseFence;
        if (syncFenceCompat != null) {
            syncFenceCompat.awaitForever();
            syncFenceCompat.close();
            gLFrontBufferedRenderer.mFrontBufferReleaseFence = null;
        }
        FrameBuffer frameBuffer = gLFrontBufferedRenderer.mFrontLayerBuffer;
        if (frameBuffer != null) {
            frameBuffer.close();
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final int detachTargets$lambda$8(int i) {
        return Math.max(i - 1, 0);
    }

    /* access modifiers changed from: private */
    public static final int detachTargets$lambda$9(int i) {
        return Math.max(i - 1, 0);
    }

    /* access modifiers changed from: private */
    public static final void mCancelRunnable$lambda$5(GLFrontBufferedRenderer gLFrontBufferedRenderer) {
        Intrinsics.checkNotNullParameter(gLFrontBufferedRenderer, "this$0");
        gLFrontBufferedRenderer.mPendingClear.set(true);
        gLFrontBufferedRenderer.mFrontBufferSyncStrategy.setVisible(false);
        SurfaceControlCompat surfaceControlCompat = gLFrontBufferedRenderer.mFrontBufferedLayerSurfaceControl;
        if (surfaceControlCompat != null) {
            new SurfaceControlCompat.Transaction().setVisibility(surfaceControlCompat, false).commit();
        }
    }

    /* access modifiers changed from: private */
    public static final void mClearFrontBufferRunnable$lambda$3(GLFrontBufferedRenderer gLFrontBufferedRenderer) {
        Intrinsics.checkNotNullParameter(gLFrontBufferedRenderer, "this$0");
        FrameBuffer frameBuffer = gLFrontBufferedRenderer.mFrontLayerBuffer;
        if (frameBuffer != null && gLFrontBufferedRenderer.mPendingClear.compareAndSet(true, false) && !frameBuffer.isClosed()) {
            frameBuffer.makeCurrent();
            gLFrontBufferedRenderer.waitForFrontBufferFence();
            gLFrontBufferedRenderer.clearContents(frameBuffer.getHardwareBuffer().getWidth(), frameBuffer.getHardwareBuffer().getHeight());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.GLFrontBufferedRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void release$default(GLFrontBufferedRenderer gLFrontBufferedRenderer, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        gLFrontBufferedRenderer.release(z, function0);
    }

    /* access modifiers changed from: private */
    public final void waitForFrontBufferFence() {
        SyncFenceCompat syncFenceCompat = this.mFrontBufferReleaseFence;
        if (syncFenceCompat != null) {
            syncFenceCompat.awaitForever();
            this.mFrontBufferReleaseFence = null;
        }
    }

    public final void cancel() {
        if (isValid()) {
            this.mActiveSegment.clear();
            this.mPendingRenderCount.set(0);
            this.mGLRenderer.execute(this.mCancelRunnable);
            return;
        }
        Log.w(TAG, "Attempt to cancel rendering to front buffer after GLFrontBufferedRenderer has been released");
    }

    public final void clear() {
        clearParamQueues();
        this.mPendingClear.set(true);
        GLFrameBufferRenderer gLFrameBufferRenderer = this.mMultiBufferedRenderer;
        if (gLFrameBufferRenderer != null) {
            gLFrameBufferRenderer.render();
        }
    }

    public final void commit() {
        if (this.mCommitCount.getAndIncrement() == 0) {
            commitInternal();
        }
    }

    public final void detachTargets$graphics_core_release(boolean z, Function0<Unit> function0) {
        if (!z) {
            while (this.mCommitCount.updateAndGet(new ff8()) > 0) {
                commitInternal();
            }
            while (this.mPendingRenderCount.getAndUpdate(new gf8()) > 0) {
                GLFrameBufferRenderer gLFrameBufferRenderer = this.mFrontBufferedRenderer;
                if (gLFrameBufferRenderer != null) {
                    gLFrameBufferRenderer.render();
                }
            }
        }
        GLFrameBufferRenderer gLFrameBufferRenderer2 = this.mMultiBufferedRenderer;
        if (gLFrameBufferRenderer2 != null) {
            GLFrameBufferRenderer.release$default(gLFrameBufferRenderer2, z, null, 2, null);
        }
        GLFrameBufferRenderer gLFrameBufferRenderer3 = this.mFrontBufferedRenderer;
        if (gLFrameBufferRenderer3 != null) {
            GLFrameBufferRenderer.release$default(gLFrameBufferRenderer3, z, null, 2, null);
        }
        this.mGLRenderer.execute(new Runnable(this.mFrontBufferedLayerSurfaceControl, this.mMultiBufferedLayerSurfaceControl, function0) { // from class: com.oplus.aiunit.vision.hf8
            public final /* synthetic */ SurfaceControlCompat b;
            public final /* synthetic */ SurfaceControlCompat c;
            public final /* synthetic */ Function0 d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                GLFrontBufferedRenderer.a(GLFrontBufferedRenderer.this, this.b, this.c, this.d);
            }
        });
        this.mMultiBufferedRenderer = null;
        this.mFrontBufferedRenderer = null;
        this.mFrontBufferedLayerSurfaceControl = null;
        this.mMultiBufferedLayerSurfaceControl = null;
        this.mWidth = -1;
        this.mHeight = -1;
    }

    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (isValid()) {
            this.mGLRenderer.execute(runnable);
        } else {
            Log.w(TAG, "Attempt to execute runnable after GLFrontBufferedRenderer has been released");
        }
    }

    public final int getBufferFormat() {
        return this.bufferFormat;
    }

    public final boolean isValid() {
        return !this.mIsReleased;
    }

    @JvmOverloads
    public final void release(boolean z) {
        release$default(this, z, null, 2, null);
    }

    public final void renderFrontBufferedLayer(T t) {
        if (isValid()) {
            this.mActiveSegment.add(t);
            if (this.mCommitCount.get() == 0) {
                GLFrameBufferRenderer gLFrameBufferRenderer = this.mFrontBufferedRenderer;
                if (gLFrameBufferRenderer != null) {
                    gLFrameBufferRenderer.render();
                    return;
                }
                return;
            }
            this.mPendingRenderCount.incrementAndGet();
            return;
        }
        Log.w(TAG, "Attempt to render to front buffered layer when GLFrontBufferedRenderer has been released");
    }

    public final void renderMultiBufferedLayer(Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "params");
        if (isValid()) {
            this.mSegments.add(collection);
            GLFrameBufferRenderer gLFrameBufferRenderer = this.mMultiBufferedRenderer;
            if (gLFrameBufferRenderer != null) {
                gLFrameBufferRenderer.render();
                return;
            }
            return;
        }
        Log.w(TAG, "Attempt to render to the multi buffered layer when GLFrontBufferedRenderer has been released");
    }

    public final void update$graphics_core_release(SurfaceView surfaceView, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        if (i <= 0 || i2 <= 0) {
            Log.w(TAG, "Invalid dimensions provided, width and height must be > 0. width: " + i + " height: " + i2);
            return;
        }
        int bufferTransformHint = new BufferTransformHintResolver().getBufferTransformHint(surfaceView);
        if (!(this.mTransform == bufferTransformHint && this.mWidth == i && this.mHeight == i2) && isValid()) {
            detachTargets$graphics_core_release$default(this, true, null, 2, null);
            SurfaceControlCompat build = new SurfaceControlCompat.Builder().setParent(surfaceView).setName("MultiBufferedSurfaceControl").build();
            SurfaceControlCompat build2 = new SurfaceControlCompat.Builder().setParent(build).setName("FrontBufferedSurfaceControl").build();
            FrontBufferUtils.Companion companion = FrontBufferUtils.Companion;
            SurfaceControlCompat.Transaction configureFrontBufferLayerFrameRate$default = FrontBufferUtils.Companion.configureFrontBufferLayerFrameRate$default(companion, build2, 0.0f, null, 6, null);
            if (configureFrontBufferLayerFrameRate$default != null) {
                configureFrontBufferLayerFrameRate$default.commit();
            }
            GLFrameBufferRenderer build3 = new GLFrameBufferRenderer.Builder(build, i, i2, bufferTransformHint, this.mMultiBufferedRenderCallbacks).setGLRenderer(this.mGLRenderer).setUsageFlags(2816).setBufferFormat(this.bufferFormat).build();
            this.mFrontBufferedRenderer = new GLFrameBufferRenderer.Builder(build2, i, i2, bufferTransformHint, this.mFrontBufferedCallbacks).setGLRenderer(this.mGLRenderer).setMaxBuffers(1).setUsageFlags(companion.obtainHardwareBufferUsageFlags$graphics_core_release()).setBufferFormat(this.bufferFormat).setSyncStrategy(this.mFrontBufferSyncStrategy).build();
            this.mFrontBufferedLayerSurfaceControl = build2;
            this.mMultiBufferedLayerSurfaceControl = build;
            this.mMultiBufferedRenderer = build3;
            this.mWidth = i;
            this.mHeight = i2;
            this.mTransform = bufferTransformHint;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GLFrontBufferedRenderer(SurfaceView surfaceView, Callback<T> callback, GLRenderer gLRenderer) {
        this(surfaceView, callback, gLRenderer, 0, 8, null);
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
    }

    @JvmOverloads
    public final void release(boolean z, Function0<Unit> function0) {
        SurfaceHolder holder;
        if (!isValid()) {
            Log.w(TAG, "Attempt to release GLFrontBufferedRenderer that is already released");
            return;
        }
        detachTargets$graphics_core_release(z, function0);
        this.mGLRenderer.unregisterEGLContextCallback(this.mContextCallbacks);
        if (this.mIsManagingGLRenderer) {
            GLRenderer.stop$default(this.mGLRenderer, false, null, 2, null);
        }
        SurfaceView surfaceView = this.mSurfaceView;
        if (!(surfaceView == null || (holder = surfaceView.getHolder()) == null)) {
            holder.removeCallback(this.mSurfaceCallbacks);
        }
        this.mSurfaceView = null;
        this.mIsReleased = true;
    }

    @JvmOverloads
    public GLFrontBufferedRenderer(SurfaceView surfaceView, Callback<T> callback, GLRenderer gLRenderer, int i) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
        this.bufferFormat = i;
        this.mFrontBufferedCallbacks = new GLFrontBufferedRenderer$mFrontBufferedCallbacks$1(this, callback);
        this.mCommitCount = new AtomicInteger(0);
        this.mClearFrontBufferRunnable = new df8(this, 0);
        GLFrontBufferedRenderer$mContextCallbacks$1 gLFrontBufferedRenderer$mContextCallbacks$1 = new GLFrontBufferedRenderer$mContextCallbacks$1();
        this.mContextCallbacks = gLFrontBufferedRenderer$mContextCallbacks$1;
        this.mMultiBufferedRenderCallbacks = new GLFrontBufferedRenderer$mMultiBufferedRenderCallbacks$1(callback, this);
        GLFrontBufferedRenderer$mSurfaceCallbacks$1 gLFrontBufferedRenderer$mSurfaceCallbacks$1 = new GLFrontBufferedRenderer$mSurfaceCallbacks$1(this);
        this.mSurfaceCallbacks = gLFrontBufferedRenderer$mSurfaceCallbacks$1;
        this.mPendingClear = new AtomicBoolean(false);
        this.mPendingRenderCount = new AtomicInteger(0);
        this.mSurfaceView = surfaceView;
        this.mCancelRunnable = new ef8(this, 0);
        this.mActiveSegment = new ParamQueue<>();
        this.mSegments = new ConcurrentLinkedQueue<>();
        this.mWidth = -1;
        this.mHeight = -1;
        this.mTransform = -1;
        if (gLRenderer == null) {
            this.mIsManagingGLRenderer = true;
            GLRenderer gLRenderer2 = new GLRenderer(null, null, 3, null);
            GLRenderer.start$default(gLRenderer2, null, 1, null);
            gLRenderer = gLRenderer2;
        } else {
            this.mIsManagingGLRenderer = false;
            if (!gLRenderer.isRunning()) {
                throw new IllegalStateException("The provided GLRenderer must be running prior to creation of GLFrontBufferedRenderer, did you forget to call GLRenderer#start()?");
            }
        }
        gLRenderer.registerEGLContextCallback(gLFrontBufferedRenderer$mContextCallbacks$1);
        this.mGLRenderer = gLRenderer;
        this.mFrontBufferSyncStrategy = new FrontBufferSyncStrategy(FrontBufferUtils.Companion.obtainHardwareBufferUsageFlags$graphics_core_release());
        this.mSurfaceView = surfaceView;
        SurfaceHolder holder = surfaceView.getHolder();
        if (holder != null) {
            holder.addCallback(gLFrontBufferedRenderer$mSurfaceCallbacks$1);
            if (holder.getSurface() != null && holder.getSurface().isValid()) {
                update$graphics_core_release(surfaceView, surfaceView.getWidth(), surfaceView.getHeight());
            }
        }
    }

    public /* synthetic */ GLFrontBufferedRenderer(SurfaceView surfaceView, Callback callback, GLRenderer gLRenderer, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(surfaceView, callback, (i2 & 4) != 0 ? null : gLRenderer, (i2 & 8) != 0 ? 1 : i);
    }
}
