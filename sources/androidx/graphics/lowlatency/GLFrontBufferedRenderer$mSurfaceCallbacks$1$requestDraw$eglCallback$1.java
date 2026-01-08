package androidx.graphics.lowlatency;

import androidx.graphics.opengl.GLRenderer;
import androidx.graphics.opengl.egl.EGLManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GLFrontBufferedRenderer.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"androidx/graphics/lowlatency/GLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1", "Landroidx/graphics/opengl/GLRenderer$EGLContextCallback;", "onEGLContextCreated", "", "eglManager", "Landroidx/graphics/opengl/egl/EGLManager;", "onEGLContextDestroyed", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1 implements GLRenderer.EGLContextCallback {
    final /* synthetic */ Runnable $onComplete;
    final /* synthetic */ GLFrontBufferedRenderer<T> this$0;

    public GLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1(Runnable runnable, GLFrontBufferedRenderer<T> gLFrontBufferedRenderer) {
        this.$onComplete = runnable;
        this.this$0 = gLFrontBufferedRenderer;
    }

    @Override // androidx.graphics.opengl.GLRenderer.EGLContextCallback
    public void onEGLContextCreated(EGLManager eGLManager) {
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
    }

    @Override // androidx.graphics.opengl.GLRenderer.EGLContextCallback
    public void onEGLContextDestroyed(EGLManager eGLManager) {
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
        this.$onComplete.run();
        this.this$0.mGLRenderer.unregisterEGLContextCallback(this);
    }
}
