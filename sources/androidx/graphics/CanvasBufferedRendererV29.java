package androidx.graphics;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.HardwareRenderer;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import androidx.graphics.CanvasBufferedRenderer;
import androidx.graphics.CanvasBufferedRendererV29;
import androidx.graphics.lowlatency.BufferTransformHintResolver;
import androidx.graphics.lowlatency.PreservedBufferContentsVerifier;
import androidx.hardware.SyncFenceCompat;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CanvasBufferedRendererV29.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0001\u0018\u0000 \\2\u00020\u0001:\u0004\\]^_B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ%\u0010,\u001a\u00020-2\u001a\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u000100\u0012\u0004\u0012\u00020-0/H\bJ\b\u00101\u001a\u00020-H\u0016J\b\u00102\u001a\u00020-H\u0002J\u0010\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001dH\u0002J\u0012\u00105\u001a\u00020\u001d2\b\u00106\u001a\u0004\u0018\u00010'H\u0002J0\u00107\u001a\u00020-2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u001b2\b\u0010;\u001a\u0004\u0018\u00010'2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0002J*\u0010?\u001a\u00020-2\n\u0010@\u001a\u00060AR\u00020B2\u0006\u00108\u001a\u0002092\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0016J\b\u0010C\u001a\u00020%H\u0016J\u0010\u0010D\u001a\u00020%2\u0006\u0010E\u001a\u00020\u0003H\u0002J\u0010\u0010F\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001dH\u0002J\u0012\u0010G\u001a\u00020\u001d2\b\u00106\u001a\u0004\u0018\u00010'H\u0002J \u0010H\u001a\u00020-2\u0006\u0010I\u001a\u00020\u00192\u0006\u0010J\u001a\u00020+2\u0006\u0010K\u001a\u00020%H\u0002J\u001a\u0010L\u001a\u00020-2\u0006\u0010M\u001a\u00020\r2\b\u0010N\u001a\u0004\u0018\u000100H\u0016J\u0010\u0010O\u001a\u00020-2\u0006\u0010P\u001a\u00020\u0019H\u0016J\u0018\u0010Q\u001a\u00020-2\u0006\u0010R\u001a\u00020\u00112\u0006\u0010S\u001a\u00020\u0011H\u0016J(\u0010T\u001a\u00020-2\u0006\u0010U\u001a\u00020\u00112\u0006\u0010V\u001a\u00020\u00112\u0006\u0010W\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\u0011H\u0016J\u0010\u0010Y\u001a\u00020+2\u0006\u0010J\u001a\u00020\u0003H\u0002J\u000e\u0010Z\u001a\u0004\u0018\u000100*\u00020\u000eH\u0002J\f\u0010[\u001a\u00020-*\u00020\u000eH\u0002R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0019X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Landroidx/graphics/CanvasBufferedRendererV29;", "Landroidx/graphics/CanvasBufferedRenderer$Impl;", "mWidth", "", "mHeight", "mFormat", "mUsage", "", "mMaxBuffers", "mPreservationConfig", "(IIIJII)V", "mAllocatedBuffers", "Ljava/util/HashMap;", "Landroid/hardware/HardwareBuffer;", "Landroid/media/Image;", "Lkotlin/collections/HashMap;", "mAmbientShadowAlpha", "", "mBufferLock", "Ljava/util/concurrent/locks/ReentrantLock;", "mBufferSignal", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "mBufferTransform", "mContentRoot", "Landroid/graphics/RenderNode;", "mHardwareRenderer", "Landroid/graphics/HardwareRenderer;", "mImageReader", "Landroid/media/ImageReader;", "mIsReleased", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mLightRadius", "mLightX", "mLightY", "mLightZ", "mPreserveContents", "", "mPreservedRenderStrategy", "Landroidx/graphics/CanvasBufferedRendererV29$PreservedRenderStrategy;", "mRootRenderNode", "mSpotShadowAlpha", "mTransform", "Landroid/graphics/Matrix;", "acquireBuffer", "", "block", "Lkotlin/Function2;", "Landroidx/hardware/SyncFenceCompat;", "close", "closeBuffers", "createHardwareRenderer", "imageReader", "createImageReader", "preserveStrategy", "dispatchRender", "executor", "Ljava/util/concurrent/Executor;", "renderer", "preservedRenderStrategy", Constants.METHOD_CALLBACK, "Landroidx/core/util/Consumer;", "Landroidx/graphics/CanvasBufferedRenderer$RenderResult;", "draw", SearchProtocol.ARG_REQUEST, "Landroidx/graphics/CanvasBufferedRenderer$RenderRequest;", "Landroidx/graphics/CanvasBufferedRenderer;", "isClosed", "isSuccess", "result", "obtainHardwareRenderer", "obtainImageReader", "recordContent", "contentNode", "transform", "preserveContents", "releaseBuffer", "hardwareBuffer", "syncFence", "setContentRoot", "renderNode", "setLightSourceAlpha", "ambientShadowAlpha", "spotShadowAlpha", "setLightSourceGeometry", "lightX", "lightY", "lightZ", "lightRadius", "updateTransform", "getFenceCompat", "waitAndClose", "Companion", "PreservedRenderStrategy", "RedrawBufferStrategy", "SingleBufferedStrategy", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCanvasBufferedRendererV29.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasBufferedRendererV29.kt\nandroidx/graphics/CanvasBufferedRendererV29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,471:1\n282#1,32:473\n1#2:472\n*S KotlinDebug\n*F\n+ 1 CanvasBufferedRendererV29.kt\nandroidx/graphics/CanvasBufferedRendererV29\n*L\n211#1:473,32\n*E\n"})
/* loaded from: classes.dex */
public final class CanvasBufferedRendererV29 implements CanvasBufferedRenderer.Impl {
    public static final String TAG = "BufferRendererV29";
    private float mAmbientShadowAlpha;
    private final ReentrantLock mBufferLock;
    private final Condition mBufferSignal;
    private RenderNode mContentRoot;
    private final int mFormat;
    private HardwareRenderer mHardwareRenderer;
    private final int mHeight;
    private ImageReader mImageReader;
    private float mLightRadius;
    private float mLightX;
    private float mLightY;
    private float mLightZ;
    private final int mMaxBuffers;
    private final int mPreservationConfig;
    private boolean mPreserveContents;
    private PreservedRenderStrategy mPreservedRenderStrategy;
    private final RenderNode mRootRenderNode;
    private float mSpotShadowAlpha;
    private final long mUsage;
    private final int mWidth;
    public static final Companion Companion = new Companion(null);
    private static final AtomicBoolean verifiedPreservation = new AtomicBoolean(false);
    private static final AtomicBoolean supportsPreservation = new AtomicBoolean(false);
    private int mBufferTransform = -1;
    private final Matrix mTransform = new Matrix();
    private final HashMap<HardwareBuffer, Image> mAllocatedBuffers = new HashMap<>();
    private final AtomicBoolean mIsReleased = new AtomicBoolean(false);

    /* compiled from: CanvasBufferedRendererV29.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/graphics/CanvasBufferedRendererV29$Companion;", "", "()V", "TAG", "", "supportsPreservation", "Ljava/util/concurrent/atomic/AtomicBoolean;", "verifiedPreservation", "createPreservationStrategy", "Landroidx/graphics/CanvasBufferedRendererV29$PreservedRenderStrategy;", "preservationStrategy", "", "createPreservationStrategy$graphics_core_release", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PreservedRenderStrategy createPreservationStrategy$graphics_core_release(int i) {
            if (i == 1) {
                Log.v(CanvasBufferedRendererV29.TAG, "Explicit usage of double buffered redraw strategy with force clear");
                return new RedrawBufferStrategy(true);
            } else if (i != 2) {
                if (!CanvasBufferedRendererV29.verifiedPreservation.getAndSet(true)) {
                    PreservedBufferContentsVerifier preservedBufferContentsVerifier = new PreservedBufferContentsVerifier();
                    CanvasBufferedRendererV29.supportsPreservation.set(preservedBufferContentsVerifier.supportsPreservedRenderedContent());
                    preservedBufferContentsVerifier.release();
                }
                if (CanvasBufferedRendererV29.supportsPreservation.get()) {
                    Log.v(CanvasBufferedRendererV29.TAG, "Device supports persisted canvas optimizations");
                    return new SingleBufferedStrategy();
                }
                Log.w(CanvasBufferedRendererV29.TAG, "Warning, device DOES NOT support persisted canvas optimizations.");
                return new RedrawBufferStrategy(false);
            } else {
                Log.v(CanvasBufferedRendererV29.TAG, "Explicit usage of single buffered preservation strategy");
                return new SingleBufferedStrategy();
            }
        }

        private Companion() {
        }
    }

    /* compiled from: CanvasBufferedRendererV29.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Landroidx/graphics/CanvasBufferedRendererV29$PreservedRenderStrategy;", "", "maxImages", "", "getMaxImages", "()I", "onRenderComplete", "", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "fence", "Landroidx/hardware/SyncFenceCompat;", "restoreContents", "canvas", "Landroid/graphics/Canvas;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface PreservedRenderStrategy {
        int getMaxImages();

        void onRenderComplete(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat);

        void restoreContents(Canvas canvas);
    }

    /* compiled from: CanvasBufferedRendererV29.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nXD¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Landroidx/graphics/CanvasBufferedRendererV29$RedrawBufferStrategy;", "Landroidx/graphics/CanvasBufferedRendererV29$PreservedRenderStrategy;", "forceClear", "", "(Z)V", "mFence", "Landroidx/hardware/SyncFenceCompat;", "mHardwareBuffer", "Landroid/hardware/HardwareBuffer;", "maxImages", "", "getMaxImages", "()I", "onRenderComplete", "", "hardwareBuffer", "fence", "restoreContents", "canvas", "Landroid/graphics/Canvas;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class RedrawBufferStrategy implements PreservedRenderStrategy {
        private final boolean forceClear;
        private SyncFenceCompat mFence;
        private HardwareBuffer mHardwareBuffer;
        private final int maxImages;

        public RedrawBufferStrategy() {
            this(false, 1, null);
        }

        @Override // androidx.graphics.CanvasBufferedRendererV29.PreservedRenderStrategy
        public int getMaxImages() {
            return this.maxImages;
        }

        @Override // androidx.graphics.CanvasBufferedRendererV29.PreservedRenderStrategy
        public void onRenderComplete(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
            this.mHardwareBuffer = hardwareBuffer;
            this.mFence = syncFenceCompat;
        }

        @Override // androidx.graphics.CanvasBufferedRendererV29.PreservedRenderStrategy
        public void restoreContents(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (this.forceClear) {
                canvas.drawColor(ViewCompat.MEASURED_STATE_MASK, BlendMode.CLEAR);
            }
            HardwareBuffer hardwareBuffer = this.mHardwareBuffer;
            if (hardwareBuffer != null) {
                SyncFenceCompat syncFenceCompat = this.mFence;
                if (syncFenceCompat != null) {
                    syncFenceCompat.awaitForever();
                }
                Bitmap wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, CanvasBufferedRenderer.Companion.getDefaultColorSpace());
                if (wrapHardwareBuffer != null) {
                    canvas.save();
                    canvas.drawBitmap(wrapHardwareBuffer, 0.0f, 0.0f, (Paint) null);
                    canvas.restore();
                }
            }
        }

        public RedrawBufferStrategy(boolean z) {
            this.forceClear = z;
            this.maxImages = 2;
        }

        public /* synthetic */ RedrawBufferStrategy(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }
    }

    /* compiled from: CanvasBufferedRendererV29.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/graphics/CanvasBufferedRendererV29$SingleBufferedStrategy;", "Landroidx/graphics/CanvasBufferedRendererV29$PreservedRenderStrategy;", "()V", "maxImages", "", "getMaxImages", "()I", "onRenderComplete", "", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "fence", "Landroidx/hardware/SyncFenceCompat;", "restoreContents", "canvas", "Landroid/graphics/Canvas;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class SingleBufferedStrategy implements PreservedRenderStrategy {
        private final int maxImages = 1;

        @Override // androidx.graphics.CanvasBufferedRendererV29.PreservedRenderStrategy
        public int getMaxImages() {
            return this.maxImages;
        }

        @Override // androidx.graphics.CanvasBufferedRendererV29.PreservedRenderStrategy
        public void onRenderComplete(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        }

        @Override // androidx.graphics.CanvasBufferedRendererV29.PreservedRenderStrategy
        public void restoreContents(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
        }
    }

    public CanvasBufferedRendererV29(int i, int i2, int i3, long j, int i4, int i5) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mFormat = i3;
        this.mUsage = j;
        this.mMaxBuffers = i4;
        this.mPreservationConfig = i5;
        RenderNode renderNode = new RenderNode("rootNode");
        renderNode.setPosition(0, 0, i, i2);
        renderNode.setClipToBounds(false);
        this.mRootRenderNode = renderNode;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mBufferLock = reentrantLock;
        this.mBufferSignal = reentrantLock.newCondition();
    }

    private final void acquireBuffer(Function2<? super HardwareBuffer, ? super SyncFenceCompat, Unit> function2) {
        ReentrantLock reentrantLock = this.mBufferLock;
        reentrantLock.lock();
        int i = 1;
        try {
            ImageReader imageReader = this.mImageReader;
            if (imageReader == null) {
                i = 2;
                return;
            }
            while (this.mAllocatedBuffers.size() >= imageReader.getMaxImages()) {
                this.mBufferSignal.await();
            }
            Image acquireNextImage = imageReader.acquireNextImage();
            if (acquireNextImage != null) {
                HardwareBuffer hardwareBuffer = acquireNextImage.getHardwareBuffer();
                if (hardwareBuffer != null) {
                    Image put = this.mAllocatedBuffers.put(hardwareBuffer, acquireNextImage);
                    if (put != null) {
                        Intrinsics.checkNotNullExpressionValue(put, "put(buffer, image)");
                        waitAndClose(put);
                    }
                    SyncFenceCompat fenceCompat = getFenceCompat(acquireNextImage);
                    function2.invoke(hardwareBuffer, fenceCompat);
                    if (imageReader.getMaxImages() == i) {
                        releaseBuffer(hardwareBuffer, fenceCompat);
                    }
                } else {
                    waitAndClose(acquireNextImage);
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            InlineMarker.finallyStart(i);
            reentrantLock.unlock();
            InlineMarker.finallyEnd(i);
        }
    }

    private final void closeBuffers() {
        ReentrantLock reentrantLock = this.mBufferLock;
        reentrantLock.lock();
        try {
            for (Map.Entry<HardwareBuffer, Image> entry : this.mAllocatedBuffers.entrySet()) {
                entry.getKey().close();
                waitAndClose(entry.getValue());
            }
            this.mAllocatedBuffers.clear();
            this.mBufferSignal.signal();
            ImageReader imageReader = this.mImageReader;
            if (imageReader != null) {
                imageReader.close();
            }
            this.mImageReader = null;
            HardwareRenderer hardwareRenderer = this.mHardwareRenderer;
            if (hardwareRenderer != null) {
                hardwareRenderer.stop();
                hardwareRenderer.destroy();
            }
            this.mHardwareRenderer = null;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    private final HardwareRenderer createHardwareRenderer(ImageReader imageReader) {
        HardwareRenderer hardwareRenderer = new HardwareRenderer();
        hardwareRenderer.setOpaque(true);
        hardwareRenderer.setContentRoot(this.mRootRenderNode);
        hardwareRenderer.setSurface(imageReader.getSurface());
        hardwareRenderer.start();
        return hardwareRenderer;
    }

    private final ImageReader createImageReader(PreservedRenderStrategy preservedRenderStrategy) {
        int i = this.mWidth;
        int i2 = this.mHeight;
        int i3 = this.mFormat;
        int i4 = this.mMaxBuffers;
        if (i4 == 1 && preservedRenderStrategy != null) {
            i4 = preservedRenderStrategy.getMaxImages();
        }
        ImageReader newInstance = ImageReader.newInstance(i, i2, i3, i4, this.mUsage);
        Intrinsics.checkNotNullExpressionValue(newInstance, "newInstance(\n           …         mUsage\n        )");
        return newInstance;
    }

    private final void dispatchRender(Executor executor, HardwareRenderer hardwareRenderer, PreservedRenderStrategy preservedRenderStrategy, Consumer<CanvasBufferedRenderer.RenderResult> consumer) {
        Ref.IntRef intRef = new Ref.IntRef();
        HardwareRenderer.FrameRenderRequest frameCommitCallback = hardwareRenderer.createRenderRequest().setFrameCommitCallback(executor, new Runnable(preservedRenderStrategy, consumer, intRef) { // from class: com.oplus.aiunit.vision.iy2
            public final /* synthetic */ CanvasBufferedRendererV29.PreservedRenderStrategy b;
            public final /* synthetic */ Consumer c;
            public final /* synthetic */ Ref.IntRef d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CanvasBufferedRendererV29.dispatchRender$lambda$11$lambda$10(CanvasBufferedRendererV29.this, this.b, this.c, this.d);
            }
        });
        Intrinsics.checkNotNullExpressionValue(frameCommitCallback, "createRenderRequest().se…      }\n                }");
        intRef.element = frameCommitCallback.syncAndDraw();
    }

    /* access modifiers changed from: private */
    public static final void dispatchRender$lambda$11$lambda$10(CanvasBufferedRendererV29 canvasBufferedRendererV29, PreservedRenderStrategy preservedRenderStrategy, Consumer consumer, Ref.IntRef intRef) {
        int i;
        Intrinsics.checkNotNullParameter(canvasBufferedRendererV29, "this$0");
        Intrinsics.checkNotNullParameter(consumer, "$callback");
        Intrinsics.checkNotNullParameter(intRef, "$result");
        ReentrantLock reentrantLock = canvasBufferedRendererV29.mBufferLock;
        reentrantLock.lock();
        try {
            ImageReader imageReader = canvasBufferedRendererV29.mImageReader;
            if (imageReader != null) {
                while (canvasBufferedRendererV29.mAllocatedBuffers.size() >= imageReader.getMaxImages()) {
                    canvasBufferedRendererV29.mBufferSignal.await();
                }
                Image acquireNextImage = imageReader.acquireNextImage();
                if (acquireNextImage != null) {
                    HardwareBuffer hardwareBuffer = acquireNextImage.getHardwareBuffer();
                    if (hardwareBuffer != null) {
                        Image put = canvasBufferedRendererV29.mAllocatedBuffers.put(hardwareBuffer, acquireNextImage);
                        if (put != null) {
                            Intrinsics.checkNotNullExpressionValue(put, "put(buffer, image)");
                            canvasBufferedRendererV29.waitAndClose(put);
                        }
                        SyncFenceCompat fenceCompat = canvasBufferedRendererV29.getFenceCompat(acquireNextImage);
                        if (preservedRenderStrategy != null) {
                            preservedRenderStrategy.onRenderComplete(hardwareBuffer, fenceCompat);
                        }
                        if (canvasBufferedRendererV29.isSuccess(intRef.element)) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        consumer.accept(new CanvasBufferedRenderer.RenderResult(hardwareBuffer, fenceCompat, i));
                        if (canvasBufferedRendererV29.mMaxBuffers == 1) {
                            canvasBufferedRendererV29.releaseBuffer(hardwareBuffer, fenceCompat);
                        }
                        if (imageReader.getMaxImages() == 1) {
                            canvasBufferedRendererV29.releaseBuffer(hardwareBuffer, fenceCompat);
                        }
                    } else {
                        canvasBufferedRendererV29.waitAndClose(acquireNextImage);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* access modifiers changed from: private */
    public static final void draw$lambda$6(CanvasBufferedRendererV29 canvasBufferedRendererV29, boolean z, Executor executor, Consumer consumer, float f, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(canvasBufferedRendererV29, "this$0");
        Intrinsics.checkNotNullParameter(executor, "$executor");
        Intrinsics.checkNotNullParameter(consumer, "$callback");
        if (!canvasBufferedRendererV29.isClosed()) {
            ReentrantLock reentrantLock = canvasBufferedRendererV29.mBufferLock;
            reentrantLock.lock();
            try {
                PreservedRenderStrategy preservedRenderStrategy = canvasBufferedRendererV29.mPreservedRenderStrategy;
                if (z && canvasBufferedRendererV29.mMaxBuffers == 1 && preservedRenderStrategy == null) {
                    canvasBufferedRendererV29.closeBuffers();
                    preservedRenderStrategy = Companion.createPreservationStrategy$graphics_core_release(canvasBufferedRendererV29.mPreservationConfig);
                    canvasBufferedRendererV29.mPreservedRenderStrategy = preservedRenderStrategy;
                }
                HardwareRenderer obtainHardwareRenderer = canvasBufferedRendererV29.obtainHardwareRenderer(canvasBufferedRendererV29.obtainImageReader(preservedRenderStrategy));
                obtainHardwareRenderer.setLightSourceAlpha(f, f2);
                obtainHardwareRenderer.setLightSourceGeometry(f3, f4, f5, f6);
                canvasBufferedRendererV29.dispatchRender(executor, obtainHardwareRenderer, preservedRenderStrategy, consumer);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    private final SyncFenceCompat getFenceCompat(Image image) {
        return ImageVerificationHelper.Companion.getFence(image);
    }

    private final boolean isSuccess(int i) {
        if (i == 0 || i == 8) {
            return true;
        }
        return false;
    }

    private final HardwareRenderer obtainHardwareRenderer(ImageReader imageReader) {
        HardwareRenderer hardwareRenderer = this.mHardwareRenderer;
        if (hardwareRenderer != null) {
            return hardwareRenderer;
        }
        HardwareRenderer createHardwareRenderer = createHardwareRenderer(imageReader);
        this.mHardwareRenderer = createHardwareRenderer;
        return createHardwareRenderer;
    }

    private final ImageReader obtainImageReader(PreservedRenderStrategy preservedRenderStrategy) {
        ImageReader imageReader = this.mImageReader;
        if (imageReader != null) {
            return imageReader;
        }
        ImageReader createImageReader = createImageReader(preservedRenderStrategy);
        this.mImageReader = createImageReader;
        return createImageReader;
    }

    private final void recordContent(RenderNode renderNode, Matrix matrix, boolean z) {
        RecordingCanvas beginRecording = this.mRootRenderNode.beginRecording();
        Intrinsics.checkNotNullExpressionValue(beginRecording, "mRootRenderNode.beginRecording()");
        if (z) {
            ReentrantLock reentrantLock = this.mBufferLock;
            reentrantLock.lock();
            try {
                PreservedRenderStrategy preservedRenderStrategy = this.mPreservedRenderStrategy;
                if (preservedRenderStrategy != null) {
                    preservedRenderStrategy.restoreContents(beginRecording);
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
                reentrantLock.unlock();
            }
        } else {
            beginRecording.drawColor(ViewCompat.MEASURED_STATE_MASK, BlendMode.CLEAR);
        }
        beginRecording.save();
        beginRecording.concat(matrix);
        beginRecording.drawRenderNode(renderNode);
        beginRecording.restore();
        this.mRootRenderNode.endRecording();
        this.mPreserveContents = z;
    }

    private final Matrix updateTransform(int i) {
        this.mBufferTransform = i;
        return BufferTransformHintResolver.Companion.configureTransformMatrix$graphics_core_release(this.mTransform, (float) this.mWidth, (float) this.mHeight, i);
    }

    private final void waitAndClose(Image image) {
        SyncFenceCompat fenceCompat = getFenceCompat(image);
        if (fenceCompat != null) {
            fenceCompat.awaitForever();
            fenceCompat.close();
        }
        image.close();
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl, java.lang.AutoCloseable
    public void close() {
        closeBuffers();
        this.mRootRenderNode.discardDisplayList();
        this.mIsReleased.set(true);
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public void draw(CanvasBufferedRenderer.RenderRequest renderRequest, Executor executor, Consumer<CanvasBufferedRenderer.RenderResult> consumer) {
        boolean z;
        Intrinsics.checkNotNullParameter(renderRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(consumer, Constants.METHOD_CALLBACK);
        int transform$graphics_core_release = renderRequest.getTransform$graphics_core_release();
        RenderNode renderNode = this.mContentRoot;
        boolean z2 = false;
        if (renderRequest.getPreserveContents$graphics_core_release() || this.mPreserveContents) {
            z = true;
        } else {
            z = false;
        }
        if (!this.mRootRenderNode.hasDisplayList() || transform$graphics_core_release != this.mBufferTransform || z) {
            z2 = true;
        }
        if (z2 && renderNode != null) {
            recordContent(renderNode, updateTransform(transform$graphics_core_release), renderRequest.getPreserveContents$graphics_core_release());
        }
        executor.execute(new Runnable(renderRequest.getPreserveContents$graphics_core_release(), executor, consumer, this.mAmbientShadowAlpha, this.mSpotShadowAlpha, this.mLightX, this.mLightY, this.mLightZ, this.mLightRadius) { // from class: com.oplus.aiunit.vision.jy2
            public final /* synthetic */ boolean b;
            public final /* synthetic */ Executor c;
            public final /* synthetic */ Consumer d;
            public final /* synthetic */ float e;
            public final /* synthetic */ float f;
            public final /* synthetic */ float g;
            public final /* synthetic */ float h;
            public final /* synthetic */ float i;
            public final /* synthetic */ float j;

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
            }

            @Override // java.lang.Runnable
            public final void run() {
                CanvasBufferedRendererV29.draw$lambda$6(CanvasBufferedRendererV29.this, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
            }
        });
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public boolean isClosed() {
        return this.mIsReleased.get();
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public void releaseBuffer(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        ReentrantLock reentrantLock = this.mBufferLock;
        reentrantLock.lock();
        try {
            Image remove = this.mAllocatedBuffers.remove(hardwareBuffer);
            if (remove != null) {
                ImageVerificationHelper.Companion.setFence(remove, syncFenceCompat);
                remove.close();
            }
            this.mBufferSignal.signal();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public void setContentRoot(RenderNode renderNode) {
        Intrinsics.checkNotNullParameter(renderNode, "renderNode");
        this.mContentRoot = renderNode;
        this.mRootRenderNode.discardDisplayList();
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public void setLightSourceAlpha(float f, float f2) {
        this.mAmbientShadowAlpha = f;
        this.mSpotShadowAlpha = f2;
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public void setLightSourceGeometry(float f, float f2, float f3, float f4) {
        this.mLightX = f;
        this.mLightY = f2;
        this.mLightZ = f3;
        this.mLightRadius = f4;
    }
}
