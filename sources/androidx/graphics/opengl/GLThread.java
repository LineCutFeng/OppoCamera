package androidx.graphics.opengl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import androidx.graphics.opengl.GLRenderer;
import androidx.graphics.opengl.GLThread;
import androidx.graphics.opengl.egl.EGLManager;
import androidx.graphics.opengl.egl.EGLSpec;
import androidx.graphics.utils.HandlerUtilsKt;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.bg8;
import com.oplus.aiunit.vision.cg8;
import com.oplus.aiunit.vision.eg8;
import com.oplus.aiunit.vision.fg8;
import com.oplus.aiunit.vision.zf8;
import com.oplus.channel.client.utils.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GLThread.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0000\u0018\u0000 D2\u00020\u0001:\u0002DEB6\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000fH\u0007J \u0010\u001e\u001a\u00020\u001c2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u001fj\b\u0012\u0004\u0012\u00020\u000f` H\u0007J2\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00182\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020(H\u0007J\u0010\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u0019H\u0003J,\u0010+\u001a\u0004\u0018\u00010,2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00182\u0006\u0010-\u001a\u00020(H\u0003J\"\u0010.\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102H\u0007J\u001a\u00103\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00182\b\u00101\u001a\u0004\u0018\u000102H\u0003J\u0010\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u0019H\u0003J\u0010\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u000202H\u0007J\b\u00108\u001a\u00020\tH\u0007J\u0012\u00109\u001a\u0004\u0018\u00010,2\u0006\u00105\u001a\u00020\u0019H\u0003J\u0012\u0010:\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u000102H\u0003J\u0010\u0010;\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000fH\u0007J\u001c\u0010<\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00182\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0007J\u0010\u0010=\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0018H\u0003J,\u0010>\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00182\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0007J \u0010?\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0003J\b\u0010@\u001a\u00020\u001cH\u0016J\u001a\u0010A\u001a\u00020\u001c2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102H\u0007J\"\u0010B\u001a\u00020\u001c2\u0017\u0010C\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001c0\b¢\u0006\u0002\b\u000bH\bR\u001f\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bX\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R*\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019`\u001aX\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Landroidx/graphics/opengl/GLThread;", "Landroid/os/HandlerThread;", "name", "", "mEglSpecFactory", "Lkotlin/Function0;", "Landroidx/graphics/opengl/egl/EGLSpec;", "mEglConfigFactory", "Lkotlin/Function1;", "Landroidx/graphics/opengl/egl/EGLManager;", "Landroid/opengl/EGLConfig;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "mEglContextCallback", "Ljava/util/HashSet;", "Landroidx/graphics/opengl/GLRenderer$EGLContextCallback;", "Lkotlin/collections/HashSet;", "mEglManager", "mHandler", "Landroid/os/Handler;", "mIsTearingDown", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mSurfaceSessions", "Ljava/util/HashMap;", "", "Landroidx/graphics/opengl/GLThread$SurfaceSession;", "Lkotlin/collections/HashMap;", "addEGLCallback", "", "callbacks", "addEGLCallbacks", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "attachSurface", "token", "surface", "Landroid/view/Surface;", "width", "height", "renderer", "Landroidx/graphics/opengl/GLRenderer$RenderCallback;", "attachSurfaceSessionInternal", "surfaceSession", "createEGLSurfaceForSession", "Landroid/opengl/EGLSurface;", "surfaceRenderer", "detachSurface", "cancelPending", "", Constants.METHOD_CALLBACK, "Ljava/lang/Runnable;", "detachSurfaceSessionInternal", "disposeSurfaceSession", "session", "execute", "runnable", "obtainEGLManager", "obtainEGLSurfaceForSession", "releaseResourcesInternalAndQuit", "removeEGLCallback", "requestRender", "requestRenderInternal", "resizeSurface", "resizeSurfaceSessionInternal", "start", "tearDown", "withHandler", "block", "Companion", "SurfaceSession", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGLThread.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLThread.kt\nandroidx/graphics/opengl/GLThread\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n341#1:394\n340#1,6:395\n341#1:401\n340#1,6:402\n341#1:408\n340#1,6:409\n341#1:415\n340#1,6:416\n341#1:422\n340#1,6:423\n341#1:429\n340#1,6:430\n341#1:436\n340#1,6:437\n341#1:443\n340#1,6:444\n341#1:450\n340#1,6:451\n1#2:457\n*S KotlinDebug\n*F\n+ 1 GLThread.kt\nandroidx/graphics/opengl/GLThread\n*L\n89#1:394\n89#1:395,6\n103#1:401\n103#1:402,6\n114#1:408\n114#1:409,6\n128#1:415\n128#1:416,6\n140#1:422\n140#1:423,6\n143#1:429\n143#1:430,6\n156#1:436\n156#1:437,6\n170#1:443\n170#1:444,6\n187#1:450\n187#1:451,6\n*E\n"})
/* loaded from: classes.dex */
public final class GLThread extends HandlerThread {
    public static final Companion Companion = new Companion(null);
    private static final boolean DEBUG = true;
    private static final String TAG = "GLThread";
    private final Function1<EGLManager, EGLConfig> mEglConfigFactory;
    private final HashSet<GLRenderer.EGLContextCallback> mEglContextCallback;
    private EGLManager mEglManager;
    private final Function0<EGLSpec> mEglSpecFactory;
    private Handler mHandler;
    private final AtomicBoolean mIsTearingDown;
    private final HashMap<Integer, SurfaceSession> mSurfaceSessions;

    /* compiled from: GLThread.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\nR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/graphics/opengl/GLThread$Companion;", "", "()V", "DEBUG", "", "TAG", "", RequestData.TYPE_LOG, "", NotificationCompat.CATEGORY_MESSAGE, "log$graphics_core_release", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void log$graphics_core_release(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            Log.v(GLThread.TAG, str);
        }

        private Companion() {
        }
    }

    /* compiled from: GLThread.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u001a\u0010\u0019\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013¨\u0006\u001c"}, d2 = {"Landroidx/graphics/opengl/GLThread$SurfaceSession;", "", "surfaceToken", "", "surface", "Landroid/view/Surface;", "surfaceRenderer", "Landroidx/graphics/opengl/GLRenderer$RenderCallback;", "(ILandroid/view/Surface;Landroidx/graphics/opengl/GLRenderer$RenderCallback;)V", "eglSurface", "Landroid/opengl/EGLSurface;", "getEglSurface", "()Landroid/opengl/EGLSurface;", "setEglSurface", "(Landroid/opengl/EGLSurface;)V", "height", "getHeight", "()I", "setHeight", "(I)V", "getSurface", "()Landroid/view/Surface;", "getSurfaceRenderer", "()Landroidx/graphics/opengl/GLRenderer$RenderCallback;", "getSurfaceToken", "width", "getWidth", "setWidth", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class SurfaceSession {
        private EGLSurface eglSurface;
        private int height;
        private final Surface surface;
        private final GLRenderer.RenderCallback surfaceRenderer;
        private final int surfaceToken;
        private int width;

        public SurfaceSession(int i, Surface surface, GLRenderer.RenderCallback renderCallback) {
            Intrinsics.checkNotNullParameter(renderCallback, "surfaceRenderer");
            this.surfaceToken = i;
            this.surface = surface;
            this.surfaceRenderer = renderCallback;
        }

        public final EGLSurface getEglSurface() {
            return this.eglSurface;
        }

        public final int getHeight() {
            return this.height;
        }

        public final Surface getSurface() {
            return this.surface;
        }

        public final GLRenderer.RenderCallback getSurfaceRenderer() {
            return this.surfaceRenderer;
        }

        public final int getSurfaceToken() {
            return this.surfaceToken;
        }

        public final int getWidth() {
            return this.width;
        }

        public final void setEglSurface(EGLSurface eGLSurface) {
            this.eglSurface = eGLSurface;
        }

        public final void setHeight(int i) {
            this.height = i;
        }

        public final void setWidth(int i) {
            this.width = i;
        }
    }

    public /* synthetic */ GLThread(String str, Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TAG : str, function0, function1);
    }

    /* access modifiers changed from: private */
    public static final void addEGLCallback$lambda$14$lambda$13(GLThread gLThread, GLRenderer.EGLContextCallback eGLContextCallback) {
        Intrinsics.checkNotNullParameter(gLThread, "this$0");
        Intrinsics.checkNotNullParameter(eGLContextCallback, "$callbacks");
        gLThread.mEglContextCallback.add(eGLContextCallback);
        EGLManager eGLManager = gLThread.mEglManager;
        if (eGLManager != null) {
            eGLContextCallback.onEGLContextCreated(eGLManager);
        }
    }

    /* access modifiers changed from: private */
    public static final void addEGLCallbacks$lambda$11$lambda$10(GLThread gLThread, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(gLThread, "this$0");
        Intrinsics.checkNotNullParameter(arrayList, "$callbacks");
        gLThread.mEglContextCallback.addAll(arrayList);
        EGLManager eGLManager = gLThread.mEglManager;
        if (eGLManager != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((GLRenderer.EGLContextCallback) it.next()).onEGLContextCreated(eGLManager);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void attachSurface$lambda$6$lambda$5(GLThread gLThread, int i, Surface surface, GLRenderer.RenderCallback renderCallback, int i2, int i3) {
        Intrinsics.checkNotNullParameter(gLThread, "this$0");
        Intrinsics.checkNotNullParameter(renderCallback, "$renderer");
        SurfaceSession surfaceSession = new SurfaceSession(i, surface, renderCallback);
        surfaceSession.setWidth(i2);
        surfaceSession.setHeight(i3);
        gLThread.attachSurfaceSessionInternal(surfaceSession);
    }

    @WorkerThread
    private final void attachSurfaceSessionInternal(SurfaceSession surfaceSession) {
        this.mSurfaceSessions.put(Integer.valueOf(surfaceSession.getSurfaceToken()), surfaceSession);
    }

    @WorkerThread
    private final EGLSurface createEGLSurfaceForSession(Surface surface, int i, int i2, GLRenderer.RenderCallback renderCallback) {
        EGLManager obtainEGLManager = obtainEGLManager();
        if (surface == null) {
            return null;
        }
        EGLSpec eGLSpec = obtainEGLManager.getEGLSpec();
        EGLConfig eGLConfig = obtainEGLManager.getEGLConfig();
        Intrinsics.checkNotNull(eGLConfig);
        return renderCallback.onSurfaceCreated(eGLSpec, eGLConfig, surface, i, i2);
    }

    /* access modifiers changed from: private */
    public static final void detachSurface$lambda$19$lambda$18(GLThread gLThread, int i, Runnable runnable) {
        Intrinsics.checkNotNullParameter(gLThread, "this$0");
        gLThread.detachSurfaceSessionInternal(i, runnable);
    }

    @WorkerThread
    private final void detachSurfaceSessionInternal(int i, Runnable runnable) {
        SurfaceSession remove = this.mSurfaceSessions.remove(Integer.valueOf(i));
        if (remove != null) {
            disposeSurfaceSession(remove);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @WorkerThread
    private final void disposeSurfaceSession(SurfaceSession surfaceSession) {
        EGLSurface eglSurface = surfaceSession.getEglSurface();
        if (eglSurface != null && !Intrinsics.areEqual(eglSurface, EGL14.EGL_NO_SURFACE)) {
            obtainEGLManager().getEGLSpec().eglDestroySurface(eglSurface);
            surfaceSession.setEglSurface(null);
        }
    }

    @WorkerThread
    private final EGLSurface obtainEGLSurfaceForSession(SurfaceSession surfaceSession) {
        if (surfaceSession.getEglSurface() != null) {
            return surfaceSession.getEglSurface();
        }
        EGLSurface createEGLSurfaceForSession = createEGLSurfaceForSession(surfaceSession.getSurface(), surfaceSession.getWidth(), surfaceSession.getHeight(), surfaceSession.getSurfaceRenderer());
        surfaceSession.setEglSurface(createEGLSurfaceForSession);
        return createEGLSurfaceForSession;
    }

    @WorkerThread
    private final void releaseResourcesInternalAndQuit(Runnable runnable) {
        EGLManager obtainEGLManager = obtainEGLManager();
        for (Map.Entry<Integer, SurfaceSession> entry : this.mSurfaceSessions.entrySet()) {
            disposeSurfaceSession(entry.getValue());
        }
        if (runnable != null) {
            runnable.run();
        }
        this.mSurfaceSessions.clear();
        Iterator<GLRenderer.EGLContextCallback> it = this.mEglContextCallback.iterator();
        while (it.hasNext()) {
            it.next().onEGLContextDestroyed(obtainEGLManager);
        }
        this.mEglContextCallback.clear();
        obtainEGLManager.release();
        this.mEglManager = null;
        quit();
    }

    /* access modifiers changed from: private */
    public static final void removeEGLCallback$lambda$16$lambda$15(GLThread gLThread, GLRenderer.EGLContextCallback eGLContextCallback) {
        Intrinsics.checkNotNullParameter(gLThread, "this$0");
        Intrinsics.checkNotNullParameter(eGLContextCallback, "$callbacks");
        gLThread.mEglContextCallback.remove(eGLContextCallback);
    }

    public static /* synthetic */ void requestRender$default(GLThread gLThread, int i, Runnable runnable, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            runnable = null;
        }
        gLThread.requestRender(i, runnable);
    }

    /* access modifiers changed from: private */
    public static final void requestRender$lambda$23$lambda$22(GLThread gLThread, int i, Runnable runnable) {
        Intrinsics.checkNotNullParameter(gLThread, "this$0");
        gLThread.requestRenderInternal(i);
        if (runnable != null) {
            runnable.run();
        }
    }

    @WorkerThread
    private final void requestRenderInternal(int i) {
        Companion companion = Companion;
        companion.log$graphics_core_release("requesting render for token: " + i);
        SurfaceSession surfaceSession = this.mSurfaceSessions.get(Integer.valueOf(i));
        if (surfaceSession != null) {
            EGLManager obtainEGLManager = obtainEGLManager();
            EGLSurface obtainEGLSurfaceForSession = obtainEGLSurfaceForSession(surfaceSession);
            if (obtainEGLSurfaceForSession != null) {
                EGLManager.makeCurrent$default(obtainEGLManager, obtainEGLSurfaceForSession, null, 2, null);
            } else {
                EGLManager.makeCurrent$default(obtainEGLManager, obtainEGLManager.getDefaultSurface(), null, 2, null);
            }
            int width = surfaceSession.getWidth();
            int height = surfaceSession.getHeight();
            if (width > 0 && height > 0) {
                surfaceSession.getSurfaceRenderer().onDrawFrame(obtainEGLManager);
            }
            if (obtainEGLSurfaceForSession != null) {
                obtainEGLManager.swapAndFlushBuffers();
            }
        }
    }

    public static /* synthetic */ void resizeSurface$default(GLThread gLThread, int i, int i2, int i3, Runnable runnable, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            runnable = null;
        }
        gLThread.resizeSurface(i, i2, i3, runnable);
    }

    /* access modifiers changed from: private */
    public static final void resizeSurface$lambda$8$lambda$7(GLThread gLThread, int i, int i2, int i3, Runnable runnable) {
        Intrinsics.checkNotNullParameter(gLThread, "this$0");
        gLThread.resizeSurfaceSessionInternal(i, i2, i3);
        gLThread.requestRenderInternal(i);
        if (runnable != null) {
            runnable.run();
        }
    }

    @WorkerThread
    private final void resizeSurfaceSessionInternal(int i, int i2, int i3) {
        SurfaceSession surfaceSession = this.mSurfaceSessions.get(Integer.valueOf(i));
        if (surfaceSession != null) {
            surfaceSession.setWidth(i2);
            surfaceSession.setHeight(i3);
            disposeSurfaceSession(surfaceSession);
            obtainEGLSurfaceForSession(surfaceSession);
        }
    }

    /* access modifiers changed from: private */
    public static final void start$lambda$3$lambda$2(Handler handler, GLThread gLThread) {
        Object obj;
        Intrinsics.checkNotNullParameter(handler, "$this_apply");
        Intrinsics.checkNotNullParameter(gLThread, "this$0");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(gLThread.obtainEGLManager());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            Log.e(TAG, "[start] error", r1);
        }
    }

    /* access modifiers changed from: private */
    public static final void tearDown$lambda$21$lambda$20(GLThread gLThread, Runnable runnable) {
        Intrinsics.checkNotNullParameter(gLThread, "this$0");
        gLThread.releaseResourcesInternalAndQuit(runnable);
    }

    private final void withHandler(Function1<? super Handler, Unit> function1) {
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            function1.invoke(handler);
        }
    }

    @AnyThread
    public final void addEGLCallback(GLRenderer.EGLContextCallback eGLContextCallback) {
        Intrinsics.checkNotNullParameter(eGLContextCallback, "callbacks");
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            handler.post(new Runnable(eGLContextCallback) { // from class: com.oplus.aiunit.vision.xf8
                public final /* synthetic */ GLRenderer.EGLContextCallback b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    GLThread.addEGLCallback$lambda$14$lambda$13(GLThread.this, this.b);
                }
            });
        }
    }

    @AnyThread
    public final void addEGLCallbacks(ArrayList<GLRenderer.EGLContextCallback> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "callbacks");
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            handler.post(new fg8(0, this, arrayList));
        }
    }

    @AnyThread
    public final void attachSurface(int i, Surface surface, int i2, int i3, GLRenderer.RenderCallback renderCallback) {
        Intrinsics.checkNotNullParameter(renderCallback, "renderer");
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            HandlerUtilsKt.post(handler, Integer.valueOf(i), new Runnable(i, surface, renderCallback, i2, i3) { // from class: com.oplus.aiunit.vision.yf8
                public final /* synthetic */ int b;
                public final /* synthetic */ Surface c;
                public final /* synthetic */ GLRenderer.RenderCallback d;
                public final /* synthetic */ int e;
                public final /* synthetic */ int f;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    GLThread.attachSurface$lambda$6$lambda$5(GLThread.this, this.b, this.c, this.d, this.e, this.f);
                }
            });
        }
    }

    @AnyThread
    public final void detachSurface(int i, boolean z, Runnable runnable) {
        Companion companion = Companion;
        companion.log$graphics_core_release("dispatching request to detach surface w/ token: " + i);
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            if (z) {
                handler.removeCallbacksAndMessages(Integer.valueOf(i));
            }
            HandlerUtilsKt.post(handler, Integer.valueOf(i), new Runnable(i, runnable) { // from class: com.oplus.aiunit.vision.ag8
                public final /* synthetic */ int b;
                public final /* synthetic */ Runnable c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    GLThread.detachSurface$lambda$19$lambda$18(GLThread.this, this.b, this.c);
                }
            });
        }
    }

    @AnyThread
    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            handler.post(runnable);
        }
    }

    @WorkerThread
    public final EGLManager obtainEGLManager() {
        EGLManager eGLManager = this.mEglManager;
        if (eGLManager == null) {
            eGLManager = new EGLManager(this.mEglSpecFactory.invoke());
            eGLManager.initialize();
            eGLManager.createContext(this.mEglConfigFactory.invoke(eGLManager));
            Iterator<GLRenderer.EGLContextCallback> it = this.mEglContextCallback.iterator();
            while (it.hasNext()) {
                it.next().onEGLContextCreated(eGLManager);
            }
            this.mEglManager = eGLManager;
        }
        return eGLManager;
    }

    @AnyThread
    public final void removeEGLCallback(GLRenderer.EGLContextCallback eGLContextCallback) {
        Intrinsics.checkNotNullParameter(eGLContextCallback, "callbacks");
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            handler.post(new bg8(0, this, eGLContextCallback));
        }
    }

    @AnyThread
    public final void requestRender(int i, Runnable runnable) {
        Companion companion = Companion;
        companion.log$graphics_core_release("dispatching request to render for token: " + i);
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            HandlerUtilsKt.post(handler, Integer.valueOf(i), new zf8(i, 0, this, runnable));
        }
    }

    @AnyThread
    public final void resizeSurface(int i, int i2, int i3, Runnable runnable) {
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            HandlerUtilsKt.post(handler, Integer.valueOf(i), new Runnable(i, i2, i3, runnable) { // from class: com.oplus.aiunit.vision.dg8
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;
                public final /* synthetic */ Runnable e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    GLThread.resizeSurface$lambda$8$lambda$7(GLThread.this, this.b, this.c, this.d, this.e);
                }
            });
        }
    }

    @Override // java.lang.Thread
    public void start() {
        super.start();
        Handler handler = new Handler(getLooper());
        handler.post(new cg8(0, handler, this));
        this.mHandler = handler;
    }

    @AnyThread
    public final void tearDown(boolean z, Runnable runnable) {
        Handler handler = this.mHandler;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        } else if (!this.mIsTearingDown.get()) {
            if (z) {
                handler.removeCallbacksAndMessages(null);
            }
            handler.post(new eg8(0, this, runnable));
            this.mIsTearingDown.set(true);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function0<? extends androidx.graphics.opengl.egl.EGLSpec> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super androidx.graphics.opengl.egl.EGLManager, ? extends android.opengl.EGLConfig> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GLThread(String str, Function0<? extends EGLSpec> function0, Function1<? super EGLManager, ? extends EGLConfig> function1) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function0, "mEglSpecFactory");
        Intrinsics.checkNotNullParameter(function1, "mEglConfigFactory");
        this.mEglSpecFactory = function0;
        this.mEglConfigFactory = function1;
        this.mIsTearingDown = new AtomicBoolean(false);
        this.mSurfaceSessions = new HashMap<>();
        this.mEglContextCallback = new HashSet<>();
    }
}
