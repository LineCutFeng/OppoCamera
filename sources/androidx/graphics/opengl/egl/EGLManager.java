package androidx.graphics.opengl.egl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import androidx.graphics.opengl.egl.EGLConfigAttributes;
import androidx.opengl.EGLExt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EGLManager.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 72\u00020\u0001:\u00017B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u000eJ\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020\u001fJ\u0010\u0010-\u001a\u0004\u0018\u00010\u000e2\u0006\u0010.\u001a\u00020/J\u001a\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020\u00062\b\b\u0002\u00102\u001a\u00020\u0006H\u0007J\u0010\u00103\u001a\u00020*2\u0006\u00104\u001a\u00020\u0006H\u0002J\u0006\u00105\u001a\u00020*J\u0006\u00106\u001a\u00020*R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00128G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Landroidx/graphics/opengl/egl/EGLManager;", "", "eglSpec", "Landroidx/graphics/opengl/egl/EGLSpec;", "(Landroidx/graphics/opengl/egl/EGLSpec;)V", "currentDrawSurface", "Landroid/opengl/EGLSurface;", "getCurrentDrawSurface", "()Landroid/opengl/EGLSurface;", "currentReadSurface", "getCurrentReadSurface", "defaultSurface", "getDefaultSurface", "eglConfig", "Landroid/opengl/EGLConfig;", "getEGLConfig", "()Landroid/opengl/EGLConfig;", "eglContext", "Landroid/opengl/EGLContext;", "getEGLContext", "()Landroid/opengl/EGLContext;", "getEGLSpec", "()Landroidx/graphics/opengl/egl/EGLSpec;", "eglVersion", "Landroidx/graphics/opengl/egl/EGLVersion;", "getEGLVersion", "()Landroidx/graphics/opengl/egl/EGLVersion;", "mEglConfig", "mEglContext", "mEglExtensions", "", "", "mEglSpec", "mEglVersion", "mIsSingleBuffered", "", "mPBufferSurface", "mQueryResult", "", "createContext", "config", "initialize", "", "isExtensionSupported", "extensionName", "loadConfig", "configAttributes", "Landroidx/graphics/opengl/egl/EGLConfigAttributes;", "makeCurrent", "drawSurface", "readSurface", "querySurface", "surface", "release", "swapAndFlushBuffers", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEGLManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EGLManager.kt\nandroidx/graphics/opengl/egl/EGLManager\n+ 2 EGLConfigAttributes.kt\nandroidx/graphics/opengl/egl/EGLConfigAttributesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n47#2:230\n1#3:231\n1#3:232\n*S KotlinDebug\n*F\n+ 1 EGLManager.kt\nandroidx/graphics/opengl/egl/EGLManager\n*L\n78#1:230\n78#1:231\n*E\n"})
/* loaded from: classes.dex */
public final class EGLManager {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "EglManager";
    private EGLConfig mEglConfig;
    private EGLContext mEglContext;
    private Set<String> mEglExtensions;
    private final EGLSpec mEglSpec;
    private EGLVersion mEglVersion;
    private boolean mIsSingleBuffered;
    private EGLSurface mPBufferSurface;
    private int[] mQueryResult;

    /* compiled from: EGLManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/graphics/opengl/egl/EGLManager$Companion;", "", "()V", "TAG", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public EGLManager() {
        this(null, 1, null);
    }

    public static /* synthetic */ boolean makeCurrent$default(EGLManager eGLManager, EGLSurface eGLSurface, EGLSurface eGLSurface2, int i, Object obj) {
        if ((i & 2) != 0) {
            eGLSurface2 = eGLSurface;
        }
        return eGLManager.makeCurrent(eGLSurface, eGLSurface2);
    }

    private final void querySurface(EGLSurface eGLSurface) {
        boolean z = false;
        if (Intrinsics.areEqual(eGLSurface, EGL14.EGL_NO_SURFACE)) {
            this.mIsSingleBuffered = false;
            return;
        }
        int[] iArr = this.mQueryResult;
        if (iArr == null) {
            iArr = new int[1];
            this.mQueryResult = iArr;
        }
        if (getEGLSpec().eglQuerySurface(eGLSurface, 12422, iArr, 0)) {
            if (iArr[0] == 12421) {
                z = true;
            }
            this.mIsSingleBuffered = z;
        }
    }

    public final EGLContext createContext(EGLConfig eGLConfig) {
        EGLSurface eGLSurface;
        Intrinsics.checkNotNullParameter(eGLConfig, "config");
        EGLContext eglCreateContext = getEGLSpec().eglCreateContext(eGLConfig);
        if (eglCreateContext != EGL14.EGL_NO_CONTEXT) {
            if (isExtensionSupported(EGLExt.EGL_KHR_SURFACELESS_CONTEXT)) {
                eGLSurface = EGL14.EGL_NO_SURFACE;
                Intrinsics.checkNotNullExpressionValue(eGLSurface, "{\n                    EG…SURFACE\n                }");
            } else {
                EGLConfigAttributes.Builder builder = new EGLConfigAttributes.Builder();
                builder.to(12375, 1);
                builder.to(12374, 1);
                eGLSurface = getEGLSpec().eglCreatePBufferSurface(eGLConfig, builder.build());
            }
            if (getEGLSpec().eglMakeCurrent(eglCreateContext, eGLSurface, eGLSurface)) {
                this.mPBufferSurface = eGLSurface;
                this.mEglContext = eglCreateContext;
                this.mEglConfig = eGLConfig;
            } else {
                throw new EGLException(getEGLSpec().eglGetError(), "Unable to make default surface current");
            }
        } else {
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            Intrinsics.checkNotNullExpressionValue(eGLSurface2, "EGL_NO_SURFACE");
            this.mPBufferSurface = eGLSurface2;
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
            this.mEglContext = eGLContext;
            this.mEglConfig = null;
        }
        return eglCreateContext;
    }

    public final EGLSurface getCurrentDrawSurface() {
        return getEGLSpec().eglGetCurrentDrawSurface();
    }

    public final EGLSurface getCurrentReadSurface() {
        return getEGLSpec().eglGetCurrentReadSurface();
    }

    public final EGLSurface getDefaultSurface() {
        return this.mPBufferSurface;
    }

    @JvmName(name = "getEGLConfig")
    public final EGLConfig getEGLConfig() {
        return this.mEglConfig;
    }

    @JvmName(name = "getEGLContext")
    public final EGLContext getEGLContext() {
        return this.mEglContext;
    }

    @JvmName(name = "getEGLSpec")
    public final EGLSpec getEGLSpec() {
        return this.mEglSpec;
    }

    @JvmName(name = "getEGLVersion")
    public final EGLVersion getEGLVersion() {
        return this.mEglVersion;
    }

    public final void initialize() {
        if (this.mEglContext == EGL14.EGL_NO_CONTEXT) {
            this.mEglVersion = getEGLSpec().eglInitialize();
            this.mEglExtensions = EGLExt.Companion.parseExtensions(getEGLSpec().eglQueryString(12373));
        }
    }

    public final boolean isExtensionSupported(String str) {
        Intrinsics.checkNotNullParameter(str, "extensionName");
        Set<String> set = this.mEglExtensions;
        if (set != null) {
            return set.contains(str);
        }
        return false;
    }

    public final EGLConfig loadConfig(EGLConfigAttributes eGLConfigAttributes) {
        Intrinsics.checkNotNullParameter(eGLConfigAttributes, "configAttributes");
        return getEGLSpec().loadConfig(eGLConfigAttributes);
    }

    @JvmOverloads
    public final boolean makeCurrent(EGLSurface eGLSurface) {
        Intrinsics.checkNotNullParameter(eGLSurface, "drawSurface");
        return makeCurrent$default(this, eGLSurface, null, 2, null);
    }

    public final void release() {
        EGLContext eGLContext = this.mEglContext;
        if (!Intrinsics.areEqual(eGLContext, EGL14.EGL_NO_CONTEXT)) {
            getEGLSpec().eglDestroyContext(eGLContext);
            EGLSurface eGLSurface = this.mPBufferSurface;
            if (!Intrinsics.areEqual(eGLSurface, EGL14.EGL_NO_SURFACE)) {
                getEGLSpec().eglDestroySurface(eGLSurface);
            }
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            Intrinsics.checkNotNullExpressionValue(eGLSurface2, "EGL_NO_SURFACE");
            this.mPBufferSurface = eGLSurface2;
            EGLSpec eGLSpec = getEGLSpec();
            EGLContext eGLContext2 = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(eGLContext2, "EGL_NO_CONTEXT");
            EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
            Intrinsics.checkNotNullExpressionValue(eGLSurface3, "EGL_NO_SURFACE");
            EGLSurface eGLSurface4 = EGL14.EGL_NO_SURFACE;
            Intrinsics.checkNotNullExpressionValue(eGLSurface4, "EGL_NO_SURFACE");
            eGLSpec.eglMakeCurrent(eGLContext2, eGLSurface3, eGLSurface4);
            this.mEglVersion = EGLVersion.Unknown;
            EGLContext eGLContext3 = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(eGLContext3, "EGL_NO_CONTEXT");
            this.mEglContext = eGLContext3;
            this.mEglConfig = null;
            this.mEglExtensions = null;
        }
    }

    public final void swapAndFlushBuffers() {
        if (this.mIsSingleBuffered) {
            GLES20.glFlush();
        }
        getEGLSpec().eglSwapBuffers(getCurrentDrawSurface());
    }

    public EGLManager(EGLSpec eGLSpec) {
        Intrinsics.checkNotNullParameter(eGLSpec, "eglSpec");
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        Intrinsics.checkNotNullExpressionValue(eGLSurface, "EGL_NO_SURFACE");
        this.mPBufferSurface = eGLSurface;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
        this.mEglContext = eGLContext;
        this.mEglVersion = EGLVersion.Unknown;
        this.mEglSpec = eGLSpec;
    }

    @JvmOverloads
    public final boolean makeCurrent(EGLSurface eGLSurface, EGLSurface eGLSurface2) {
        Intrinsics.checkNotNullParameter(eGLSurface, "drawSurface");
        Intrinsics.checkNotNullParameter(eGLSurface2, "readSurface");
        boolean eglMakeCurrent = getEGLSpec().eglMakeCurrent(this.mEglContext, eGLSurface, eGLSurface2);
        if (eglMakeCurrent) {
            querySurface(eGLSurface);
        }
        return eglMakeCurrent;
    }

    public /* synthetic */ EGLManager(EGLSpec eGLSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? EGLSpec.V14 : eGLSpec);
    }
}
