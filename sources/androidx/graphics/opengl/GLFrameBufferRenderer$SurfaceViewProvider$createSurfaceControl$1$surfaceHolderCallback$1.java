package androidx.graphics.opengl;

import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import com.oplus.aiunit.vision.bf8;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GLFrameBufferRenderer.kt */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"androidx/graphics/opengl/GLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1", "Landroid/view/SurfaceHolder$Callback2;", "surfaceChanged", "", "holder", "Landroid/view/SurfaceHolder;", "surfaceFormat", "", "width", "height", "surfaceCreated", "surfaceDestroyed", "p0", "surfaceRedrawNeeded", "surfaceRedrawNeededAsync", "drawingFinished", "Ljava/lang/Runnable;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1 implements SurfaceHolder.Callback2 {
    final /* synthetic */ GLFrameBufferRenderer.SurfaceControlProvider.Callback $callback;
    final /* synthetic */ SurfaceView $target;
    final /* synthetic */ GLFrameBufferRenderer.SurfaceViewProvider this$0;

    public GLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1(GLFrameBufferRenderer.SurfaceViewProvider surfaceViewProvider, SurfaceView surfaceView, GLFrameBufferRenderer.SurfaceControlProvider.Callback callback) {
        this.this$0 = surfaceViewProvider;
        this.$target = surfaceView;
        this.$callback = callback;
    }

    /* access modifiers changed from: private */
    public static final void surfaceRedrawNeeded$lambda$0(CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(countDownLatch, "$latch");
        countDownLatch.countDown();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        if (i2 <= 0 || i3 <= 0) {
            String tAG$graphics_core_release = GLFrameBufferRenderer.Companion.getTAG$graphics_core_release();
            Log.w(tAG$graphics_core_release, "Invalid dimensions provided, width and height must be > 0. width: " + i2 + " height: " + i3);
            return;
        }
        this.this$0.createSurfaceControl$graphics_core_release(this.$target, this.$callback);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "p0");
        this.$callback.onSurfaceControlDestroyed();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "p0");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.$callback.requestRender(new bf8(countDownLatch, 0));
        countDownLatch.await();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        Intrinsics.checkNotNullParameter(runnable, "drawingFinished");
        this.$callback.requestRender(runnable);
    }
}
