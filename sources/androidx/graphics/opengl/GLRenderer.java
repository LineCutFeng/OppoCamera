package androidx.graphics.opengl;

import android.graphics.SurfaceTexture;
import android.opengl.EGLConfig;
import android.opengl.EGLSurface;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.WorkerThread;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.graphics.opengl.GLRenderer;
import androidx.graphics.opengl.egl.EGLManager;
import androidx.graphics.opengl.egl.EGLSpec;
import com.oplus.aiunit.vision.of8;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.qf8;
import com.oplus.aiunit.vision.rf8;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GLRenderer.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 <2\u00020\u0001:\u0004<=>?B0\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0002\u0010\nJ&\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001eJ\u001e\u0010#\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eJ0\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(2\u0016\b\u0003\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020%\u0018\u00010\u0006H\u0007J5\u0010*\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(2\u0016\b\u0003\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020%\u0018\u00010\u0006H\u0000¢\u0006\u0002\b+J\u000e\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020.J\u0006\u0010/\u001a\u00020(J\u000e\u00100\u001a\u00020%2\u0006\u00101\u001a\u00020\u000eJ(\u00102\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00152\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020%\u0018\u00010\u0006H\u0007J8\u00104\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0016\b\u0002\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020%\u0018\u00010\u0006H\u0007J\u0012\u00106\u001a\u00020%2\b\b\u0002\u00107\u001a\u000208H\u0007J(\u00109\u001a\u00020%2\u0006\u0010'\u001a\u00020(2\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020%\u0018\u00010\u0006H\u0007J\u000e\u0010;\u001a\u00020%2\u0006\u00101\u001a\u00020\u000eR\u001f\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tX\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Landroidx/graphics/opengl/GLRenderer;", "", "eglSpecFactory", "Lkotlin/Function0;", "Landroidx/graphics/opengl/egl/EGLSpec;", "eglConfigFactory", "Lkotlin/Function1;", "Landroidx/graphics/opengl/egl/EGLManager;", "Landroid/opengl/EGLConfig;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "mEglConfigFactory", "mEglContextCallback", "Ljava/util/HashSet;", "Landroidx/graphics/opengl/GLRenderer$EGLContextCallback;", "Lkotlin/collections/HashSet;", "mEglSpecFactory", "mGLThread", "Landroidx/graphics/opengl/GLThread;", "mRenderTargets", "Ljava/util/ArrayList;", "Landroidx/graphics/opengl/GLRenderer$RenderTarget;", "Lkotlin/collections/ArrayList;", "attach", "surface", "Landroid/view/Surface;", "width", "", "height", "renderer", "Landroidx/graphics/opengl/GLRenderer$RenderCallback;", "surfaceView", "Landroid/view/SurfaceView;", "textureView", "Landroid/view/TextureView;", "createRenderTarget", "detach", "", TypedValues.AttributesType.S_TARGET, "cancelPending", "", "onDetachComplete", "detachInternal", "detachInternal$graphics_core_release", "execute", "runnable", "Ljava/lang/Runnable;", "isRunning", "registerEGLContextCallback", Constants.METHOD_CALLBACK, "requestRender", "onRenderComplete", "resize", "onResizeComplete", "start", "name", "", Action.LIFE_CIRCLE_VALUE_STOP, "onStop", "unregisterEGLContextCallback", "Companion", "EGLContextCallback", "RenderCallback", "RenderTarget", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGLRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLRenderer.kt\nandroidx/graphics/opengl/GLRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,750:1\n1#2:751\n*E\n"})
/* loaded from: classes.dex */
public final class GLRenderer {
    public static final Companion Companion = new Companion(null);
    private static final AtomicInteger sToken = new AtomicInteger();
    private final Function1<EGLManager, EGLConfig> mEglConfigFactory;
    private final HashSet<EGLContextCallback> mEglContextCallback;
    private final Function0<EGLSpec> mEglSpecFactory;
    private GLThread mGLThread;
    private final ArrayList<RenderTarget> mRenderTargets;

    /* compiled from: GLRenderer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/graphics/opengl/GLRenderer$Companion;", "", "()V", "sToken", "Ljava/util/concurrent/atomic/AtomicInteger;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: GLRenderer.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/graphics/opengl/GLRenderer$EGLContextCallback;", "", "onEGLContextCreated", "", "eglManager", "Landroidx/graphics/opengl/egl/EGLManager;", "onEGLContextDestroyed", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface EGLContextCallback {
        @WorkerThread
        void onEGLContextCreated(EGLManager eGLManager);

        @WorkerThread
        void onEGLContextDestroyed(EGLManager eGLManager);
    }

    /* compiled from: GLRenderer.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J2\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0003"}, d2 = {"Landroidx/graphics/opengl/GLRenderer$RenderCallback;", "", "onDrawFrame", "", "eglManager", "Landroidx/graphics/opengl/egl/EGLManager;", "onSurfaceCreated", "Landroid/opengl/EGLSurface;", "spec", "Landroidx/graphics/opengl/egl/EGLSpec;", "config", "Landroid/opengl/EGLConfig;", "surface", "Landroid/view/Surface;", "width", "", "height", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface RenderCallback {

        /* compiled from: GLRenderer.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class DefaultImpls {
            @WorkerThread
            @Deprecated
            public static EGLSurface onSurfaceCreated(RenderCallback renderCallback, EGLSpec eGLSpec, EGLConfig eGLConfig, Surface surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(eGLSpec, "spec");
                Intrinsics.checkNotNullParameter(eGLConfig, "config");
                Intrinsics.checkNotNullParameter(surface, "surface");
                return RenderCallback.super.onSurfaceCreated(eGLSpec, eGLConfig, surface, i, i2);
            }
        }

        @WorkerThread
        void onDrawFrame(EGLManager eGLManager);

        @WorkerThread
        default EGLSurface onSurfaceCreated(EGLSpec eGLSpec, EGLConfig eGLConfig, Surface surface, int i, int i2) {
            Intrinsics.checkNotNullParameter(eGLSpec, "spec");
            Intrinsics.checkNotNullParameter(eGLConfig, "config");
            Intrinsics.checkNotNullParameter(surface, "surface");
            return eGLSpec.eglCreateWindowSurface(eGLConfig, surface, null);
        }
    }

    /* compiled from: GLRenderer.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ(\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013H\u0007J-\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013H\u0000¢\u0006\u0002\b\u0015J\u0006\u0010\u0016\u001a\u00020\u0011J\r\u0010\u0017\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0018J \u0010\u0019\u001a\u00020\b2\u0016\b\u0003\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013H\u0007J0\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0016\b\u0003\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013H\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Landroidx/graphics/opengl/GLRenderer$RenderTarget;", "", "token", "", "glManager", "Landroidx/graphics/opengl/GLRenderer;", "onDetach", "Lkotlin/Function0;", "", "(ILandroidx/graphics/opengl/GLRenderer;Lkotlin/jvm/functions/Function0;)V", "mManager", "getOnDetach$graphics_core_release", "()Lkotlin/jvm/functions/Function0;", "getToken$graphics_core_release", "()I", "detach", "cancelPending", "", "onDetachComplete", "Lkotlin/Function1;", "detachInternal", "detachInternal$graphics_core_release", "isAttached", "release", "release$graphics_core_release", "requestRender", "onRenderComplete", "resize", "width", "height", "onResizeComplete", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class RenderTarget {
        private volatile GLRenderer mManager;
        private final Function0<Unit> onDetach;
        private final int token;

        public RenderTarget(int i, GLRenderer gLRenderer, @WorkerThread Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(gLRenderer, "glManager");
            Intrinsics.checkNotNullParameter(function0, "onDetach");
            this.token = i;
            this.onDetach = function0;
            this.mManager = gLRenderer;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLRenderer$RenderTarget */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void detach$default(RenderTarget renderTarget, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            renderTarget.detach(z, function1);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLRenderer$RenderTarget */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void detachInternal$graphics_core_release$default(RenderTarget renderTarget, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            renderTarget.detachInternal$graphics_core_release(z, function1);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLRenderer$RenderTarget */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void requestRender$default(RenderTarget renderTarget, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                function1 = null;
            }
            renderTarget.requestRender(function1);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLRenderer$RenderTarget */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void resize$default(RenderTarget renderTarget, int i, int i2, Function1 function1, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                function1 = null;
            }
            renderTarget.resize(i, i2, function1);
        }

        @JvmOverloads
        public final void detach(boolean z) {
            detach$default(this, z, null, 2, null);
        }

        public final void detachInternal$graphics_core_release(boolean z, Function1<? super RenderTarget, Unit> function1) {
            GLRenderer gLRenderer = this.mManager;
            if (gLRenderer != null) {
                gLRenderer.detachInternal$graphics_core_release(this, z, function1);
            }
        }

        public final Function0<Unit> getOnDetach$graphics_core_release() {
            return this.onDetach;
        }

        public final int getToken$graphics_core_release() {
            return this.token;
        }

        public final boolean isAttached() {
            if (this.mManager != null) {
                return true;
            }
            return false;
        }

        public final void release$graphics_core_release() {
            this.mManager = null;
        }

        @JvmOverloads
        public final void requestRender() {
            requestRender$default(this, null, 1, null);
        }

        @JvmOverloads
        public final void resize(int i, int i2) {
            resize$default(this, i, i2, null, 4, null);
        }

        @JvmOverloads
        public final void detach(boolean z, Function1<? super RenderTarget, Unit> function1) {
            GLRenderer gLRenderer = this.mManager;
            if (gLRenderer != null) {
                gLRenderer.detach(this, z, function1);
            }
        }

        @JvmOverloads
        public final void requestRender(@WorkerThread Function1<? super RenderTarget, Unit> function1) {
            GLRenderer gLRenderer = this.mManager;
            if (gLRenderer != null) {
                gLRenderer.requestRender(this, function1);
            }
        }

        @JvmOverloads
        public final void resize(int i, int i2, @WorkerThread Function1<? super RenderTarget, Unit> function1) {
            GLRenderer gLRenderer = this.mManager;
            if (gLRenderer != null) {
                gLRenderer.resize(this, i, i2, function1);
            }
        }

        public /* synthetic */ RenderTarget(int i, GLRenderer gLRenderer, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, gLRenderer, (i2 & 4) != 0 ? AnonymousClass1.INSTANCE : function0);
        }
    }

    public GLRenderer() {
        this(null, null, 3, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void detach$default(GLRenderer gLRenderer, RenderTarget renderTarget, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        gLRenderer.detach(renderTarget, z, function1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void detachInternal$graphics_core_release$default(GLRenderer gLRenderer, RenderTarget renderTarget, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        gLRenderer.detachInternal$graphics_core_release(renderTarget, z, function1);
    }

    public static final void detachInternal$lambda$0(Function1 function1, RenderTarget renderTarget) {
        Intrinsics.checkNotNullParameter(renderTarget, "$target");
        function1.invoke(renderTarget);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestRender$default(GLRenderer gLRenderer, RenderTarget renderTarget, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        gLRenderer.requestRender(renderTarget, function1);
    }

    public static final void requestRender$lambda$2(Function1 function1, RenderTarget renderTarget) {
        Intrinsics.checkNotNullParameter(renderTarget, "$target");
        function1.invoke(renderTarget);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void resize$default(GLRenderer gLRenderer, RenderTarget renderTarget, int i, int i2, Function1 function1, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            function1 = null;
        }
        gLRenderer.resize(renderTarget, i, i2, function1);
    }

    public static final void resize$lambda$3(Function1 function1, RenderTarget renderTarget) {
        Intrinsics.checkNotNullParameter(renderTarget, "$target");
        function1.invoke(renderTarget);
    }

    public static /* synthetic */ void start$default(GLRenderer gLRenderer, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "GLThread";
        }
        gLRenderer.start(str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.opengl.GLRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void stop$default(GLRenderer gLRenderer, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        gLRenderer.stop(z, function1);
    }

    public static final void stop$lambda$4(ArrayList arrayList, Function1 function1, GLRenderer gLRenderer) {
        Intrinsics.checkNotNullParameter(arrayList, "$renderTargets");
        Intrinsics.checkNotNullParameter(gLRenderer, "this$0");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RenderTarget renderTarget = (RenderTarget) it.next();
            renderTarget.release$graphics_core_release();
            renderTarget.getOnDetach$graphics_core_release().invoke();
        }
        if (function1 != null) {
            function1.invoke(gLRenderer);
        }
    }

    public final RenderTarget attach(Surface surface, int i, int i2, RenderCallback renderCallback) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(renderCallback, "renderer");
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            int andIncrement = sToken.getAndIncrement();
            gLThread.attachSurface(andIncrement, surface, i, i2, renderCallback);
            RenderTarget renderTarget = new RenderTarget(andIncrement, this, null, 4, null);
            this.mRenderTargets.add(renderTarget);
            return renderTarget;
        }
        throw new IllegalStateException("GLThread not started, did you forget to call start?");
    }

    public final RenderTarget createRenderTarget(int i, int i2, RenderCallback renderCallback) {
        Intrinsics.checkNotNullParameter(renderCallback, "renderer");
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            int andIncrement = sToken.getAndIncrement();
            gLThread.attachSurface(andIncrement, null, i, i2, renderCallback);
            RenderTarget renderTarget = new RenderTarget(andIncrement, this, null, 4, null);
            this.mRenderTargets.add(renderTarget);
            return renderTarget;
        }
        throw new IllegalStateException("GLThread not started, did you forget to call start?");
    }

    @JvmOverloads
    public final void detach(RenderTarget renderTarget, boolean z) {
        Intrinsics.checkNotNullParameter(renderTarget, TypedValues.AttributesType.S_TARGET);
        detach$default(this, renderTarget, z, null, 4, null);
    }

    public final void detachInternal$graphics_core_release(RenderTarget renderTarget, boolean z, @WorkerThread Function1<? super RenderTarget, Unit> function1) {
        qf8 qf8;
        Intrinsics.checkNotNullParameter(renderTarget, TypedValues.AttributesType.S_TARGET);
        if (function1 != null) {
            qf8 = new qf8(0, function1, renderTarget);
        } else {
            qf8 = null;
        }
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.detachSurface(renderTarget.getToken$graphics_core_release(), z, qf8);
        }
    }

    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.execute(runnable);
        }
    }

    public final boolean isRunning() {
        if (this.mGLThread != null) {
            return true;
        }
        return false;
    }

    public final void registerEGLContextCallback(EGLContextCallback eGLContextCallback) {
        Intrinsics.checkNotNullParameter(eGLContextCallback, Constants.METHOD_CALLBACK);
        this.mEglContextCallback.add(eGLContextCallback);
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.addEGLCallback(eGLContextCallback);
        }
    }

    @JvmOverloads
    public final void requestRender(RenderTarget renderTarget) {
        Intrinsics.checkNotNullParameter(renderTarget, TypedValues.AttributesType.S_TARGET);
        requestRender$default(this, renderTarget, null, 2, null);
    }

    @JvmOverloads
    public final void resize(RenderTarget renderTarget, int i, int i2) {
        Intrinsics.checkNotNullParameter(renderTarget, TypedValues.AttributesType.S_TARGET);
        resize$default(this, renderTarget, i, i2, null, 8, null);
    }

    @JvmOverloads
    public final void start() {
        start$default(this, null, 1, null);
    }

    @JvmOverloads
    public final void stop(boolean z) {
        stop$default(this, z, null, 2, null);
    }

    public final void unregisterEGLContextCallback(EGLContextCallback eGLContextCallback) {
        Intrinsics.checkNotNullParameter(eGLContextCallback, Constants.METHOD_CALLBACK);
        this.mEglContextCallback.remove(eGLContextCallback);
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.removeEGLCallback(eGLContextCallback);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function0<? extends androidx.graphics.opengl.egl.EGLSpec> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super androidx.graphics.opengl.egl.EGLManager, ? extends android.opengl.EGLConfig> */
    /* JADX WARN: Multi-variable type inference failed */
    public GLRenderer(Function0<? extends EGLSpec> function0, Function1<? super EGLManager, ? extends EGLConfig> function1) {
        Intrinsics.checkNotNullParameter(function0, "eglSpecFactory");
        Intrinsics.checkNotNullParameter(function1, "eglConfigFactory");
        this.mEglSpecFactory = function0;
        this.mEglConfigFactory = function1;
        this.mRenderTargets = new ArrayList<>();
        this.mEglContextCallback = new HashSet<>();
    }

    @JvmOverloads
    public final void detach(RenderTarget renderTarget, boolean z, @WorkerThread Function1<? super RenderTarget, Unit> function1) {
        Intrinsics.checkNotNullParameter(renderTarget, TypedValues.AttributesType.S_TARGET);
        if (this.mRenderTargets.contains(renderTarget)) {
            detachInternal$graphics_core_release(renderTarget, z, new Function1<RenderTarget, Unit>(renderTarget, function1) { // from class: androidx.graphics.opengl.GLRenderer$detach$1
                final /* synthetic */ Function1<GLRenderer.RenderTarget, Unit> $onDetachComplete;
                final /* synthetic */ GLRenderer.RenderTarget $target;

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super androidx.graphics.opengl.GLRenderer$RenderTarget, kotlin.Unit> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$target = r1;
                    this.$onDetachComplete = r2;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(GLRenderer.RenderTarget renderTarget2) {
                    invoke(renderTarget2);
                    return Unit.INSTANCE;
                }

                public final void invoke(GLRenderer.RenderTarget renderTarget2) {
                    Intrinsics.checkNotNullParameter(renderTarget2, "it");
                    this.$target.release$graphics_core_release();
                    this.$target.getOnDetach$graphics_core_release().invoke();
                    Function1<GLRenderer.RenderTarget, Unit> function12 = this.$onDetachComplete;
                    if (function12 != null) {
                        function12.invoke(this.$target);
                    }
                }
            });
            this.mRenderTargets.remove(renderTarget);
        }
    }

    @JvmOverloads
    public final void requestRender(RenderTarget renderTarget, Function1<? super RenderTarget, Unit> function1) {
        Intrinsics.checkNotNullParameter(renderTarget, TypedValues.AttributesType.S_TARGET);
        int token$graphics_core_release = renderTarget.getToken$graphics_core_release();
        rf8 rf8 = function1 != null ? new rf8(0, function1, renderTarget) : null;
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.requestRender(token$graphics_core_release, rf8);
        }
    }

    @JvmOverloads
    public final void resize(RenderTarget renderTarget, int i, int i2, Function1<? super RenderTarget, Unit> function1) {
        Intrinsics.checkNotNullParameter(renderTarget, TypedValues.AttributesType.S_TARGET);
        int token$graphics_core_release = renderTarget.getToken$graphics_core_release();
        pf8 pf8 = function1 != null ? new Runnable(renderTarget) { // from class: com.oplus.aiunit.vision.pf8
            public final /* synthetic */ GLRenderer.RenderTarget b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                GLRenderer.resize$lambda$3(Function1.this, this.b);
            }
        } : null;
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.resizeSurface(token$graphics_core_release, i, i2, pf8);
        }
    }

    @JvmOverloads
    public final void start(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        if (this.mGLThread == null) {
            GLThread.Companion.log$graphics_core_release("starting thread...");
            GLThread gLThread = new GLThread(str, this.mEglSpecFactory, this.mEglConfigFactory);
            gLThread.start();
            if (!this.mEglContextCallback.isEmpty()) {
                gLThread.addEGLCallbacks(new ArrayList<>(this.mEglContextCallback));
            }
            this.mGLThread = gLThread;
        }
    }

    @JvmOverloads
    public final void stop(boolean z, Function1<? super GLRenderer, Unit> function1) {
        GLThread.Companion.log$graphics_core_release("stopping thread...");
        ArrayList arrayList = new ArrayList(this.mRenderTargets);
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.tearDown(z, new of8(0, arrayList, function1, this));
        }
        this.mGLThread = null;
        this.mRenderTargets.clear();
    }

    public final RenderTarget attach(SurfaceView surfaceView, RenderCallback renderCallback) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(renderCallback, "renderer");
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            int andIncrement = sToken.getAndIncrement();
            SurfaceHolder holder = surfaceView.getHolder();
            GLRenderer$attach$callback$1 gLRenderer$attach$callback$1 = new GLRenderer$attach$callback$1(andIncrement, this, holder, gLThread, renderCallback);
            holder.addCallback(gLRenderer$attach$callback$1);
            if (holder.getSurface() != null && holder.getSurface().isValid()) {
                gLThread.attachSurface(andIncrement, holder.getSurface(), surfaceView.getWidth(), surfaceView.getHeight(), renderCallback);
            }
            this.mRenderTargets.add(gLRenderer$attach$callback$1.getRenderTarget());
            return gLRenderer$attach$callback$1.getRenderTarget();
        }
        throw new IllegalStateException("GLThread not started, did you forget to call start?");
    }

    public /* synthetic */ GLRenderer(Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AnonymousClass1.INSTANCE : function0, (i & 2) != 0 ? AnonymousClass2.INSTANCE : function1);
    }

    public final RenderTarget attach(TextureView textureView, RenderCallback renderCallback) {
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        Intrinsics.checkNotNullParameter(renderCallback, "renderer");
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            int andIncrement = sToken.getAndIncrement();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            RenderTarget renderTarget = new RenderTarget(andIncrement, this, new GLRenderer$attach$renderTarget$1(textureView, countDownLatch));
            textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener(gLThread, andIncrement, renderCallback, renderTarget, countDownLatch) { // from class: androidx.graphics.opengl.GLRenderer$attach$2
                final /* synthetic */ CountDownLatch $detachLatch;
                final /* synthetic */ GLRenderer.RenderTarget $renderTarget;
                final /* synthetic */ GLRenderer.RenderCallback $renderer;
                final /* synthetic */ GLThread $thread;
                final /* synthetic */ int $token;

                {
                    this.$thread = r1;
                    this.$token = r2;
                    this.$renderer = r3;
                    this.$renderTarget = r4;
                    this.$detachLatch = r5;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                    this.$thread.attachSurface(this.$token, new Surface(surfaceTexture), i, i2, this.$renderer);
                    GLRenderer.RenderTarget.requestRender$default(this.$renderTarget, null, 1, null);
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                    Intrinsics.checkNotNullParameter(surfaceTexture, "p0");
                    this.$renderTarget.detachInternal$graphics_core_release(true, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000f: INVOKE  
                          (wrap: androidx.graphics.opengl.GLRenderer$RenderTarget : 0x0005: IGET  (r3v1 androidx.graphics.opengl.GLRenderer$RenderTarget A[REMOVE]) = (r2v0 'this' androidx.graphics.opengl.GLRenderer$attach$2 A[IMMUTABLE_TYPE, THIS]) androidx.graphics.opengl.GLRenderer$attach$2.$renderTarget androidx.graphics.opengl.GLRenderer$RenderTarget)
                          true
                          (wrap: androidx.graphics.opengl.GLRenderer$attach$2$onSurfaceTextureDestroyed$1 : 0x000b: CONSTRUCTOR  (r0v1 androidx.graphics.opengl.GLRenderer$attach$2$onSurfaceTextureDestroyed$1 A[REMOVE]) = 
                          (wrap: java.util.concurrent.CountDownLatch : 0x0009: IGET  (r1v0 java.util.concurrent.CountDownLatch A[REMOVE]) = (r2v0 'this' androidx.graphics.opengl.GLRenderer$attach$2 A[IMMUTABLE_TYPE, THIS]) androidx.graphics.opengl.GLRenderer$attach$2.$detachLatch java.util.concurrent.CountDownLatch)
                         call: androidx.graphics.opengl.GLRenderer$attach$2$onSurfaceTextureDestroyed$1.<init>(java.util.concurrent.CountDownLatch):void type: CONSTRUCTOR)
                         type: VIRTUAL call: androidx.graphics.opengl.GLRenderer.RenderTarget.detachInternal$graphics_core_release(boolean, kotlin.jvm.functions.Function1):void in method: androidx.graphics.opengl.GLRenderer$attach$2.onSurfaceTextureDestroyed(android.graphics.SurfaceTexture):boolean, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: androidx.graphics.opengl.GLRenderer$attach$2$onSurfaceTextureDestroyed$1, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                        	... 15 more
                        */
                    /*
                        this = this;
                        java.lang.String r0 = "p0"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        androidx.graphics.opengl.GLRenderer$RenderTarget r3 = r2.$renderTarget
                        androidx.graphics.opengl.GLRenderer$attach$2$onSurfaceTextureDestroyed$1 r0 = new androidx.graphics.opengl.GLRenderer$attach$2$onSurfaceTextureDestroyed$1
                        java.util.concurrent.CountDownLatch r1 = r2.$detachLatch
                        r0.<init>(r1)
                        r1 = 1
                        r3.detachInternal$graphics_core_release(r1, r0)
                        java.util.concurrent.CountDownLatch r2 = r2.$detachLatch
                        r2.await()
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.opengl.GLRenderer$attach$2.onSurfaceTextureDestroyed(android.graphics.SurfaceTexture):boolean");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surfaceTexture, com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
                    GLRenderer.RenderTarget.resize$default(this.$renderTarget, i, i2, null, 4, null);
                    GLRenderer.RenderTarget.requestRender$default(this.$renderTarget, null, 1, null);
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                    Intrinsics.checkNotNullParameter(surfaceTexture, "p0");
                }
            });
            if (textureView.isAvailable()) {
                gLThread.attachSurface(andIncrement, new Surface(textureView.getSurfaceTexture()), textureView.getWidth(), textureView.getHeight(), renderCallback);
                RenderTarget.requestRender$default(renderTarget, null, 1, null);
            }
            this.mRenderTargets.add(renderTarget);
            return renderTarget;
        }
        throw new IllegalStateException("GLThread not started, did you forget to call start?");
    }
}
