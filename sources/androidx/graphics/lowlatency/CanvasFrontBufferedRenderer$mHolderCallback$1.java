package androidx.graphics.lowlatency;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.oplus.aiunit.vision.fz2;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CanvasFrontBufferedRenderer.kt */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"androidx/graphics/lowlatency/CanvasFrontBufferedRenderer$mHolderCallback$1", "Landroid/view/SurfaceHolder$Callback2;", "surfaceChanged", "", "holder", "Landroid/view/SurfaceHolder;", "format", "", "width", "height", "surfaceCreated", "p0", "surfaceDestroyed", "surfaceRedrawNeeded", "surfaceRedrawNeededAsync", "drawingFinished", "Ljava/lang/Runnable;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCanvasFrontBufferedRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasFrontBufferedRenderer.kt\nandroidx/graphics/lowlatency/CanvasFrontBufferedRenderer$mHolderCallback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,798:1\n1#2:799\n*E\n"})
/* loaded from: classes.dex */
public final class CanvasFrontBufferedRenderer$mHolderCallback$1 implements SurfaceHolder.Callback2 {
    final /* synthetic */ CanvasFrontBufferedRenderer<T> this$0;

    public CanvasFrontBufferedRenderer$mHolderCallback$1(CanvasFrontBufferedRenderer<T> canvasFrontBufferedRenderer) {
        this.this$0 = canvasFrontBufferedRenderer;
    }

    /* access modifiers changed from: private */
    public static final void surfaceRedrawNeeded$lambda$1(CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(countDownLatch, "$latch");
        countDownLatch.countDown();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        SurfaceView surfaceView = this.this$0.mSurfaceView;
        if (surfaceView != null) {
            this.this$0.update$graphics_core_release(surfaceView, i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "p0");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "p0");
        CanvasFrontBufferedRenderer.releaseInternal$graphics_core_release$default(this.this$0, true, null, 2, null);
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CanvasFrontBufferedRenderer.renderMultiBufferedLayerInternal$graphics_core_release$default(this.this$0, null, new fz2(countDownLatch, 0), 1, null);
        countDownLatch.await();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        Intrinsics.checkNotNullParameter(runnable, "drawingFinished");
        CanvasFrontBufferedRenderer.renderMultiBufferedLayerInternal$graphics_core_release$default(this.this$0, null, runnable, 1, null);
    }
}
