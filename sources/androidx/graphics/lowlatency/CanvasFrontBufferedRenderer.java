package androidx.graphics.lowlatency;

import android.annotation.SuppressLint;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.hardware.HardwareBuffer;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.graphics.CanvasBufferedRenderer;
import androidx.graphics.lowlatency.CanvasFrontBufferedRenderer;
import androidx.graphics.lowlatency.SingleBufferedCanvasRenderer;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.graphics.utils.HandlerThreadExecutor;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.cz2;
import com.oplus.aiunit.vision.zy2;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CanvasFrontBufferedRenderer.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0012*\u0001#\b\u0007\u0018\u0000 ^*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002]^B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u00108\u001a\u000209J\u0006\u0010:\u001a\u000209J\u0006\u0010;\u001a\u000209J\u0014\u0010<\u001a\u0002092\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010>\u001a\u000209H\u0002J\b\u0010?\u001a\u00020'H\u0002J\u0006\u0010@\u001a\u00020'J\"\u0010A\u001a\u0002092\u0006\u0010B\u001a\u00020'2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010DH\u0007J'\u0010E\u001a\u0002092\u0006\u0010B\u001a\u00020'2\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010DH\u0000¢\u0006\u0002\bGJ\u0013\u0010H\u001a\u0002092\u0006\u0010I\u001a\u00028\u0000¢\u0006\u0002\u0010JJ\u0014\u0010K\u001a\u0002092\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000MJ)\u0010N\u001a\u0002092\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000M2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0002\bOJS\u0010P\u001a\u0002092\b\u0010Q\u001a\u0004\u0018\u00010\u001e2\b\u0010R\u001a\u0004\u0018\u00010\u001e2\u000e\u0010S\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001022\u0006\u0010T\u001a\u00020)2\u0006\u0010U\u001a\u00020\b2\u0006\u0010V\u001a\u00020\u001a2\b\u0010W\u001a\u0004\u0018\u00010\u001cH\u0001¢\u0006\u0002\bXJ%\u0010Y\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020\b2\u0006\u0010[\u001a\u00020\bH\u0000¢\u0006\u0002\b\\R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#X\u0004¢\u0006\u0004\n\u0002\u0010$R\u000e\u0010%\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000-X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0004¢\u0006\u0002\n\u0000R\u0016\u00101\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u000102X\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Landroidx/graphics/lowlatency/CanvasFrontBufferedRenderer;", ExifInterface.GPS_DIRECTION_TRUE, "", "surfaceView", "Landroid/view/SurfaceView;", Constants.METHOD_CALLBACK, "Landroidx/graphics/lowlatency/CanvasFrontBufferedRenderer$Callback;", "bufferFormat", "", "(Landroid/view/SurfaceView;Landroidx/graphics/lowlatency/CanvasFrontBufferedRenderer$Callback;I)V", "getBufferFormat", "()I", "value", "Landroid/graphics/ColorSpace;", "colorSpace", "getColorSpace", "()Landroid/graphics/ColorSpace;", "setColorSpace", "(Landroid/graphics/ColorSpace;)V", "mCallback", "mCancelRunnable", "Ljava/lang/Runnable;", "mColorSpace", "mCommitCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "mCurrentMultiBuffer", "Landroid/hardware/HardwareBuffer;", "mFrontBufferReleaseFence", "Landroidx/hardware/SyncFenceCompat;", "mFrontBufferSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "mHandlerThread", "Landroidx/graphics/utils/HandlerThreadExecutor;", "mHeight", "mHolderCallback", "androidx/graphics/lowlatency/CanvasFrontBufferedRenderer$mHolderCallback$1", "Landroidx/graphics/lowlatency/CanvasFrontBufferedRenderer$mHolderCallback$1;", "mInverse", "mIsReleased", "", "mMultiBufferedCanvasRenderer", "Landroidx/graphics/CanvasBufferedRenderer;", "mMultiBufferedRenderNode", "Landroid/graphics/RenderNode;", "mParams", "Landroidx/graphics/lowlatency/ParamQueue;", "mParentSurfaceControl", "mPendingClear", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mPersistedCanvasRenderer", "Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer;", "mSurfaceView", "mTransform", "mTransformResolver", "Landroidx/graphics/lowlatency/BufferTransformHintResolver;", "mWidth", TrackHelper.KEY_CANCEL, "", IndexProtocol.METHOD_CLEAR, "commit", "commitInternal", "onComplete", "flushPendingFrontBufferRenders", "isCommitting", "isValid", "release", "cancelPending", "onReleaseComplete", "Lkotlin/Function0;", "releaseInternal", "releaseCallback", "releaseInternal$graphics_core_release", "renderFrontBufferedLayer", "param", "(Ljava/lang/Object;)V", "renderMultiBufferedLayer", "params", "", "renderMultiBufferedLayerInternal", "renderMultiBufferedLayerInternal$graphics_core_release", "setParentSurfaceControlBuffer", "frontBufferSurfaceControl", "parentSurfaceControl", "persistedCanvasRenderer", "multiBufferedCanvasRenderer", "transform", com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "fence", "setParentSurfaceControlBuffer$graphics_core_release", IndexProtocol.METHOD_UPDATE, "width", "height", "update$graphics_core_release", "Callback", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RequiresApi(29)
@SourceDebugExtension({"SMAP\nCanvasFrontBufferedRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasFrontBufferedRenderer.kt\nandroidx/graphics/lowlatency/CanvasFrontBufferedRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ParamQueue.kt\nandroidx/graphics/lowlatency/ParamQueue\n*L\n1#1,798:1\n1#2:799\n78#3,7:800\n*S KotlinDebug\n*F\n+ 1 CanvasFrontBufferedRenderer.kt\nandroidx/graphics/lowlatency/CanvasFrontBufferedRenderer\n*L\n377#1:800,7\n*E\n"})
/* loaded from: classes.dex */
public final class CanvasFrontBufferedRenderer<T> {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "LowLatencyCanvas";
    private final int bufferFormat;
    private Callback<T> mCallback;
    private final Runnable mCancelRunnable;
    private ColorSpace mColorSpace;
    private final AtomicInteger mCommitCount;
    private HardwareBuffer mCurrentMultiBuffer;
    private volatile SyncFenceCompat mFrontBufferReleaseFence;
    private SurfaceControlCompat mFrontBufferSurfaceControl;
    private final HandlerThreadExecutor mHandlerThread;
    private int mHeight;
    private final CanvasFrontBufferedRenderer$mHolderCallback$1 mHolderCallback;
    private int mInverse;
    private boolean mIsReleased;
    private CanvasBufferedRenderer mMultiBufferedCanvasRenderer;
    private RenderNode mMultiBufferedRenderNode;
    private ParamQueue<T> mParams;
    private SurfaceControlCompat mParentSurfaceControl;
    private final AtomicBoolean mPendingClear;
    private SingleBufferedCanvasRenderer<T> mPersistedCanvasRenderer;
    private SurfaceView mSurfaceView;
    private int mTransform;
    private final BufferTransformHintResolver mTransformResolver;
    private int mWidth;

    /* compiled from: CanvasFrontBufferedRenderer.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J-\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0001H'¢\u0006\u0002\u0010\u000bJ.\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH'J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J \u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0017ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0003"}, d2 = {"Landroidx/graphics/lowlatency/CanvasFrontBufferedRenderer$Callback;", ExifInterface.GPS_DIRECTION_TRUE, "", "onDrawFrontBufferedLayer", "", "canvas", "Landroid/graphics/Canvas;", "bufferWidth", "", "bufferHeight", "param", "(Landroid/graphics/Canvas;IILjava/lang/Object;)V", "onDrawMultiBufferedLayer", "params", "", "onFrontBufferedLayerRenderComplete", "frontBufferedLayerSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "transaction", "Landroidx/graphics/surface/SurfaceControlCompat$Transaction;", "onMultiBufferedLayerRenderComplete", "multiBufferedLayerSurfaceControl", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface Callback<T> {

        /* compiled from: CanvasFrontBufferedRenderer.kt */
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
        void onDrawFrontBufferedLayer(Canvas canvas, int i, int i2, T t);

        @WorkerThread
        void onDrawMultiBufferedLayer(Canvas canvas, int i, int i2, Collection<? extends T> collection);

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

    /* compiled from: CanvasFrontBufferedRenderer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/graphics/lowlatency/CanvasFrontBufferedRenderer$Companion;", "", "()V", "TAG", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    public CanvasFrontBufferedRenderer(SurfaceView surfaceView, Callback<T> callback) {
        this(surfaceView, callback, 0, 4, null);
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
    }

    /* access modifiers changed from: private */
    public static final void clear$lambda$14(CanvasBufferedRenderer canvasBufferedRenderer, CanvasFrontBufferedRenderer canvasFrontBufferedRenderer, ColorSpace colorSpace, int i, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat surfaceControlCompat2, SingleBufferedCanvasRenderer singleBufferedCanvasRenderer, int i2) {
        Intrinsics.checkNotNullParameter(canvasFrontBufferedRenderer, "this$0");
        Intrinsics.checkNotNullParameter(colorSpace, "$targetColorSpace");
        if (canvasBufferedRenderer != null) {
            RenderNode renderNode = canvasFrontBufferedRenderer.mMultiBufferedRenderNode;
            if (renderNode != null) {
                RecordingCanvas beginRecording = renderNode.beginRecording();
                Intrinsics.checkNotNullExpressionValue(beginRecording, "renderNode.beginRecording()");
                beginRecording.drawColor(ViewCompat.MEASURED_STATE_MASK, BlendMode.CLEAR);
                renderNode.endRecording();
            }
            CanvasBufferedRenderer.RenderRequest obtainRenderRequest = canvasBufferedRenderer.obtainRenderRequest();
            if (i != -1) {
                obtainRenderRequest.setBufferTransform(i);
            }
            obtainRenderRequest.setColorSpace(colorSpace).drawAsync(canvasFrontBufferedRenderer.mHandlerThread, new Consumer(surfaceControlCompat, surfaceControlCompat2, singleBufferedCanvasRenderer, canvasBufferedRenderer, i2) { // from class: com.oplus.aiunit.vision.ez2
                public final /* synthetic */ SurfaceControlCompat b;
                public final /* synthetic */ SurfaceControlCompat c;
                public final /* synthetic */ SingleBufferedCanvasRenderer d;
                public final /* synthetic */ CanvasBufferedRenderer e;
                public final /* synthetic */ int f;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                }

                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    CanvasFrontBufferedRenderer.clear$lambda$14$lambda$13$lambda$12$lambda$11(CanvasFrontBufferedRenderer.this, this.b, this.c, this.d, this.e, this.f, (CanvasBufferedRenderer.RenderResult) obj);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public static final void clear$lambda$14$lambda$13$lambda$12$lambda$11(CanvasFrontBufferedRenderer canvasFrontBufferedRenderer, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat surfaceControlCompat2, SingleBufferedCanvasRenderer singleBufferedCanvasRenderer, CanvasBufferedRenderer canvasBufferedRenderer, int i, CanvasBufferedRenderer.RenderResult renderResult) {
        Intrinsics.checkNotNullParameter(canvasFrontBufferedRenderer, "this$0");
        Intrinsics.checkNotNullParameter(canvasBufferedRenderer, "$multiBufferRenderer");
        canvasFrontBufferedRenderer.setParentSurfaceControlBuffer$graphics_core_release(surfaceControlCompat, surfaceControlCompat2, singleBufferedCanvasRenderer, canvasBufferedRenderer, i, renderResult.getHardwareBuffer(), renderResult.getFence());
    }

    private final void commitInternal(Runnable runnable) {
        if (isValid()) {
            SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer = this.mPersistedCanvasRenderer;
            if (singleBufferedCanvasRenderer != null) {
                singleBufferedCanvasRenderer.cancelPending();
            } else {
                singleBufferedCanvasRenderer = null;
            }
            Collection<T> release = this.mParams.release();
            int i = this.mWidth;
            int i2 = this.mHeight;
            SurfaceControlCompat surfaceControlCompat = this.mFrontBufferSurfaceControl;
            SurfaceControlCompat surfaceControlCompat2 = this.mParentSurfaceControl;
            CanvasBufferedRenderer canvasBufferedRenderer = this.mMultiBufferedCanvasRenderer;
            int i3 = this.mInverse;
            int i4 = this.mTransform;
            this.mHandlerThread.execute(new Runnable(this, release, this.mColorSpace, i, i2, i3, surfaceControlCompat, surfaceControlCompat2, singleBufferedCanvasRenderer, i4, runnable) { // from class: com.oplus.aiunit.vision.bz2
                public final /* synthetic */ CanvasFrontBufferedRenderer b;
                public final /* synthetic */ Collection c;
                public final /* synthetic */ ColorSpace d;
                public final /* synthetic */ int e;
                public final /* synthetic */ int f;
                public final /* synthetic */ int g;
                public final /* synthetic */ SurfaceControlCompat h;
                public final /* synthetic */ SurfaceControlCompat i;
                public final /* synthetic */ SingleBufferedCanvasRenderer j;
                public final /* synthetic */ int k;
                public final /* synthetic */ Runnable l;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                    this.g = r7;
                    this.h = r8;
                    this.i = r9;
                    this.j = r10;
                    this.k = r11;
                    this.l = r12;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CanvasFrontBufferedRenderer.commitInternal$lambda$21(CanvasBufferedRenderer.this, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
                }
            });
            return;
        }
        Log.w(TAG, "Attempt to render to the multi buffered layer when CanvasFrontBufferedRenderer has been released");
    }

    public static /* synthetic */ void commitInternal$default(CanvasFrontBufferedRenderer canvasFrontBufferedRenderer, Runnable runnable, int i, Object obj) {
        if ((i & 1) != 0) {
            runnable = null;
        }
        canvasFrontBufferedRenderer.commitInternal(runnable);
    }

    /* access modifiers changed from: private */
    public static final void commitInternal$lambda$21(CanvasBufferedRenderer canvasBufferedRenderer, CanvasFrontBufferedRenderer canvasFrontBufferedRenderer, Collection collection, ColorSpace colorSpace, int i, int i2, int i3, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat surfaceControlCompat2, SingleBufferedCanvasRenderer singleBufferedCanvasRenderer, int i4, Runnable runnable) {
        Intrinsics.checkNotNullParameter(canvasFrontBufferedRenderer, "this$0");
        Intrinsics.checkNotNullParameter(collection, "$params");
        Intrinsics.checkNotNullParameter(colorSpace, "$targetColorSpace");
        if (canvasBufferedRenderer != null) {
            RenderNode renderNode = canvasFrontBufferedRenderer.mMultiBufferedRenderNode;
            if (renderNode != null) {
                RecordingCanvas beginRecording = renderNode.beginRecording();
                Intrinsics.checkNotNullExpressionValue(beginRecording, "renderNode.beginRecording()");
                Callback<T> callback = canvasFrontBufferedRenderer.mCallback;
                if (callback != null) {
                    callback.onDrawMultiBufferedLayer(beginRecording, i, i2, collection);
                }
                renderNode.endRecording();
            }
            collection.clear();
            CanvasBufferedRenderer.RenderRequest obtainRenderRequest = canvasBufferedRenderer.obtainRenderRequest();
            if (i3 != -1) {
                obtainRenderRequest.setBufferTransform(i3);
            }
            obtainRenderRequest.setColorSpace(colorSpace).drawAsync(canvasFrontBufferedRenderer.mHandlerThread, new Consumer(surfaceControlCompat, surfaceControlCompat2, singleBufferedCanvasRenderer, canvasBufferedRenderer, i4, runnable) { // from class: com.oplus.aiunit.vision.az2
                public final /* synthetic */ SurfaceControlCompat b;
                public final /* synthetic */ SurfaceControlCompat c;
                public final /* synthetic */ SingleBufferedCanvasRenderer d;
                public final /* synthetic */ CanvasBufferedRenderer e;
                public final /* synthetic */ int f;
                public final /* synthetic */ Runnable g;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                    this.g = r7;
                }

                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    CanvasFrontBufferedRenderer.commitInternal$lambda$21$lambda$20$lambda$19$lambda$18(CanvasFrontBufferedRenderer.this, this.b, this.c, this.d, this.e, this.f, this.g, (CanvasBufferedRenderer.RenderResult) obj);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public static final void commitInternal$lambda$21$lambda$20$lambda$19$lambda$18(CanvasFrontBufferedRenderer canvasFrontBufferedRenderer, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat surfaceControlCompat2, SingleBufferedCanvasRenderer singleBufferedCanvasRenderer, CanvasBufferedRenderer canvasBufferedRenderer, int i, Runnable runnable, CanvasBufferedRenderer.RenderResult renderResult) {
        Intrinsics.checkNotNullParameter(canvasFrontBufferedRenderer, "this$0");
        canvasFrontBufferedRenderer.setParentSurfaceControlBuffer$graphics_core_release(surfaceControlCompat, surfaceControlCompat2, singleBufferedCanvasRenderer, canvasBufferedRenderer, i, renderResult.getHardwareBuffer(), renderResult.getFence());
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: androidx.graphics.lowlatency.SingleBufferedCanvasRenderer<T> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    public final void flushPendingFrontBufferRenders() {
        ParamQueue<T> paramQueue = this.mParams;
        ReentrantLock access$getMLock$p = ParamQueue.access$getMLock$p(paramQueue);
        access$getMLock$p.lock();
        while (ParamQueue.access$getMIndex$p(paramQueue) < ParamQueue.access$getMParams$p(paramQueue).size()) {
            try {
                ArrayList access$getMParams$p = ParamQueue.access$getMParams$p(paramQueue);
                int access$getMIndex$p = ParamQueue.access$getMIndex$p(paramQueue);
                ParamQueue.access$setMIndex$p(paramQueue, access$getMIndex$p + 1);
                Object obj = access$getMParams$p.get(access$getMIndex$p);
                SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer = this.mPersistedCanvasRenderer;
                if (singleBufferedCanvasRenderer != 0) {
                    singleBufferedCanvasRenderer.render(obj);
                }
            } finally {
                access$getMLock$p.unlock();
            }
        }
        Unit unit = Unit.INSTANCE;
    }

    private final boolean isCommitting() {
        if (this.mCommitCount.get() != 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void mCancelRunnable$lambda$1(CanvasFrontBufferedRenderer canvasFrontBufferedRenderer) {
        Intrinsics.checkNotNullParameter(canvasFrontBufferedRenderer, "this$0");
        SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer = canvasFrontBufferedRenderer.mPersistedCanvasRenderer;
        if (singleBufferedCanvasRenderer != null) {
            singleBufferedCanvasRenderer.setVisible(false);
        }
        SurfaceControlCompat surfaceControlCompat = canvasFrontBufferedRenderer.mFrontBufferSurfaceControl;
        if (surfaceControlCompat != null) {
            new SurfaceControlCompat.Transaction().setVisibility(surfaceControlCompat, false).commit();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.CanvasFrontBufferedRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void release$default(CanvasFrontBufferedRenderer canvasFrontBufferedRenderer, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        canvasFrontBufferedRenderer.release(z, function0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.CanvasFrontBufferedRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void releaseInternal$graphics_core_release$default(CanvasFrontBufferedRenderer canvasFrontBufferedRenderer, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        canvasFrontBufferedRenderer.releaseInternal$graphics_core_release(z, function0);
    }

    /* access modifiers changed from: private */
    public static final void releaseInternal$lambda$22(Function0 function0) {
        function0.invoke();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.CanvasFrontBufferedRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void renderMultiBufferedLayerInternal$graphics_core_release$default(CanvasFrontBufferedRenderer canvasFrontBufferedRenderer, Collection collection, Runnable runnable, int i, Object obj) {
        if ((i & 1) != 0) {
            List emptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(emptyList, "emptyList()");
            collection = emptyList;
        }
        if ((i & 2) != 0) {
            runnable = null;
        }
        canvasFrontBufferedRenderer.renderMultiBufferedLayerInternal$graphics_core_release(collection, runnable);
    }

    public final void cancel() {
        if (isValid()) {
            this.mParams.clear();
            SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer = this.mPersistedCanvasRenderer;
            if (singleBufferedCanvasRenderer != null) {
                singleBufferedCanvasRenderer.cancelPending();
            }
            this.mHandlerThread.execute(this.mCancelRunnable);
            SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer2 = this.mPersistedCanvasRenderer;
            if (singleBufferedCanvasRenderer2 != null) {
                SingleBufferedCanvasRenderer.clear$default(singleBufferedCanvasRenderer2, null, 1, null);
                return;
            }
            return;
        }
        Log.w(TAG, "Attempt to cancel rendering to front buffer after CanvasFrontBufferRenderer has been released");
    }

    public final void clear() {
        SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer;
        if (isValid()) {
            this.mParams.clear();
            SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer2 = this.mPersistedCanvasRenderer;
            if (singleBufferedCanvasRenderer2 != null) {
                singleBufferedCanvasRenderer2.cancelPending();
                SingleBufferedCanvasRenderer.clear$default(singleBufferedCanvasRenderer2, null, 1, null);
                singleBufferedCanvasRenderer = singleBufferedCanvasRenderer2;
            } else {
                singleBufferedCanvasRenderer = null;
            }
            int i = this.mTransform;
            this.mHandlerThread.execute(new Runnable(this, this.mColorSpace, this.mInverse, this.mFrontBufferSurfaceControl, this.mParentSurfaceControl, singleBufferedCanvasRenderer, i) { // from class: com.oplus.aiunit.vision.dz2
                public final /* synthetic */ CanvasFrontBufferedRenderer b;
                public final /* synthetic */ ColorSpace c;
                public final /* synthetic */ int d;
                public final /* synthetic */ SurfaceControlCompat e;
                public final /* synthetic */ SurfaceControlCompat f;
                public final /* synthetic */ SingleBufferedCanvasRenderer g;
                public final /* synthetic */ int h;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                    this.g = r7;
                    this.h = r8;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CanvasFrontBufferedRenderer.clear$lambda$14(CanvasBufferedRenderer.this, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
                }
            });
            return;
        }
        Log.w(TAG, "Attempt to clear front buffer after CanvasFrontBufferRenderer has been released");
    }

    public final void commit() {
        if (this.mCommitCount.getAndIncrement() == 0) {
            commitInternal$default(this, null, 1, null);
        }
    }

    public final int getBufferFormat() {
        return this.bufferFormat;
    }

    public final ColorSpace getColorSpace() {
        return this.mColorSpace;
    }

    public final boolean isValid() {
        return !this.mIsReleased;
    }

    @JvmOverloads
    public final void release(boolean z) {
        release$default(this, z, null, 2, null);
    }

    public final void releaseInternal$graphics_core_release(boolean z, Function0<Unit> function0) {
        SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer = this.mPersistedCanvasRenderer;
        if (singleBufferedCanvasRenderer != null) {
            SurfaceControlCompat surfaceControlCompat = this.mFrontBufferSurfaceControl;
            SurfaceControlCompat surfaceControlCompat2 = this.mParentSurfaceControl;
            CanvasBufferedRenderer canvasBufferedRenderer = this.mMultiBufferedCanvasRenderer;
            RenderNode renderNode = this.mMultiBufferedRenderNode;
            this.mFrontBufferSurfaceControl = null;
            this.mParentSurfaceControl = null;
            this.mPersistedCanvasRenderer = null;
            this.mMultiBufferedCanvasRenderer = null;
            this.mMultiBufferedRenderNode = null;
            this.mWidth = -1;
            this.mHeight = -1;
            this.mTransform = -1;
            singleBufferedCanvasRenderer.release(z, new Function0<Unit>(this, surfaceControlCompat, surfaceControlCompat2, canvasBufferedRenderer, renderNode, function0) { // from class: androidx.graphics.lowlatency.CanvasFrontBufferedRenderer$releaseInternal$1
                final /* synthetic */ SurfaceControlCompat $frontBufferSurfaceControl;
                final /* synthetic */ CanvasBufferedRenderer $multiBufferRenderer;
                final /* synthetic */ SurfaceControlCompat $parentSurfaceControl;
                final /* synthetic */ Function0<Unit> $releaseCallback;
                final /* synthetic */ RenderNode $renderNode;
                final /* synthetic */ CanvasFrontBufferedRenderer<T> this$0;

                {
                    this.this$0 = r1;
                    this.$frontBufferSurfaceControl = r2;
                    this.$parentSurfaceControl = r3;
                    this.$multiBufferRenderer = r4;
                    this.$renderNode = r5;
                    this.$releaseCallback = r6;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    HardwareBuffer hardwareBuffer = this.this$0.mCurrentMultiBuffer;
                    if (hardwareBuffer != null) {
                        hardwareBuffer.close();
                    }
                    ((CanvasFrontBufferedRenderer) this.this$0).mCurrentMultiBuffer = null;
                    SurfaceControlCompat.Transaction transaction = new SurfaceControlCompat.Transaction();
                    SurfaceControlCompat surfaceControlCompat3 = this.$frontBufferSurfaceControl;
                    boolean z2 = true;
                    if (surfaceControlCompat3 != null && surfaceControlCompat3.isValid()) {
                        transaction.reparent(this.$frontBufferSurfaceControl, (SurfaceControlCompat) null);
                    }
                    SurfaceControlCompat surfaceControlCompat4 = this.$parentSurfaceControl;
                    if (surfaceControlCompat4 == null || !surfaceControlCompat4.isValid()) {
                        z2 = false;
                    }
                    if (z2) {
                        transaction.reparent(this.$parentSurfaceControl, (SurfaceControlCompat) null);
                    }
                    transaction.commit();
                    transaction.close();
                    SurfaceControlCompat surfaceControlCompat5 = this.$frontBufferSurfaceControl;
                    if (surfaceControlCompat5 != null) {
                        surfaceControlCompat5.release();
                    }
                    SurfaceControlCompat surfaceControlCompat6 = this.$parentSurfaceControl;
                    if (surfaceControlCompat6 != null) {
                        surfaceControlCompat6.release();
                    }
                    CanvasBufferedRenderer canvasBufferedRenderer2 = this.$multiBufferRenderer;
                    if (canvasBufferedRenderer2 != null) {
                        canvasBufferedRenderer2.close();
                    }
                    RenderNode renderNode2 = this.$renderNode;
                    if (renderNode2 != null) {
                        renderNode2.discardDisplayList();
                    }
                    Function0<Unit> function02 = this.$releaseCallback;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
        } else if (function0 != null) {
            this.mHandlerThread.execute(new cz2(function0, 0));
        }
    }

    public final void renderFrontBufferedLayer(T t) {
        if (isValid()) {
            this.mParams.add(t);
            if (!isCommitting()) {
                flushPendingFrontBufferRenders();
                return;
            }
            return;
        }
        Log.w(TAG, "Attempt to render to front buffered layer when CanvasFrontBufferedRenderer has been released");
    }

    public final void renderMultiBufferedLayer(Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "params");
        renderMultiBufferedLayerInternal$graphics_core_release$default(this, collection, null, 2, null);
    }

    public final void renderMultiBufferedLayerInternal$graphics_core_release(Collection<? extends T> collection, Runnable runnable) {
        Intrinsics.checkNotNullParameter(collection, "params");
        if (isValid()) {
            this.mParams.addAll(collection);
            commitInternal(runnable);
            return;
        }
        Log.w(TAG, "Attempt to render to the multi buffered layer when CanvasFrontBufferedRenderer has been released");
    }

    public final void setColorSpace(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "value");
        this.mColorSpace = colorSpace;
        SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer = this.mPersistedCanvasRenderer;
        if (singleBufferedCanvasRenderer != null) {
            singleBufferedCanvasRenderer.setColorSpace(colorSpace);
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void setParentSurfaceControlBuffer$graphics_core_release(SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat surfaceControlCompat2, SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer, CanvasBufferedRenderer canvasBufferedRenderer, int i, HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(canvasBufferedRenderer, "multiBufferedCanvasRenderer");
        Intrinsics.checkNotNullParameter(hardwareBuffer, com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        if (surfaceControlCompat != null && surfaceControlCompat.isValid() && surfaceControlCompat2 != null && surfaceControlCompat2.isValid()) {
            this.mCurrentMultiBuffer = hardwareBuffer;
            if (singleBufferedCanvasRenderer != null) {
                singleBufferedCanvasRenderer.setVisible(false);
            }
            SurfaceControlCompat.Transaction buffer = SurfaceControlCompat.Transaction.setBuffer$default(new SurfaceControlCompat.Transaction().setVisibility(surfaceControlCompat, false), surfaceControlCompat, null, null, null, 12, null).setVisibility(surfaceControlCompat2, true).setBuffer(surfaceControlCompat2, hardwareBuffer, syncFenceCompat, new CanvasFrontBufferedRenderer$setParentSurfaceControlBuffer$transaction$1(this, canvasBufferedRenderer, hardwareBuffer));
            if (i != -1) {
                buffer.setBufferTransform(surfaceControlCompat2, i);
            }
            Callback<T> callback = this.mCallback;
            if (callback != null) {
                callback.onMultiBufferedLayerRenderComplete(surfaceControlCompat, surfaceControlCompat2, buffer);
            }
            buffer.commit();
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, androidx.graphics.lowlatency.SingleBufferedCanvasRenderer] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void update$graphics_core_release(android.view.SurfaceView r24, int r25, int r26) {
        /*
        // Method dump skipped, instructions count: 306
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.lowlatency.CanvasFrontBufferedRenderer.update$graphics_core_release(android.view.SurfaceView, int, int):void");
    }

    @JvmOverloads
    public CanvasFrontBufferedRenderer(SurfaceView surfaceView, Callback<T> callback, int i) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
        this.bufferFormat = i;
        this.mHandlerThread = new HandlerThreadExecutor("CanvasRenderThread");
        this.mParams = new ParamQueue<>();
        this.mPendingClear = new AtomicBoolean(true);
        this.mCancelRunnable = new zy2(this, 0);
        this.mCommitCount = new AtomicInteger(0);
        this.mColorSpace = CanvasBufferedRenderer.Companion.getDefaultColorSpace();
        this.mInverse = -1;
        this.mWidth = -1;
        this.mHeight = -1;
        this.mTransform = -1;
        this.mTransformResolver = new BufferTransformHintResolver();
        CanvasFrontBufferedRenderer$mHolderCallback$1 canvasFrontBufferedRenderer$mHolderCallback$1 = new CanvasFrontBufferedRenderer$mHolderCallback$1(this);
        this.mHolderCallback = canvasFrontBufferedRenderer$mHolderCallback$1;
        this.mSurfaceView = surfaceView;
        this.mCallback = callback;
        surfaceView.getHolder().addCallback(canvasFrontBufferedRenderer$mHolderCallback$1);
        SurfaceHolder holder = surfaceView.getHolder();
        if (holder.getSurface() != null && holder.getSurface().isValid()) {
            update$graphics_core_release(surfaceView, surfaceView.getWidth(), surfaceView.getHeight());
            renderMultiBufferedLayerInternal$graphics_core_release$default(this, null, null, 3, null);
        }
    }

    @JvmOverloads
    public final void release(boolean z, Function0<Unit> function0) {
        SurfaceHolder holder;
        if (!this.mIsReleased) {
            SurfaceView surfaceView = this.mSurfaceView;
            if (!(surfaceView == null || (holder = surfaceView.getHolder()) == null)) {
                holder.removeCallback(this.mHolderCallback);
            }
            this.mSurfaceView = null;
            releaseInternal$graphics_core_release(z, new Function0<Unit>(this, function0) { // from class: androidx.graphics.lowlatency.CanvasFrontBufferedRenderer$release$1
                final /* synthetic */ Function0<Unit> $onReleaseComplete;
                final /* synthetic */ CanvasFrontBufferedRenderer<T> this$0;

                {
                    this.this$0 = r1;
                    this.$onReleaseComplete = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    ((CanvasFrontBufferedRenderer) this.this$0).mCallback = null;
                    Function0<Unit> function02 = this.$onReleaseComplete;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    this.this$0.mHandlerThread.quit();
                }
            });
            this.mIsReleased = true;
        }
    }

    public /* synthetic */ CanvasFrontBufferedRenderer(SurfaceView surfaceView, Callback callback, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(surfaceView, callback, (i2 & 4) != 0 ? 1 : i);
    }
}
