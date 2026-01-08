package androidx.graphics.opengl;

import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.graphics.lowlatency.BufferInfo;
import androidx.graphics.lowlatency.BufferTransformHintResolver;
import androidx.graphics.lowlatency.BufferTransformer;
import androidx.graphics.opengl.FrameBufferPool;
import androidx.graphics.opengl.FrameBufferRenderer;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import androidx.graphics.opengl.GLRenderer;
import androidx.graphics.opengl.egl.EGLManager;
import androidx.graphics.opengl.egl.EGLSpec;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GLFrameBufferRenderer.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\u001a\b\u0007\u0018\u0000 J2\u00020\u0001:\u0006HIJKLMBA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ5\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020%2\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\b6J'\u00107\u001a\u0002082\u0006\u00109\u001a\u00020 2\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010;H\u0000¢\u0006\u0002\b<J\u0019\u0010=\u001a\u0002082\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?H\u0000¢\u0006\u0002\b@J\u000e\u0010A\u001a\u0002082\u0006\u0010B\u001a\u00020?J\u0006\u0010C\u001a\u00020 J\"\u0010D\u001a\u0002082\u0006\u00109\u001a\u00020 2\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010;H\u0007J\u0006\u0010F\u001a\u000208J\u0006\u0010G\u001a\u000208R\u0017\u0010\u0010\u001a\u00020\u00078F¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u001aX\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b'\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010(\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\u00020\t8F¢\u0006\f\u0012\u0004\b,\u0010\u0012\u001a\u0004\b-\u0010.¨\u0006N"}, d2 = {"Landroidx/graphics/opengl/GLFrameBufferRenderer;", "", "surfaceControlProvider", "Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider;", Constants.METHOD_CALLBACK, "Landroidx/graphics/opengl/GLFrameBufferRenderer$Callback;", "mFormat", "", "mUsage", "", "mMaxBuffers", "mSyncStrategy", "Landroidx/graphics/opengl/SyncStrategy;", "glRenderer", "Landroidx/graphics/opengl/GLRenderer;", "(Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider;Landroidx/graphics/opengl/GLFrameBufferRenderer$Callback;IJILandroidx/graphics/opengl/SyncStrategy;Landroidx/graphics/opengl/GLRenderer;)V", "bufferFormat", "getBufferFormat$annotations", "()V", "getBufferFormat", "()I", "getGLRenderer", "()Landroidx/graphics/opengl/GLRenderer;", "mBufferPool", "Landroidx/graphics/opengl/FrameBufferPool;", "mContextCallbacks", "androidx/graphics/opengl/GLFrameBufferRenderer$mContextCallbacks$1", "Landroidx/graphics/opengl/GLFrameBufferRenderer$mContextCallbacks$1;", "mCurrentFrameBuffer", "Landroidx/graphics/opengl/FrameBuffer;", "mGLRenderer", "mIsManagingGLRenderer", "", "mIsReleased", "mRenderTarget", "Landroidx/graphics/opengl/GLRenderer$RenderTarget;", "mSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "maxBuffers", "getMaxBuffers", "syncStrategy", "getSyncStrategy", "()Landroidx/graphics/opengl/SyncStrategy;", "usageFlags", "getUsageFlags$annotations", "getUsageFlags", "()J", "createFrameBufferRenderer", "Landroidx/graphics/opengl/FrameBufferRenderer;", "surfaceControl", "inverseTransform", "bufferTransformer", "Landroidx/graphics/lowlatency/BufferTransformer;", "frameBufferPool", "createFrameBufferRenderer$graphics_core_release", "detachTargets", "", "cancelPending", "onReleaseComplete", "Lkotlin/Function0;", "detachTargets$graphics_core_release", "drawAsync", "onComplete", "Ljava/lang/Runnable;", "drawAsync$graphics_core_release", "execute", "runnable", "isValid", "release", "onReleaseCallback", "releaseFrameBuffer", "render", "Builder", "Callback", "Companion", "DefaultSurfaceControlProvider", "SurfaceControlProvider", "SurfaceViewProvider", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGLFrameBufferRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLFrameBufferRenderer.kt\nandroidx/graphics/opengl/GLFrameBufferRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"})
/* loaded from: classes.dex */
public final class GLFrameBufferRenderer {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "GLFrameBufferRenderer";
    private FrameBufferPool mBufferPool;
    private final GLFrameBufferRenderer$mContextCallbacks$1 mContextCallbacks;
    private FrameBuffer mCurrentFrameBuffer;
    private final int mFormat;
    private final GLRenderer mGLRenderer;
    private final boolean mIsManagingGLRenderer;
    private boolean mIsReleased;
    private final int mMaxBuffers;
    private GLRenderer.RenderTarget mRenderTarget;
    private SurfaceControlCompat mSurfaceControl;
    private final SyncStrategy mSyncStrategy;
    private final long mUsage;
    private final SurfaceControlProvider surfaceControlProvider;

    /* compiled from: GLFrameBufferRenderer.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0017J*\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0017J0\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H'ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Landroidx/graphics/opengl/GLFrameBufferRenderer$Callback;", "", "onBufferReleased", "", "frameBuffer", "Landroidx/graphics/opengl/FrameBuffer;", "releaseFence", "Landroidx/hardware/SyncFenceCompat;", "onDrawComplete", "targetSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "transaction", "Landroidx/graphics/surface/SurfaceControlCompat$Transaction;", "syncFence", "onDrawFrame", "eglManager", "Landroidx/graphics/opengl/egl/EGLManager;", "width", "", "height", "bufferInfo", "Landroidx/graphics/lowlatency/BufferInfo;", "transform", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface Callback {
        @WorkerThread
        default void onBufferReleased(FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat) {
            Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
        }

        @WorkerThread
        default void onDrawComplete(SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction, FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat) {
            Intrinsics.checkNotNullParameter(surfaceControlCompat, "targetSurfaceControl");
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
        }

        @WorkerThread
        void onDrawFrame(EGLManager eGLManager, int i, int i2, BufferInfo bufferInfo, float[] fArr);
    }

    /* compiled from: GLFrameBufferRenderer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/graphics/opengl/GLFrameBufferRenderer$Companion;", "", "()V", "TAG", "", "getTAG$graphics_core_release", "()Ljava/lang/String;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG$graphics_core_release() {
            return GLFrameBufferRenderer.TAG;
        }

        private Companion() {
        }
    }

    /* compiled from: GLFrameBufferRenderer.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0001\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider;", "", "createSurfaceControl", "", Constants.METHOD_CALLBACK, "Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider$Callback;", "release", "Callback", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface SurfaceControlProvider {

        /* compiled from: GLFrameBufferRenderer.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\u0003H&J\u0014\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider$Callback;", "", "onSurfaceControlCreated", "", "surfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "width", "", "height", "bufferTransformer", "Landroidx/graphics/lowlatency/BufferTransformer;", "inverseTransform", "onSurfaceControlDestroyed", "requestRender", "renderComplete", "Ljava/lang/Runnable;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public interface Callback {
            static /* synthetic */ void requestRender$default(Callback callback, Runnable runnable, int i, Object obj) {
                if (obj == null) {
                    if ((i & 1) != 0) {
                        runnable = null;
                    }
                    callback.requestRender(runnable);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestRender");
            }

            void onSurfaceControlCreated(SurfaceControlCompat surfaceControlCompat, int i, int i2, BufferTransformer bufferTransformer, int i3);

            void onSurfaceControlDestroyed();

            void requestRender(Runnable runnable);
        }

        void createSurfaceControl(Callback callback);

        void release();
    }

    /* compiled from: GLFrameBufferRenderer.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0010J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceViewProvider;", "Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider;", "surfaceView", "Landroid/view/SurfaceView;", "(Landroid/view/SurfaceView;)V", "mSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "mSurfaceControlCallback", "Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider$Callback;", "mSurfaceHolderCallback", "Landroid/view/SurfaceHolder$Callback2;", "mTransformResolver", "Landroidx/graphics/lowlatency/BufferTransformHintResolver;", "createSurfaceControl", "", Constants.METHOD_CALLBACK, "createSurfaceControl$graphics_core_release", "release", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class SurfaceViewProvider implements SurfaceControlProvider {
        private SurfaceControlCompat mSurfaceControl;
        private SurfaceControlProvider.Callback mSurfaceControlCallback;
        private SurfaceHolder.Callback2 mSurfaceHolderCallback;
        private final BufferTransformHintResolver mTransformResolver = new BufferTransformHintResolver();
        private SurfaceView surfaceView;

        public SurfaceViewProvider(SurfaceView surfaceView) {
            this.surfaceView = surfaceView;
        }

        @Override // androidx.graphics.opengl.GLFrameBufferRenderer.SurfaceControlProvider
        public void createSurfaceControl(SurfaceControlProvider.Callback callback) {
            Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
            SurfaceView surfaceView = this.surfaceView;
            if (surfaceView != null) {
                GLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1 gLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1 = new GLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1(this, surfaceView, callback);
                SurfaceHolder holder = surfaceView.getHolder();
                holder.addCallback(gLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1);
                if (holder.getSurface() != null && holder.getSurface().isValid() && surfaceView.getWidth() > 0 && surfaceView.getHeight() > 0) {
                    createSurfaceControl$graphics_core_release(surfaceView, callback);
                }
                this.mSurfaceHolderCallback = gLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1;
            }
        }

        public final void createSurfaceControl$graphics_core_release(SurfaceView surfaceView, SurfaceControlProvider.Callback callback) {
            Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
            Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
            callback.onSurfaceControlDestroyed();
            int width = surfaceView.getWidth();
            int height = surfaceView.getHeight();
            int bufferTransformHint = this.mTransformResolver.getBufferTransformHint(surfaceView);
            BufferTransformer bufferTransformer = new BufferTransformer();
            int invertBufferTransform = bufferTransformer.invertBufferTransform(bufferTransformHint);
            bufferTransformer.computeTransform(surfaceView.getWidth(), surfaceView.getHeight(), invertBufferTransform);
            SurfaceControlCompat build = new SurfaceControlCompat.Builder().setName("GLFrameBufferRendererTarget").setParent(surfaceView).build();
            callback.onSurfaceControlCreated(build, width, height, bufferTransformer, invertBufferTransform);
            this.mSurfaceControl = build;
            this.mSurfaceControlCallback = callback;
        }

        @Override // androidx.graphics.opengl.GLFrameBufferRenderer.SurfaceControlProvider
        public void release() {
            SurfaceHolder holder;
            SurfaceView surfaceView = this.surfaceView;
            if (!(surfaceView == null || (holder = surfaceView.getHolder()) == null)) {
                holder.removeCallback(this.mSurfaceHolderCallback);
            }
            this.surfaceView = null;
        }
    }

    public GLFrameBufferRenderer(SurfaceControlProvider surfaceControlProvider, final Callback callback, int i, long j, int i2, SyncStrategy syncStrategy, final GLRenderer gLRenderer) {
        Intrinsics.checkNotNullParameter(surfaceControlProvider, "surfaceControlProvider");
        Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(syncStrategy, "mSyncStrategy");
        this.surfaceControlProvider = surfaceControlProvider;
        this.mFormat = i;
        this.mUsage = j;
        this.mMaxBuffers = i2;
        this.mSyncStrategy = syncStrategy;
        GLFrameBufferRenderer$mContextCallbacks$1 gLFrameBufferRenderer$mContextCallbacks$1 = new GLFrameBufferRenderer$mContextCallbacks$1(this);
        this.mContextCallbacks = gLFrameBufferRenderer$mContextCallbacks$1;
        if (i2 >= 1) {
            if (gLRenderer == null) {
                this.mIsManagingGLRenderer = true;
                gLRenderer = new GLRenderer(null, null, 3, null);
                GLRenderer.start$default(gLRenderer, null, 1, null);
            } else {
                this.mIsManagingGLRenderer = false;
                if (!gLRenderer.isRunning()) {
                    throw new IllegalStateException("The provided GLRenderer must be running prior to creation of GLFrameBufferRenderer, did you forget to call GLRenderer#start()?");
                }
            }
            gLRenderer.registerEGLContextCallback(gLFrameBufferRenderer$mContextCallbacks$1);
            this.mGLRenderer = gLRenderer;
            surfaceControlProvider.createSurfaceControl(new SurfaceControlProvider.Callback(this) { // from class: androidx.graphics.opengl.GLFrameBufferRenderer.1
                final /* synthetic */ GLFrameBufferRenderer this$0;

                {
                    this.this$0 = r1;
                }

                @Override // androidx.graphics.opengl.GLFrameBufferRenderer.SurfaceControlProvider.Callback
                public void onSurfaceControlCreated(SurfaceControlCompat surfaceControlCompat, int i3, int i4, BufferTransformer bufferTransformer, int i5) {
                    Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
                    Intrinsics.checkNotNullParameter(bufferTransformer, "bufferTransformer");
                    FrameBufferPool frameBufferPool = new FrameBufferPool(bufferTransformer.getBufferWidth(), bufferTransformer.getBufferHeight(), this.this$0.mFormat, this.this$0.mUsage, this.this$0.mMaxBuffers);
                    FrameBufferRenderer createFrameBufferRenderer$graphics_core_release = this.this$0.createFrameBufferRenderer$graphics_core_release(surfaceControlCompat, i5, bufferTransformer, frameBufferPool, callback);
                    this.this$0.mBufferPool = frameBufferPool;
                    this.this$0.mSurfaceControl = surfaceControlCompat;
                    this.this$0.mRenderTarget = gLRenderer.createRenderTarget(i3, i4, createFrameBufferRenderer$graphics_core_release);
                }

                @Override // androidx.graphics.opengl.GLFrameBufferRenderer.SurfaceControlProvider.Callback
                public void onSurfaceControlDestroyed() {
                    GLFrameBufferRenderer.detachTargets$graphics_core_release$default(this.this$0, true, null, 2, null);
                }

                @Override // androidx.graphics.opengl.GLFrameBufferRenderer.SurfaceControlProvider.Callback
                public void requestRender(Runnable runnable) {
                    this.this$0.drawAsync$graphics_core_release(runnable);
                }
            });
            return;
        }
        throw new IllegalArgumentException("FrameBufferRenderer must have at least 1 buffer");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLFrameBufferRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void detachTargets$graphics_core_release$default(GLFrameBufferRenderer gLFrameBufferRenderer, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        gLFrameBufferRenderer.detachTargets$graphics_core_release(z, function0);
    }

    /* access modifiers changed from: private */
    public static final void detachTargets$lambda$5(GLFrameBufferRenderer gLFrameBufferRenderer, SurfaceControlCompat surfaceControlCompat, FrameBufferPool frameBufferPool, Function0 function0) {
        Intrinsics.checkNotNullParameter(gLFrameBufferRenderer, "this$0");
        FrameBuffer frameBuffer = gLFrameBufferRenderer.mCurrentFrameBuffer;
        if (!(frameBuffer == null || frameBufferPool == null)) {
            FrameBufferPool.release$default(frameBufferPool, frameBuffer, null, 2, null);
        }
        if (surfaceControlCompat != null) {
            SurfaceControlCompat.Transaction reparent = new SurfaceControlCompat.Transaction().reparent(surfaceControlCompat, (SurfaceControlCompat) null);
            reparent.commit();
            reparent.close();
            surfaceControlCompat.release();
        }
        if (frameBufferPool != null) {
            frameBufferPool.close();
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static /* synthetic */ void drawAsync$graphics_core_release$default(GLFrameBufferRenderer gLFrameBufferRenderer, Runnable runnable, int i, Object obj) {
        if ((i & 1) != 0) {
            runnable = null;
        }
        gLFrameBufferRenderer.drawAsync$graphics_core_release(runnable);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLFrameBufferRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void release$default(GLFrameBufferRenderer gLFrameBufferRenderer, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        gLFrameBufferRenderer.release(z, function0);
    }

    public final FrameBufferRenderer createFrameBufferRenderer$graphics_core_release(SurfaceControlCompat surfaceControlCompat, int i, BufferTransformer bufferTransformer, FrameBufferPool frameBufferPool, Callback callback) {
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(bufferTransformer, "bufferTransformer");
        Intrinsics.checkNotNullParameter(frameBufferPool, "frameBufferPool");
        Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
        return new FrameBufferRenderer(new FrameBufferRenderer.RenderCallback(bufferTransformer, this, frameBufferPool, callback, surfaceControlCompat, i) { // from class: androidx.graphics.opengl.GLFrameBufferRenderer$createFrameBufferRenderer$1
            final /* synthetic */ BufferTransformer $bufferTransformer;
            final /* synthetic */ GLFrameBufferRenderer.Callback $callback;
            final /* synthetic */ FrameBufferPool $frameBufferPool;
            final /* synthetic */ int $inverseTransform;
            final /* synthetic */ SurfaceControlCompat $surfaceControl;
            private final BufferInfo bufferInfo;
            private final int height;
            final /* synthetic */ GLFrameBufferRenderer this$0;
            private final int width;

            {
                this.$bufferTransformer = r7;
                this.this$0 = r8;
                this.$frameBufferPool = r9;
                this.$callback = r10;
                this.$surfaceControl = r11;
                this.$inverseTransform = r12;
                this.width = r7.getLogicalWidth();
                this.height = r7.getLogicalHeight();
                BufferInfo bufferInfo = new BufferInfo(0, 0, 0, 7, null);
                bufferInfo.setWidth$graphics_core_release(r7.getBufferWidth());
                bufferInfo.setHeight$graphics_core_release(r7.getBufferHeight());
                this.bufferInfo = bufferInfo;
            }

            @Override // androidx.graphics.opengl.FrameBufferRenderer.RenderCallback
            public FrameBuffer obtainFrameBuffer(EGLSpec eGLSpec) {
                Intrinsics.checkNotNullParameter(eGLSpec, "egl");
                FrameBuffer frameBuffer = this.this$0.mCurrentFrameBuffer;
                if (this.this$0.mMaxBuffers == 1 && frameBuffer != null) {
                    return frameBuffer;
                }
                FrameBuffer obtain = this.$frameBufferPool.obtain(eGLSpec);
                GLFrameBufferRenderer gLFrameBufferRenderer = this.this$0;
                this.bufferInfo.setFrameBufferId$graphics_core_release(obtain.getFrameBuffer$graphics_core_release());
                gLFrameBufferRenderer.mCurrentFrameBuffer = obtain;
                return obtain;
            }

            @Override // androidx.graphics.opengl.FrameBufferRenderer.RenderCallback
            public void onDraw(EGLManager eGLManager) {
                Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
                FrameBuffer frameBuffer = this.this$0.mCurrentFrameBuffer;
                if (frameBuffer != null && !frameBuffer.isClosed()) {
                    this.$callback.onDrawFrame(eGLManager, this.width, this.height, this.bufferInfo, this.$bufferTransformer.getTransform());
                }
            }

            @Override // androidx.graphics.opengl.FrameBufferRenderer.RenderCallback
            public void onDrawComplete(FrameBuffer frameBuffer, SyncFenceCompat syncFenceCompat) {
                Object obj;
                Intrinsics.checkNotNullParameter(frameBuffer, "frameBuffer");
                SurfaceControlCompat surfaceControlCompat2 = this.$surfaceControl;
                int i2 = this.$inverseTransform;
                GLFrameBufferRenderer.Callback callback2 = this.$callback;
                GLFrameBufferRenderer gLFrameBufferRenderer = this.this$0;
                FrameBufferPool frameBufferPool2 = this.$frameBufferPool;
                try {
                    Result.Companion companion = Result.Companion;
                    if (surfaceControlCompat2.isValid() && !frameBuffer.isClosed()) {
                        SurfaceControlCompat.Transaction buffer = new SurfaceControlCompat.Transaction().setVisibility(surfaceControlCompat2, true).setBuffer(surfaceControlCompat2, frameBuffer.getHardwareBuffer(), syncFenceCompat, new GLFrameBufferRenderer$createFrameBufferRenderer$1$onDrawComplete$1$transaction$1(gLFrameBufferRenderer, frameBufferPool2, frameBuffer, callback2));
                        if (i2 != -1) {
                            buffer.setBufferTransform(surfaceControlCompat2, i2);
                        }
                        callback2.onDrawComplete(surfaceControlCompat2, buffer, frameBuffer, syncFenceCompat);
                        buffer.commit();
                    }
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r7 = Result.m102exceptionOrNullimpl(obj);
                if (r7 != null) {
                    Log.e(GLFrameBufferRenderer.Companion.getTAG$graphics_core_release(), "[onDrawComplete] error", r7);
                }
            }
        }, this.mSyncStrategy);
    }

    public final void detachTargets$graphics_core_release(boolean z, Function0<Unit> function0) {
        FrameBufferPool frameBufferPool = this.mBufferPool;
        GLRenderer.RenderTarget renderTarget = this.mRenderTarget;
        SurfaceControlCompat surfaceControlCompat = this.mSurfaceControl;
        if (renderTarget != null) {
            GLRenderer.RenderTarget.detach$default(renderTarget, z, null, 2, null);
        }
        this.mGLRenderer.execute(new Runnable(surfaceControlCompat, frameBufferPool, function0) { // from class: com.oplus.aiunit.vision.af8
            public final /* synthetic */ SurfaceControlCompat b;
            public final /* synthetic */ FrameBufferPool c;
            public final /* synthetic */ Function0 d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                GLFrameBufferRenderer.detachTargets$lambda$5(GLFrameBufferRenderer.this, this.b, this.c, this.d);
            }
        });
        this.mBufferPool = null;
        this.mSurfaceControl = null;
        this.mRenderTarget = null;
    }

    public final void drawAsync$graphics_core_release(Runnable runnable) {
        GLRenderer.RenderTarget renderTarget = this.mRenderTarget;
        GLRenderer gLRenderer = this.mGLRenderer;
        if (renderTarget != null && gLRenderer.isRunning()) {
            GLFrameBufferRenderer$drawAsync$eglContextCallback$1 gLFrameBufferRenderer$drawAsync$eglContextCallback$1 = new GLFrameBufferRenderer$drawAsync$eglContextCallback$1(runnable, gLRenderer);
            gLRenderer.registerEGLContextCallback(gLFrameBufferRenderer$drawAsync$eglContextCallback$1);
            GLRenderer.RenderTarget renderTarget2 = this.mRenderTarget;
            if (renderTarget2 != null) {
                renderTarget2.requestRender(new Function1<GLRenderer.RenderTarget, Unit>(runnable, gLRenderer, gLFrameBufferRenderer$drawAsync$eglContextCallback$1) { // from class: androidx.graphics.opengl.GLFrameBufferRenderer$drawAsync$1
                    final /* synthetic */ GLFrameBufferRenderer$drawAsync$eglContextCallback$1 $eglContextCallback;
                    final /* synthetic */ Runnable $onComplete;
                    final /* synthetic */ GLRenderer $renderer;

                    {
                        this.$onComplete = r1;
                        this.$renderer = r2;
                        this.$eglContextCallback = r3;
                    }

                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(GLRenderer.RenderTarget renderTarget3) {
                        invoke(renderTarget3);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(GLRenderer.RenderTarget renderTarget3) {
                        Intrinsics.checkNotNullParameter(renderTarget3, "it");
                        Runnable runnable2 = this.$onComplete;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        this.$renderer.unregisterEGLContextCallback(this.$eglContextCallback);
                    }
                });
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (isValid()) {
            this.mGLRenderer.execute(runnable);
        } else {
            Log.w(TAG, "Attempt to execute runnable after GLFrameBufferRenderer has been released");
        }
    }

    public final int getBufferFormat() {
        return this.mFormat;
    }

    @JvmName(name = "getGLRenderer")
    public final GLRenderer getGLRenderer() {
        return this.mGLRenderer;
    }

    public final int getMaxBuffers() {
        return this.mMaxBuffers;
    }

    public final SyncStrategy getSyncStrategy() {
        return this.mSyncStrategy;
    }

    public final long getUsageFlags() {
        return this.mUsage;
    }

    public final boolean isValid() {
        return !this.mIsReleased;
    }

    @JvmOverloads
    public final void release(boolean z) {
        release$default(this, z, null, 2, null);
    }

    public final void releaseFrameBuffer() {
        FrameBufferPool frameBufferPool;
        FrameBuffer frameBuffer = this.mCurrentFrameBuffer;
        if (frameBuffer != null && (frameBufferPool = this.mBufferPool) != null) {
            frameBufferPool.release(frameBuffer, null);
        }
    }

    public final void render() {
        if (!this.mIsReleased) {
            GLRenderer.RenderTarget renderTarget = this.mRenderTarget;
            if (renderTarget != null) {
                GLRenderer.RenderTarget.requestRender$default(renderTarget, null, 1, null);
                return;
            }
            return;
        }
        Log.w(TAG, "renderer is released, ignoring request");
    }

    @JvmOverloads
    public final void release(boolean z, Function0<Unit> function0) {
        if (!this.mIsReleased) {
            detachTargets$graphics_core_release(z, function0);
            this.surfaceControlProvider.release();
            this.mGLRenderer.unregisterEGLContextCallback(this.mContextCallbacks);
            if (this.mIsManagingGLRenderer) {
                GLRenderer.stop$default(this.mGLRenderer, false, null, 2, null);
            }
            this.mIsReleased = true;
            return;
        }
        Log.w(TAG, "Attempt to release already released GLFrameBufferRenderer");
    }

    /* compiled from: GLFrameBufferRenderer.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\rJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\nJ\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u001f\u001a\u00020\u00002\b\b\u0001\u0010 \u001a\u00020\nJ\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0016J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0018R\u000e\u0010\u000e\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Landroidx/graphics/opengl/GLFrameBufferRenderer$Builder;", "", "surfaceView", "Landroid/view/SurfaceView;", Constants.METHOD_CALLBACK, "Landroidx/graphics/opengl/GLFrameBufferRenderer$Callback;", "(Landroid/view/SurfaceView;Landroidx/graphics/opengl/GLFrameBufferRenderer$Callback;)V", "parentSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "width", "", "height", "transformHint", "(Landroidx/graphics/surface/SurfaceControlCompat;IIILandroidx/graphics/opengl/GLFrameBufferRenderer$Callback;)V", "mBufferFormat", "mCallback", "mGLRenderer", "Landroidx/graphics/opengl/GLRenderer;", "mMaxBuffers", "mSurfaceControlProvider", "Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider;", "mSyncStrategy", "Landroidx/graphics/opengl/SyncStrategy;", "mUsageFlags", "", "build", "Landroidx/graphics/opengl/GLFrameBufferRenderer;", "setBufferFormat", "format", "setGLRenderer", "glRenderer", "setMaxBuffers", "numBuffers", "setSyncStrategy", "syncStrategy", "setUsageFlags", "usageFlags", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGLFrameBufferRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLFrameBufferRenderer.kt\nandroidx/graphics/opengl/GLFrameBufferRenderer$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"})
    /* loaded from: classes.dex */
    public static final class Builder {
        private final Callback mCallback;
        private GLRenderer mGLRenderer;
        private final SurfaceControlProvider mSurfaceControlProvider;
        private int mBufferFormat = 1;
        private long mUsageFlags = 2816;
        private int mMaxBuffers = 3;
        private SyncStrategy mSyncStrategy = SyncStrategy.ALWAYS;

        public Builder(SurfaceView surfaceView, Callback callback) {
            Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
            Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
            this.mSurfaceControlProvider = new SurfaceViewProvider(surfaceView);
            this.mCallback = callback;
        }

        public final GLFrameBufferRenderer build() {
            return new GLFrameBufferRenderer(this.mSurfaceControlProvider, this.mCallback, this.mBufferFormat, this.mUsageFlags, this.mMaxBuffers, this.mSyncStrategy, this.mGLRenderer);
        }

        public final Builder setBufferFormat(int i) {
            this.mBufferFormat = i;
            return this;
        }

        public final Builder setGLRenderer(GLRenderer gLRenderer) {
            this.mGLRenderer = gLRenderer;
            return this;
        }

        public final Builder setMaxBuffers(@IntRange(from = 1, to = 64) int i) {
            boolean z;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.mMaxBuffers = i;
                return this;
            }
            throw new IllegalArgumentException("Must have at least 1 buffer".toString());
        }

        public final Builder setSyncStrategy(SyncStrategy syncStrategy) {
            Intrinsics.checkNotNullParameter(syncStrategy, "syncStrategy");
            this.mSyncStrategy = syncStrategy;
            return this;
        }

        public final Builder setUsageFlags(long j) {
            this.mUsageFlags = j | 2816;
            return this;
        }

        public Builder(SurfaceControlCompat surfaceControlCompat, int i, int i2, int i3, Callback callback) {
            Intrinsics.checkNotNullParameter(surfaceControlCompat, "parentSurfaceControl");
            Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
            this.mSurfaceControlProvider = new DefaultSurfaceControlProvider(surfaceControlCompat, i, i2, i3);
            this.mCallback = callback;
        }
    }

    /* compiled from: GLFrameBufferRenderer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/graphics/opengl/GLFrameBufferRenderer$DefaultSurfaceControlProvider;", "Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider;", "surfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "width", "", "height", "transformHint", "(Landroidx/graphics/surface/SurfaceControlCompat;III)V", "bufferTransformer", "Landroidx/graphics/lowlatency/BufferTransformer;", "mSurfaceControlCallback", "Landroidx/graphics/opengl/GLFrameBufferRenderer$SurfaceControlProvider$Callback;", "createSurfaceControl", "", Constants.METHOD_CALLBACK, "release", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class DefaultSurfaceControlProvider implements SurfaceControlProvider {
        private final BufferTransformer bufferTransformer = new BufferTransformer();
        private final int height;
        private SurfaceControlProvider.Callback mSurfaceControlCallback;
        private final SurfaceControlCompat surfaceControl;
        private final int transformHint;
        private final int width;

        public DefaultSurfaceControlProvider(SurfaceControlCompat surfaceControlCompat, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
            this.surfaceControl = surfaceControlCompat;
            this.width = i;
            this.height = i2;
            this.transformHint = i3;
        }

        @Override // androidx.graphics.opengl.GLFrameBufferRenderer.SurfaceControlProvider
        public void createSurfaceControl(SurfaceControlProvider.Callback callback) {
            Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
            int invertBufferTransform = this.bufferTransformer.invertBufferTransform(this.transformHint);
            this.bufferTransformer.computeTransform(this.width, this.height, invertBufferTransform);
            callback.onSurfaceControlCreated(this.surfaceControl, this.width, this.height, this.bufferTransformer, invertBufferTransform);
            this.mSurfaceControlCallback = callback;
        }

        @Override // androidx.graphics.opengl.GLFrameBufferRenderer.SurfaceControlProvider
        public void release() {
        }
    }

    public static /* synthetic */ void getBufferFormat$annotations() {
    }

    public static /* synthetic */ void getUsageFlags$annotations() {
    }
}
