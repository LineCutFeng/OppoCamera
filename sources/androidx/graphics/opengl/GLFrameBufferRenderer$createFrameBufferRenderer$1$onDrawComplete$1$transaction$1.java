package androidx.graphics.opengl;

import androidx.graphics.opengl.GLFrameBufferRenderer;
import androidx.hardware.SyncFenceCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GLFrameBufferRenderer.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "releaseFence", "Landroidx/hardware/SyncFenceCompat;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GLFrameBufferRenderer$createFrameBufferRenderer$1$onDrawComplete$1$transaction$1 extends Lambda implements Function1<SyncFenceCompat, Unit> {
    final /* synthetic */ GLFrameBufferRenderer.Callback $callback;
    final /* synthetic */ FrameBuffer $frameBuffer;
    final /* synthetic */ FrameBufferPool $frameBufferPool;
    final /* synthetic */ GLFrameBufferRenderer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GLFrameBufferRenderer$createFrameBufferRenderer$1$onDrawComplete$1$transaction$1(GLFrameBufferRenderer gLFrameBufferRenderer, FrameBufferPool frameBufferPool, FrameBuffer frameBuffer, GLFrameBufferRenderer.Callback callback) {
        super(1);
        this.this$0 = gLFrameBufferRenderer;
        this.$frameBufferPool = frameBufferPool;
        this.$frameBuffer = frameBuffer;
        this.$callback = callback;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(GLFrameBufferRenderer.Callback callback, FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(frameBuffer, "$frameBuffer");
        Intrinsics.checkNotNullParameter(syncFenceCompat, "$releaseFence");
        callback.onBufferReleased(frameBuffer, syncFenceCompat);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SyncFenceCompat syncFenceCompat) {
        invoke(syncFenceCompat);
        return Unit.INSTANCE;
    }

    public final void invoke(SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(syncFenceCompat, "releaseFence");
        if (this.this$0.mGLRenderer.isRunning()) {
            this.this$0.mGLRenderer.execute(new Runnable(this.$frameBuffer, syncFenceCompat) { // from class: androidx.graphics.opengl.a
                public final /* synthetic */ FrameBuffer b;
                public final /* synthetic */ SyncFenceCompat c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    GLFrameBufferRenderer$createFrameBufferRenderer$1$onDrawComplete$1$transaction$1.a(GLFrameBufferRenderer.Callback.this, this.b, this.c);
                }
            });
        }
        if (this.this$0.mMaxBuffers > 1 || this.$frameBufferPool.isClosed()) {
            this.$frameBufferPool.release(this.$frameBuffer, syncFenceCompat);
        }
    }
}
