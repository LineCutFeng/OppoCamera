package androidx.graphics.lowlatency;

import android.view.SurfaceHolder;
import com.oplus.aiunit.vision.b21;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LowLatencyCanvasView.kt */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0011"}, d2 = {"androidx/graphics/lowlatency/LowLatencyCanvasView$mSurfaceHolderCallbacks$1", "Landroid/view/SurfaceHolder$Callback2;", "drawAsync", "", "drawingFinished", "Ljava/lang/Runnable;", "surfaceChanged", "holder", "Landroid/view/SurfaceHolder;", "format", "", "width", "height", "surfaceCreated", "surfaceDestroyed", "surfaceRedrawNeeded", "surfaceRedrawNeededAsync", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LowLatencyCanvasView$mSurfaceHolderCallbacks$1 implements SurfaceHolder.Callback2 {
    final /* synthetic */ LowLatencyCanvasView this$0;

    public LowLatencyCanvasView$mSurfaceHolderCallbacks$1(LowLatencyCanvasView lowLatencyCanvasView) {
        this.this$0 = lowLatencyCanvasView;
    }

    private final void drawAsync(Runnable runnable) {
        this.this$0.mRedrawScene.set(true);
        this.this$0.mFrontBufferTarget.set(false);
        this.this$0.mDrawCompleteRunnable.set(runnable);
        SingleBufferedCanvasRenderer singleBufferedCanvasRenderer = this.this$0.mFrontBufferedRenderer;
        if (singleBufferedCanvasRenderer != null) {
            singleBufferedCanvasRenderer.render(Unit.INSTANCE);
        }
    }

    public static final void surfaceRedrawNeeded$lambda$0(CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(countDownLatch, "$latch");
        countDownLatch.countDown();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        this.this$0.update$graphics_core_release(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        LowLatencyCanvasView.releaseInternal$graphics_core_release$default(this.this$0, true, null, 2, null);
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        drawAsync(new b21(countDownLatch, 1));
        countDownLatch.await();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        Intrinsics.checkNotNullParameter(runnable, "drawingFinished");
        drawAsync(runnable);
    }
}
