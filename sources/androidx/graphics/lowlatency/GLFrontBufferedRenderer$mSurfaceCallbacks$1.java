package androidx.graphics.lowlatency;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import com.oplus.aiunit.vision.kf8;
import com.oplus.aiunit.vision.lf8;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GLFrontBufferedRenderer.kt */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¨\u0006\u0013"}, d2 = {"androidx/graphics/lowlatency/GLFrontBufferedRenderer$mSurfaceCallbacks$1", "Landroid/view/SurfaceHolder$Callback2;", "requestDraw", "", "onComplete", "Ljava/lang/Runnable;", "surfaceChanged", "holder", "Landroid/view/SurfaceHolder;", "format", "", "width", "height", "surfaceCreated", "surfaceDestroyed", "p0", "surfaceRedrawNeeded", "surfaceRedrawNeededAsync", "drawingFinished", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGLFrontBufferedRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLFrontBufferedRenderer.kt\nandroidx/graphics/lowlatency/GLFrontBufferedRenderer$mSurfaceCallbacks$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,956:1\n1#2:957\n*E\n"})
/* loaded from: classes.dex */
public final class GLFrontBufferedRenderer$mSurfaceCallbacks$1 implements SurfaceHolder.Callback2 {
    final /* synthetic */ GLFrontBufferedRenderer<T> this$0;

    public GLFrontBufferedRenderer$mSurfaceCallbacks$1(GLFrontBufferedRenderer<T> gLFrontBufferedRenderer) {
        this.this$0 = gLFrontBufferedRenderer;
    }

    /* access modifiers changed from: private */
    public static final void requestDraw$lambda$2(Runnable runnable, GLFrontBufferedRenderer gLFrontBufferedRenderer, GLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1 gLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1) {
        Intrinsics.checkNotNullParameter(runnable, "$onComplete");
        Intrinsics.checkNotNullParameter(gLFrontBufferedRenderer, "this$0");
        Intrinsics.checkNotNullParameter(gLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1, "$eglCallback");
        runnable.run();
        GLFrontBufferedRenderer.access$getMGLRenderer$p(gLFrontBufferedRenderer).unregisterEGLContextCallback(gLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1);
    }

    /* access modifiers changed from: private */
    public static final void surfaceRedrawNeeded$lambda$1(CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(countDownLatch, "$countDownLatch");
        countDownLatch.countDown();
    }

    public final void requestDraw(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "onComplete");
        GLFrameBufferRenderer access$getMMultiBufferedRenderer$p = GLFrontBufferedRenderer.access$getMMultiBufferedRenderer$p(this.this$0);
        if (access$getMMultiBufferedRenderer$p != null) {
            GLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1 gLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1 = new GLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1(runnable, this.this$0);
            GLFrontBufferedRenderer.access$getMGLRenderer$p(this.this$0).registerEGLContextCallback(gLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1);
            access$getMMultiBufferedRenderer$p.render();
            GLFrontBufferedRenderer.access$getMGLRenderer$p(this.this$0).execute(new lf8(0, runnable, this.this$0, gLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1));
            return;
        }
        runnable.run();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        SurfaceView access$getMSurfaceView$p = GLFrontBufferedRenderer.access$getMSurfaceView$p(this.this$0);
        if (access$getMSurfaceView$p != null) {
            this.this$0.update$graphics_core_release(access$getMSurfaceView$p, i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "p0");
        GLFrontBufferedRenderer.detachTargets$graphics_core_release$default(this.this$0, true, null, 2, null);
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "p0");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        requestDraw(new kf8(countDownLatch, 0));
        countDownLatch.await();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        Intrinsics.checkNotNullParameter(runnable, "drawingFinished");
        requestDraw(runnable);
    }
}
