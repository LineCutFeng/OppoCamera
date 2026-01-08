package androidx.graphics.lowlatency;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Display;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.graphics.CanvasBufferedRenderer;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.graphics.utils.HandlerThreadExecutor;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.a21;
import com.oplus.aiunit.vision.s1c;
import com.oplus.aiunit.vision.t1c;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LowLatencyCanvasView.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014*\u0001)\b\u0007\u0018\u0000 W2\u00020\u0001:\u0002VWB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010/\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u001c\u0010/\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u001a\u0010/\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00104\u001a\u00020\u0007H\u0016J$\u0010/\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00104\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000103H\u0016J\"\u0010/\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0007H\u0016J!\u00107\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u0001012\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001709H\bJ\u0006\u0010:\u001a\u00020\u0017J\u0006\u0010;\u001a\u00020\u0017J\u0006\u0010<\u001a\u00020\u0017J\u000e\u0010=\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u0013J\b\u0010?\u001a\u00020\u0017H\u0002J\b\u0010@\u001a\u00020'H\u0002J\b\u0010A\u001a\u00020\u0017H\u0014J\u0010\u0010B\u001a\u00020\u00172\u0006\u0010C\u001a\u00020DH\u0014J0\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u00020'2\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0007H\u0014J)\u0010K\u001a\u00020\u00172\b\b\u0002\u0010L\u001a\u00020'2\u0010\b\u0002\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u000109H\u0000¢\u0006\u0002\bNJ\u0006\u0010O\u001a\u00020\u0017J\u0010\u0010P\u001a\u00020\u00172\b\u0010Q\u001a\u0004\u0018\u00010\fJ\b\u0010R\u001a\u00020\u0017H\u0002J\b\u0010S\u001a\u00020'H\u0002J\u001d\u0010T\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0007H\u0000¢\u0006\u0002\bUR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u00020)X\u0004¢\u0006\u0004\n\u0002\u0010*R\u000e\u0010+\u001a\u00020,X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Landroidx/graphics/lowlatency/LowLatencyCanvasView;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBufferFence", "Landroidx/hardware/SyncFenceCompat;", "mCallback", "Landroidx/graphics/lowlatency/LowLatencyCanvasView$Callback;", "mClearPending", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mColorSpace", "Landroid/graphics/ColorSpace;", "mDrawCompleteRunnable", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/lang/Runnable;", "mFrontBufferTarget", "mFrontBufferedRenderer", "Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer;", "", "mFrontBufferedSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "mHandlerThread", "Landroidx/graphics/utils/HandlerThreadExecutor;", "mHardwareBuffer", "Landroid/hardware/HardwareBuffer;", "mHeight", "mInverseTransform", "Landroid/graphics/Matrix;", "mPendingRenderCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "mRedrawScene", "mSceneBitmap", "Landroid/graphics/Bitmap;", "mSceneBitmapDrawn", "", "mSurfaceHolderCallbacks", "androidx/graphics/lowlatency/LowLatencyCanvasView$mSurfaceHolderCallbacks$1", "Landroidx/graphics/lowlatency/LowLatencyCanvasView$mSurfaceHolderCallbacks$1;", "mSurfaceView", "Landroid/view/SurfaceView;", "mTransform", "mWidth", "addView", "child", "Landroid/view/View;", "params", "Landroid/view/ViewGroup$LayoutParams;", "index", "width", "height", "addViewInternal", "block", "Lkotlin/Function0;", TrackHelper.KEY_CANCEL, IndexProtocol.METHOD_CLEAR, "commit", "execute", "runnable", "hideFrontBuffer", "isRenderingToFrontBuffer", "onAttachedToWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onLayout", "changed", "l", "t", "r", "b", "releaseInternal", "cancelPending", "onReleaseCallback", "releaseInternal$graphics_core_release", "renderFrontBufferedLayer", "setRenderCallback", Constants.METHOD_CALLBACK, "showFrontBuffer", "supportsWideColorGamut", IndexProtocol.METHOD_UPDATE, "update$graphics_core_release", "Callback", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLowLatencyCanvasView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LowLatencyCanvasView.kt\nandroidx/graphics/lowlatency/LowLatencyCanvasView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,695:1\n594#1,8:697\n594#1,8:705\n594#1,8:713\n594#1,8:721\n594#1,8:729\n1#2:696\n*S KotlinDebug\n*F\n+ 1 LowLatencyCanvasView.kt\nandroidx/graphics/lowlatency/LowLatencyCanvasView\n*L\n573#1:697,8\n577#1:705,8\n581#1:713,8\n585#1:721,8\n589#1:729,8\n*E\n"})
/* loaded from: classes.dex */
public final class LowLatencyCanvasView extends ViewGroup {
    private static final Companion Companion;
    private static final boolean isEmulator;
    private static final boolean updatedWrappedHardwareBufferRequired;
    private SyncFenceCompat mBufferFence;
    private Callback mCallback;
    private final AtomicBoolean mClearPending;
    private ColorSpace mColorSpace;
    private final AtomicReference<Runnable> mDrawCompleteRunnable;
    private final AtomicBoolean mFrontBufferTarget;
    private SingleBufferedCanvasRenderer<Unit> mFrontBufferedRenderer;
    private SurfaceControlCompat mFrontBufferedSurfaceControl;
    private final HandlerThreadExecutor mHandlerThread;
    private HardwareBuffer mHardwareBuffer;
    private int mHeight;
    private final Matrix mInverseTransform;
    private final AtomicInteger mPendingRenderCount;
    private final AtomicBoolean mRedrawScene;
    private Bitmap mSceneBitmap;
    private boolean mSceneBitmapDrawn;
    private final LowLatencyCanvasView$mSurfaceHolderCallbacks$1 mSurfaceHolderCallbacks;
    private final SurfaceView mSurfaceView;
    private int mTransform;
    private int mWidth;

    /* compiled from: LowLatencyCanvasView.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H'J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0017J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H'ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Landroidx/graphics/lowlatency/LowLatencyCanvasView$Callback;", "", "onDrawFrontBufferedLayer", "", "canvas", "Landroid/graphics/Canvas;", "width", "", "height", "onFrontBufferedLayerRenderComplete", "frontBufferedLayerSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "transaction", "Landroidx/graphics/surface/SurfaceControlCompat$Transaction;", "onRedrawRequested", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface Callback {

        /* compiled from: LowLatencyCanvasView.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class DefaultImpls {
            @WorkerThread
            @Deprecated
            public static void onFrontBufferedLayerRenderComplete(Callback callback, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction) {
                Intrinsics.checkNotNullParameter(surfaceControlCompat, "frontBufferedLayerSurfaceControl");
                Intrinsics.checkNotNullParameter(transaction, "transaction");
                Callback.super.onFrontBufferedLayerRenderComplete(surfaceControlCompat, transaction);
            }
        }

        @WorkerThread
        void onDrawFrontBufferedLayer(Canvas canvas, int i, int i2);

        @WorkerThread
        default void onFrontBufferedLayerRenderComplete(SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction) {
            Intrinsics.checkNotNullParameter(surfaceControlCompat, "frontBufferedLayerSurfaceControl");
            Intrinsics.checkNotNullParameter(transaction, "transaction");
        }

        @WorkerThread
        void onRedrawRequested(Canvas canvas, int i, int i2);
    }

    /* compiled from: LowLatencyCanvasView.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Landroidx/graphics/lowlatency/LowLatencyCanvasView$Companion;", "", "()V", "isAndroidUPlus", "", "()Z", "isEmulator", "updatedWrappedHardwareBufferRequired", "getUpdatedWrappedHardwareBufferRequired", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getUpdatedWrappedHardwareBufferRequired() {
            return LowLatencyCanvasView.updatedWrappedHardwareBufferRequired;
        }

        public final boolean isAndroidUPlus() {
            if (Build.VERSION.SDK_INT >= 34) {
                return true;
            }
            return false;
        }

        public final boolean isEmulator() {
            return LowLatencyCanvasView.isEmulator;
        }

        private Companion() {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0088, code lost:
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r1, "generic", false, 2, null) == false) goto L_0x008a;
     */
    static {
        /*
            androidx.graphics.lowlatency.LowLatencyCanvasView$Companion r0 = new androidx.graphics.lowlatency.LowLatencyCanvasView$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.graphics.lowlatency.LowLatencyCanvasView.Companion = r0
            java.lang.String r1 = android.os.Build.FINGERPRINT
            java.lang.String r2 = "FINGERPRINT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r3 = "generic"
            boolean r4 = kotlin.text.StringsKt.K(r1, r3)
            r5 = 0
            r6 = 1
            if (r4 != 0) goto L_0x0095
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r4 = "unknown"
            boolean r4 = kotlin.text.StringsKt.K(r1, r4)
            if (r4 != 0) goto L_0x0095
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r2 = "emulator"
            boolean r1 = kotlin.text.StringsKt.e(r1, r2)
            if (r1 != 0) goto L_0x0095
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r2 = "MODEL"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r4 = "google_sdk"
            boolean r7 = kotlin.text.StringsKt.e(r1, r4)
            if (r7 != 0) goto L_0x0095
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r7 = "sdk_gphone64"
            boolean r7 = kotlin.text.StringsKt.e(r1, r7)
            if (r7 != 0) goto L_0x0095
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r7 = "Emulator"
            boolean r7 = kotlin.text.StringsKt.e(r1, r7)
            if (r7 != 0) goto L_0x0095
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r2 = "Android SDK built for"
            boolean r1 = kotlin.text.StringsKt.e(r1, r2)
            if (r1 != 0) goto L_0x0095
            java.lang.String r1 = android.os.Build.MANUFACTURER
            java.lang.String r2 = "MANUFACTURER"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r2 = "Genymotion"
            boolean r1 = kotlin.text.StringsKt.e(r1, r2)
            if (r1 != 0) goto L_0x0095
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r2 = "BRAND"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            boolean r1 = kotlin.text.StringsKt.K(r1, r3)
            if (r1 == 0) goto L_0x008a
            java.lang.String r1 = android.os.Build.DEVICE
            java.lang.String r2 = "DEVICE"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            boolean r1 = kotlin.text.StringsKt.K(r1, r3)
            if (r1 != 0) goto L_0x0095
        L_0x008a:
            java.lang.String r1 = android.os.Build.PRODUCT
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r1 == 0) goto L_0x0093
            goto L_0x0095
        L_0x0093:
            r1 = r5
            goto L_0x0096
        L_0x0095:
            r1 = r6
        L_0x0096:
            androidx.graphics.lowlatency.LowLatencyCanvasView.isEmulator = r1
            boolean r0 = r0.isAndroidUPlus()
            if (r0 != 0) goto L_0x00a1
            if (r1 == 0) goto L_0x00a1
            r5 = r6
        L_0x00a1:
            androidx.graphics.lowlatency.LowLatencyCanvasView.updatedWrappedHardwareBufferRequired = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.lowlatency.LowLatencyCanvasView.<clinit>():void");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LowLatencyCanvasView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void addViewInternal(View view, Function0<Unit> function0) {
        if (view == this.mSurfaceView) {
            function0.invoke();
            return;
        }
        throw new IllegalStateException("LowLatencyCanvasView does not accept arbitrary child Views");
    }

    public static final void commit$lambda$5(LowLatencyCanvasView lowLatencyCanvasView) {
        Intrinsics.checkNotNullParameter(lowLatencyCanvasView, "this$0");
        HardwareBuffer hardwareBuffer = lowLatencyCanvasView.mHardwareBuffer;
        if (hardwareBuffer != null) {
            SyncFenceCompat syncFenceCompat = lowLatencyCanvasView.mBufferFence;
            if (syncFenceCompat != null) {
                syncFenceCompat.awaitForever();
            }
            lowLatencyCanvasView.post(new s1c(0, lowLatencyCanvasView, Bitmap.wrapHardwareBuffer(hardwareBuffer, lowLatencyCanvasView.mColorSpace)));
        }
    }

    public static final void commit$lambda$5$lambda$4(LowLatencyCanvasView lowLatencyCanvasView, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(lowLatencyCanvasView, "this$0");
        lowLatencyCanvasView.mSceneBitmap = bitmap;
        lowLatencyCanvasView.hideFrontBuffer();
        lowLatencyCanvasView.invalidate();
    }

    public final void hideFrontBuffer() {
        this.mSurfaceView.setTranslationX((float) getWidth());
        this.mSurfaceView.setTranslationY((float) getHeight());
        SingleBufferedCanvasRenderer<Unit> singleBufferedCanvasRenderer = this.mFrontBufferedRenderer;
        if (singleBufferedCanvasRenderer != null) {
            singleBufferedCanvasRenderer.setVisible(false);
        }
    }

    private final boolean isRenderingToFrontBuffer() {
        if (this.mFrontBufferTarget.get() || this.mPendingRenderCount.get() != 0) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.LowLatencyCanvasView */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void releaseInternal$graphics_core_release$default(LowLatencyCanvasView lowLatencyCanvasView, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        lowLatencyCanvasView.releaseInternal$graphics_core_release(z, function0);
    }

    public static final void setRenderCallback$lambda$6(LowLatencyCanvasView lowLatencyCanvasView, Callback callback) {
        Intrinsics.checkNotNullParameter(lowLatencyCanvasView, "this$0");
        lowLatencyCanvasView.mCallback = callback;
    }

    private final void showFrontBuffer() {
        this.mSurfaceView.setTranslationX(0.0f);
        this.mSurfaceView.setTranslationY(0.0f);
    }

    private final boolean supportsWideColorGamut() {
        Display display = getDisplay();
        if (display == null || !display.isWideColorGamut()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (view == this.mSurfaceView) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("LowLatencyCanvasView does not accept arbitrary child Views");
    }

    public final void cancel() {
        if (this.mFrontBufferTarget.compareAndSet(true, false)) {
            this.mPendingRenderCount.set(0);
            SingleBufferedCanvasRenderer<Unit> singleBufferedCanvasRenderer = this.mFrontBufferedRenderer;
            if (singleBufferedCanvasRenderer != null) {
                singleBufferedCanvasRenderer.cancelPending();
            }
            hideFrontBuffer();
        }
    }

    public final void clear() {
        this.mClearPending.set(true);
        SingleBufferedCanvasRenderer<Unit> singleBufferedCanvasRenderer = this.mFrontBufferedRenderer;
        if (singleBufferedCanvasRenderer != null) {
            singleBufferedCanvasRenderer.cancelPending();
            singleBufferedCanvasRenderer.clear(new Function0<Unit>(this) { // from class: androidx.graphics.lowlatency.LowLatencyCanvasView$clear$1$1
                final /* synthetic */ LowLatencyCanvasView this$0;

                {
                    this.this$0 = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.mClearPending.set(false);
                }
            });
        }
        hideFrontBuffer();
        invalidate();
    }

    public final void commit() {
        this.mFrontBufferTarget.set(false);
        if (isRenderingToFrontBuffer()) {
            return;
        }
        if (this.mSceneBitmap == null) {
            this.mHandlerThread.execute(new a21(this, 1));
            return;
        }
        hideFrontBuffer();
        invalidate();
    }

    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.mHandlerThread.execute(runnable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        if (supportsWideColorGamut() && (context instanceof Activity) && Companion.isAndroidUPlus()) {
            ((Activity) context).getWindow().setColorMode(1);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        Bitmap bitmap = this.mSceneBitmap;
        if (this.mClearPending.get() || isRenderingToFrontBuffer() || bitmap == null) {
            z = false;
        } else {
            canvas.save();
            canvas.setMatrix(this.mInverseTransform);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
            z = true;
        }
        this.mSceneBitmapDrawn = z;
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.mSurfaceView.layout(i, i2, i3, i4);
    }

    public final void releaseInternal$graphics_core_release(boolean z, Function0<Unit> function0) {
        SingleBufferedCanvasRenderer<Unit> singleBufferedCanvasRenderer = this.mFrontBufferedRenderer;
        if (singleBufferedCanvasRenderer != null) {
            SurfaceControlCompat surfaceControlCompat = this.mFrontBufferedSurfaceControl;
            HardwareBuffer hardwareBuffer = this.mHardwareBuffer;
            SyncFenceCompat syncFenceCompat = this.mBufferFence;
            Bitmap bitmap = this.mSceneBitmap;
            this.mFrontBufferedSurfaceControl = null;
            this.mFrontBufferedRenderer = null;
            this.mSceneBitmap = null;
            this.mWidth = -1;
            this.mHeight = -1;
            this.mTransform = -1;
            this.mHardwareBuffer = null;
            this.mBufferFence = null;
            this.mSceneBitmapDrawn = false;
            singleBufferedCanvasRenderer.release(z, new Function0<Unit>(surfaceControlCompat, function0, hardwareBuffer, syncFenceCompat, bitmap) { // from class: androidx.graphics.lowlatency.LowLatencyCanvasView$releaseInternal$1
                final /* synthetic */ Bitmap $bitmap;
                final /* synthetic */ SyncFenceCompat $bufferFence;
                final /* synthetic */ SurfaceControlCompat $frontBufferedLayerSurfaceControl;
                final /* synthetic */ HardwareBuffer $hardwareBuffer;
                final /* synthetic */ Function0<Unit> $onReleaseCallback;

                {
                    this.$frontBufferedLayerSurfaceControl = r1;
                    this.$onReleaseCallback = r2;
                    this.$hardwareBuffer = r3;
                    this.$bufferFence = r4;
                    this.$bitmap = r5;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    SurfaceControlCompat surfaceControlCompat2 = this.$frontBufferedLayerSurfaceControl;
                    boolean z2 = false;
                    if (surfaceControlCompat2 != null && surfaceControlCompat2.isValid()) {
                        z2 = true;
                    }
                    if (z2) {
                        SurfaceControlCompat.Transaction transaction = new SurfaceControlCompat.Transaction();
                        transaction.reparent(this.$frontBufferedLayerSurfaceControl, (SurfaceControlCompat) null);
                        transaction.commit();
                        transaction.close();
                        this.$frontBufferedLayerSurfaceControl.release();
                    }
                    Function0<Unit> function02 = this.$onReleaseCallback;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    HardwareBuffer hardwareBuffer2 = this.$hardwareBuffer;
                    if (hardwareBuffer2 != null && !hardwareBuffer2.isClosed()) {
                        this.$hardwareBuffer.close();
                    }
                    SyncFenceCompat syncFenceCompat2 = this.$bufferFence;
                    if (syncFenceCompat2 != null && syncFenceCompat2.isValid()) {
                        this.$bufferFence.close();
                    }
                    Bitmap bitmap2 = this.$bitmap;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                }
            });
        }
    }

    public final void renderFrontBufferedLayer() {
        this.mFrontBufferTarget.set(true);
        this.mPendingRenderCount.incrementAndGet();
        SingleBufferedCanvasRenderer<Unit> singleBufferedCanvasRenderer = this.mFrontBufferedRenderer;
        if (singleBufferedCanvasRenderer != null) {
            singleBufferedCanvasRenderer.render(Unit.INSTANCE);
        }
        showFrontBuffer();
        if (this.mSceneBitmapDrawn) {
            invalidate();
        }
    }

    public final void setRenderCallback(Callback callback) {
        this.mHandlerThread.execute(new t1c(0, this, callback));
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.graphics.lowlatency.SingleBufferedCanvasRenderer<kotlin.Unit>, T, androidx.graphics.lowlatency.SingleBufferedCanvasRenderer] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void update$graphics_core_release(int r23, int r24) {
        /*
        // Method dump skipped, instructions count: 234
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.lowlatency.LowLatencyCanvasView.update$graphics_core_release(int, int):void");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LowLatencyCanvasView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ LowLatencyCanvasView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LowLatencyCanvasView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mHandlerThread = new HandlerThreadExecutor("LowLatencyCanvasThread");
        this.mWidth = -1;
        this.mHeight = -1;
        this.mTransform = -1;
        this.mFrontBufferTarget = new AtomicBoolean(false);
        this.mClearPending = new AtomicBoolean(false);
        this.mRedrawScene = new AtomicBoolean(false);
        this.mPendingRenderCount = new AtomicInteger(0);
        this.mDrawCompleteRunnable = new AtomicReference<>();
        this.mInverseTransform = new Matrix();
        this.mColorSpace = CanvasBufferedRenderer.Companion.getDefaultColorSpace();
        LowLatencyCanvasView$mSurfaceHolderCallbacks$1 lowLatencyCanvasView$mSurfaceHolderCallbacks$1 = new LowLatencyCanvasView$mSurfaceHolderCallbacks$1(this);
        this.mSurfaceHolderCallbacks = lowLatencyCanvasView$mSurfaceHolderCallbacks$1;
        setWillNotDraw(false);
        SurfaceView surfaceView = new SurfaceView(context);
        surfaceView.setZOrderOnTop(true);
        surfaceView.getHolder().addCallback(lowLatencyCanvasView$mSurfaceHolderCallbacks$1);
        this.mSurfaceView = surfaceView;
        hideFrontBuffer();
        addView(surfaceView);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (view == this.mSurfaceView) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("LowLatencyCanvasView does not accept arbitrary child Views");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        if (view == this.mSurfaceView) {
            super.addView(view, i, i2);
            return;
        }
        throw new IllegalStateException("LowLatencyCanvasView does not accept arbitrary child Views");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (view == this.mSurfaceView) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("LowLatencyCanvasView does not accept arbitrary child Views");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view == this.mSurfaceView) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("LowLatencyCanvasView does not accept arbitrary child Views");
    }
}
