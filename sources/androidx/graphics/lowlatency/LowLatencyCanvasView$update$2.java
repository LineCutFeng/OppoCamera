package androidx.graphics.lowlatency;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import androidx.graphics.lowlatency.LowLatencyCanvasView;
import androidx.graphics.lowlatency.SingleBufferedCanvasRenderer;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.u1c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: LowLatencyCanvasView.kt */
@Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J-\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"androidx/graphics/lowlatency/LowLatencyCanvasView$update$2", "Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer$RenderCallbacks;", "", "hardwareBitmapConfigured", "", "getHardwareBitmapConfigured", "()Z", "setHardwareBitmapConfigured", "(Z)V", "mRenderCount", "", "getMRenderCount", "()I", "setMRenderCount", "(I)V", "onBufferReady", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "syncFenceCompat", "Landroidx/hardware/SyncFenceCompat;", "render", "canvas", "Landroid/graphics/Canvas;", "width", "height", "param", "(Landroid/graphics/Canvas;IILkotlin/Unit;)V", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LowLatencyCanvasView$update$2 implements SingleBufferedCanvasRenderer.RenderCallbacks<Unit> {
    final /* synthetic */ ColorSpace $colorSpace;
    final /* synthetic */ int $dataSpace;
    final /* synthetic */ Ref.ObjectRef<SingleBufferedCanvasRenderer<Unit>> $frontBufferRenderer;
    final /* synthetic */ SurfaceControlCompat $frontBufferSurfaceControl;
    final /* synthetic */ int $transformHint;
    private boolean hardwareBitmapConfigured;
    private int mRenderCount;
    final /* synthetic */ LowLatencyCanvasView this$0;

    public LowLatencyCanvasView$update$2(LowLatencyCanvasView lowLatencyCanvasView, SurfaceControlCompat surfaceControlCompat, Ref.ObjectRef<SingleBufferedCanvasRenderer<Unit>> objectRef, int i, int i2, ColorSpace colorSpace) {
        this.this$0 = lowLatencyCanvasView;
        this.$frontBufferSurfaceControl = surfaceControlCompat;
        this.$frontBufferRenderer = objectRef;
        this.$transformHint = i;
        this.$dataSpace = i2;
        this.$colorSpace = colorSpace;
    }

    /* access modifiers changed from: private */
    public static final void onBufferReady$lambda$0(Bitmap bitmap, LowLatencyCanvasView lowLatencyCanvasView) {
        Intrinsics.checkNotNullParameter(lowLatencyCanvasView, "this$0");
        if (bitmap != null) {
            lowLatencyCanvasView.mSceneBitmap = bitmap;
        }
        lowLatencyCanvasView.hideFrontBuffer();
        lowLatencyCanvasView.invalidate();
    }

    public final boolean getHardwareBitmapConfigured() {
        return this.hardwareBitmapConfigured;
    }

    public final int getMRenderCount() {
        return this.mRenderCount;
    }

    @Override // androidx.graphics.lowlatency.SingleBufferedCanvasRenderer.RenderCallbacks
    public void onBufferReady(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
        boolean z;
        SyncFenceCompat syncFenceCompat2;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        this.this$0.mHardwareBuffer = hardwareBuffer;
        this.this$0.mBufferFence = syncFenceCompat;
        boolean z2 = false;
        if (this.this$0.mPendingRenderCount.compareAndSet(this.mRenderCount, 0) || this.this$0.mPendingRenderCount.get() == 0) {
            this.mRenderCount = 0;
            z = false;
        } else {
            z = true;
        }
        if (this.this$0.mFrontBufferTarget.get() || z) {
            SurfaceControlCompat.Transaction layer = new SurfaceControlCompat.Transaction().setLayer(this.$frontBufferSurfaceControl, Integer.MAX_VALUE);
            SurfaceControlCompat surfaceControlCompat = this.$frontBufferSurfaceControl;
            SingleBufferedCanvasRenderer<Unit> singleBufferedCanvasRenderer = this.$frontBufferRenderer.element;
            if (singleBufferedCanvasRenderer != null && singleBufferedCanvasRenderer.isVisible()) {
                z2 = true;
            }
            if (z2) {
                syncFenceCompat2 = null;
            } else {
                syncFenceCompat2 = syncFenceCompat;
            }
            SurfaceControlCompat.Transaction visibility = SurfaceControlCompat.Transaction.setBuffer$default(layer, surfaceControlCompat, hardwareBuffer, syncFenceCompat2, null, 8, null).setVisibility(this.$frontBufferSurfaceControl, true);
            int i = this.$transformHint;
            if (i != -1) {
                visibility.setBufferTransform(this.$frontBufferSurfaceControl, i);
            }
            if (LowLatencyCanvasView.Companion.isAndroidUPlus()) {
                visibility.setDataSpace(this.$frontBufferSurfaceControl, this.$dataSpace);
            }
            LowLatencyCanvasView.Callback callback = this.this$0.mCallback;
            if (callback != null) {
                callback.onFrontBufferedLayerRenderComplete(this.$frontBufferSurfaceControl, visibility);
            }
            visibility.commit();
            if (syncFenceCompat != null) {
                syncFenceCompat.close();
            }
            SingleBufferedCanvasRenderer<Unit> singleBufferedCanvasRenderer2 = this.$frontBufferRenderer.element;
            if (singleBufferedCanvasRenderer2 != null) {
                singleBufferedCanvasRenderer2.setVisible(true);
            }
        } else {
            if (syncFenceCompat != null) {
                syncFenceCompat.awaitForever();
            }
            if (!this.hardwareBitmapConfigured || LowLatencyCanvasView.Companion.getUpdatedWrappedHardwareBufferRequired()) {
                this.hardwareBitmapConfigured = true;
                bitmap = Bitmap.wrapHardwareBuffer(hardwareBuffer, this.$colorSpace);
            } else {
                bitmap = null;
            }
            LowLatencyCanvasView lowLatencyCanvasView = this.this$0;
            lowLatencyCanvasView.post(new u1c(0, bitmap, lowLatencyCanvasView));
        }
        Runnable runnable = (Runnable) this.this$0.mDrawCompleteRunnable.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void setHardwareBitmapConfigured(boolean z) {
        this.hardwareBitmapConfigured = z;
    }

    public final void setMRenderCount(int i) {
        this.mRenderCount = i;
    }

    public void render(Canvas canvas, int i, int i2, Unit unit) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(unit, "param");
        if (this.this$0.mRedrawScene.getAndSet(false)) {
            LowLatencyCanvasView.Callback callback = this.this$0.mCallback;
            if (callback != null) {
                callback.onRedrawRequested(canvas, i, i2);
                return;
            }
            return;
        }
        this.mRenderCount++;
        LowLatencyCanvasView.Callback callback2 = this.this$0.mCallback;
        if (callback2 != null) {
            callback2.onDrawFrontBufferedLayer(canvas, i, i2);
        }
    }
}
