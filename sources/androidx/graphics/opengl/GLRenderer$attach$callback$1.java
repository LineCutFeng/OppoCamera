package androidx.graphics.opengl;

import android.view.SurfaceHolder;
import androidx.annotation.WorkerThread;
import androidx.graphics.opengl.GLRenderer;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GLRenderer.kt */
@Metadata(d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0017H\u0016J\u0018\u0010 \u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006#"}, d2 = {"androidx/graphics/opengl/GLRenderer$attach$callback$1", "Landroid/view/SurfaceHolder$Callback2;", "detachLatch", "Ljava/util/concurrent/CountDownLatch;", "getDetachLatch", "()Ljava/util/concurrent/CountDownLatch;", "isAttached", "", "()Z", "setAttached", "(Z)V", "renderLatch", "getRenderLatch", "setRenderLatch", "(Ljava/util/concurrent/CountDownLatch;)V", "renderTarget", "Landroidx/graphics/opengl/GLRenderer$RenderTarget;", "getRenderTarget", "()Landroidx/graphics/opengl/GLRenderer$RenderTarget;", "onDetachComplete", "", "surfaceChanged", "holder", "Landroid/view/SurfaceHolder;", "format", "", "width", "height", "surfaceCreated", "surfaceDestroyed", "surfaceRedrawNeeded", "p0", "surfaceRedrawNeededAsync", "drawingFinished", "Ljava/lang/Runnable;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGLRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLRenderer.kt\nandroidx/graphics/opengl/GLRenderer$attach$callback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,750:1\n1#2:751\n*E\n"})
/* loaded from: classes.dex */
public final class GLRenderer$attach$callback$1 implements SurfaceHolder.Callback2 {
    final /* synthetic */ GLRenderer.RenderCallback $renderer;
    final /* synthetic */ GLThread $thread;
    final /* synthetic */ int $token;
    private final CountDownLatch detachLatch = new CountDownLatch(1);
    private boolean isAttached;
    private volatile CountDownLatch renderLatch;
    private final GLRenderer.RenderTarget renderTarget;

    public GLRenderer$attach$callback$1(int i, GLRenderer gLRenderer, SurfaceHolder surfaceHolder, GLThread gLThread, GLRenderer.RenderCallback renderCallback) {
        this.$token = i;
        this.$thread = gLThread;
        this.$renderer = renderCallback;
        this.renderTarget = new GLRenderer.RenderTarget(i, gLRenderer, new Function0<Unit>(surfaceHolder, this) { // from class: androidx.graphics.opengl.GLRenderer$attach$callback$1$renderTarget$1
            final /* synthetic */ SurfaceHolder $holder;
            final /* synthetic */ GLRenderer$attach$callback$1 this$0;

            {
                this.$holder = r1;
                this.this$0 = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            @WorkerThread
            public final void invoke() {
                this.$holder.removeCallback(this.this$0);
                this.this$0.onDetachComplete();
            }
        });
    }

    public final CountDownLatch getDetachLatch() {
        return this.detachLatch;
    }

    public final CountDownLatch getRenderLatch() {
        return this.renderLatch;
    }

    public final GLRenderer.RenderTarget getRenderTarget() {
        return this.renderTarget;
    }

    public final boolean isAttached() {
        return this.isAttached;
    }

    public final void onDetachComplete() {
        this.isAttached = false;
        CountDownLatch countDownLatch = this.renderLatch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        this.detachLatch.countDown();
    }

    public final void setAttached(boolean z) {
        this.isAttached = z;
    }

    public final void setRenderLatch(CountDownLatch countDownLatch) {
        this.renderLatch = countDownLatch;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        if (!this.isAttached) {
            this.$thread.attachSurface(this.$token, surfaceHolder.getSurface(), i2, i3, this.$renderer);
            this.isAttached = true;
        } else {
            GLRenderer.RenderTarget.resize$default(this.renderTarget, i2, i3, null, 4, null);
        }
        GLRenderer.RenderTarget.requestRender$default(this.renderTarget, null, 1, null);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        this.renderTarget.detachInternal$graphics_core_release(true, new Function1<GLRenderer.RenderTarget, Unit>(this) { // from class: androidx.graphics.opengl.GLRenderer$attach$callback$1$surfaceDestroyed$1
            final /* synthetic */ GLRenderer$attach$callback$1 this$0;

            {
                this.this$0 = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GLRenderer.RenderTarget renderTarget) {
                invoke(renderTarget);
                return Unit.INSTANCE;
            }

            public final void invoke(GLRenderer.RenderTarget renderTarget) {
                Intrinsics.checkNotNullParameter(renderTarget, "it");
                this.this$0.onDetachComplete();
            }
        });
        this.detachLatch.await();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "p0");
        if (this.detachLatch.getCount() > 0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.renderLatch = countDownLatch;
            this.renderTarget.requestRender(new Function1<GLRenderer.RenderTarget, Unit>(countDownLatch) { // from class: androidx.graphics.opengl.GLRenderer$attach$callback$1$surfaceRedrawNeeded$1
                final /* synthetic */ CountDownLatch $latch;

                {
                    this.$latch = r1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(GLRenderer.RenderTarget renderTarget) {
                    invoke(renderTarget);
                    return Unit.INSTANCE;
                }

                @WorkerThread
                public final void invoke(GLRenderer.RenderTarget renderTarget) {
                    Intrinsics.checkNotNullParameter(renderTarget, "it");
                    this.$latch.countDown();
                }
            });
            countDownLatch.await();
            this.renderLatch = null;
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        Intrinsics.checkNotNullParameter(runnable, "drawingFinished");
        this.renderTarget.requestRender(new Function1<GLRenderer.RenderTarget, Unit>(runnable) { // from class: androidx.graphics.opengl.GLRenderer$attach$callback$1$surfaceRedrawNeededAsync$1
            final /* synthetic */ Runnable $drawingFinished;

            {
                this.$drawingFinished = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GLRenderer.RenderTarget renderTarget) {
                invoke(renderTarget);
                return Unit.INSTANCE;
            }

            public final void invoke(GLRenderer.RenderTarget renderTarget) {
                Intrinsics.checkNotNullParameter(renderTarget, "it");
                this.$drawingFinished.run();
            }
        });
    }
}
