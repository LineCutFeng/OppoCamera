package com.baidu.platform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.baidu.platform.comapi.util.EglConfigUtils;
import com.baidu.platform.gl.GLThreadShareLock;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.mcssdk.constant.MessageConstant$CommandId;
import com.oplus.aiunit.vision.al2;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.IntBuffer;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener {
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int RENDERMODE_WHEN_DIRTY = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final h f1080a = new h(null);
    private int b = 60;
    private final View.OnLayoutChangeListener c = new a();
    private final WeakReference<GLTextureView> d = new WeakReference<>(this);
    private g e;
    private SurfaceRenderer f;
    private boolean g;
    private GLSurfaceView.EGLConfigChooser h;
    private GLSurfaceView.EGLContextFactory i;
    private GLSurfaceView.EGLWindowSurfaceFactory j;
    private GLSurfaceView.GLWrapper k;
    private int l;
    private int m;
    private boolean n;

    /* loaded from: classes.dex */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            GLTextureView gLTextureView = GLTextureView.this;
            gLTextureView.onSurfaceTextureSizeChanged(gLTextureView.getSurfaceTexture(), i3 - i, i4 - i2);
        }
    }

    /* loaded from: classes.dex */
    public abstract class b implements GLSurfaceView.EGLConfigChooser {

        /* renamed from: a  reason: collision with root package name */
        protected int[] f1082a;

        public b(int[] iArr) {
            this.f1082a = a(iArr);
        }

        private int[] a(int[] iArr) {
            if (GLTextureView.this.m != 2 && GLTextureView.this.m != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            if (GLTextureView.this.m == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        public abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (egl10.eglChooseConfig(eGLDisplay, this.f1082a, null, 0, iArr)) {
                int i = iArr[0];
                if (i > 0) {
                    EGLConfig[] eGLConfigArr = new EGLConfig[i];
                    if (egl10.eglChooseConfig(eGLDisplay, this.f1082a, eGLConfigArr, i, iArr)) {
                        EGLConfig a2 = a(egl10, eGLDisplay, eGLConfigArr);
                        if (a2 != null) {
                            return a2;
                        }
                        throw new IllegalArgumentException("No config chosen");
                    }
                    throw new IllegalArgumentException("eglChooseConfig#2 failed");
                }
                throw new IllegalArgumentException("No configs match configSpec");
            }
            throw new IllegalArgumentException("eglChooseConfig failed");
        }
    }

    /* loaded from: classes.dex */
    public static class e implements GLSurfaceView.EGLWindowSurfaceFactory {
        private e() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                Log.e("GLTextureView", "eglCreateWindowSurface", e);
                return null;
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<GLTextureView> f1084a;
        EGL10 b;
        EGLDisplay c;
        EGLSurface d;
        EGLConfig e;
        EGLContext f;

        public f(WeakReference<GLTextureView> weakReference) {
            this.f1084a = weakReference;
        }

        public static void a(String str, String str2, int i) {
        }

        private void d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.d;
            if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                this.b.eglMakeCurrent(this.c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                GLTextureView gLTextureView = this.f1084a.get();
                if (gLTextureView != null) {
                    gLTextureView.j.destroySurface(this.b, this.c, this.d);
                }
                this.d = null;
            }
        }

        public boolean b() {
            Log.w("EglHelper", "createSurface()  tid=" + Thread.currentThread().getId());
            if (this.b == null) {
                throw new RuntimeException("egl not initialized");
            } else if (this.c == null) {
                throw new RuntimeException("eglDisplay not initialized");
            } else if (this.e != null) {
                d();
                GLTextureView gLTextureView = this.f1084a.get();
                if (gLTextureView != null) {
                    this.d = gLTextureView.j.createWindowSurface(this.b, this.c, this.e, gLTextureView.getSurfaceTexture());
                } else {
                    this.d = null;
                }
                EGLSurface eGLSurface = this.d;
                if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                    if (this.b.eglGetError() == 12299) {
                        Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                    }
                    return false;
                } else if (this.b.eglMakeCurrent(this.c, eGLSurface, eGLSurface, this.f)) {
                    return true;
                } else {
                    a("EGLHelper", "eglMakeCurrent", this.b.eglGetError());
                    return false;
                }
            } else {
                throw new RuntimeException("mEglConfig not initialized");
            }
        }

        public void c() {
            Log.w("EglHelper", "destroySurface()  tid=" + Thread.currentThread().getId());
            d();
        }

        public void e() {
            Log.w("EglHelper", "finish() tid=" + Thread.currentThread().getId());
            if (this.f != null) {
                GLTextureView gLTextureView = this.f1084a.get();
                if (gLTextureView != null) {
                    gLTextureView.i.destroyContext(this.b, this.c, this.f);
                }
                this.f = null;
            }
            EGLDisplay eGLDisplay = this.c;
            if (eGLDisplay != null) {
                this.b.eglTerminate(eGLDisplay);
                this.c = null;
            }
        }

        public void f() {
            Log.w("EglHelper", "start() tid=" + Thread.currentThread().getId());
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.b = egl10;
            EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.c = eglGetDisplay;
            if (eglGetDisplay != EGL10.EGL_NO_DISPLAY) {
                if (this.b.eglInitialize(eglGetDisplay, new int[2])) {
                    GLTextureView gLTextureView = this.f1084a.get();
                    if (gLTextureView == null) {
                        this.e = null;
                        this.f = null;
                    } else {
                        this.e = gLTextureView.h.chooseConfig(this.b, this.c);
                        this.f = gLTextureView.i.createContext(this.b, this.c, this.e);
                    }
                    EGLContext eGLContext = this.f;
                    if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                        this.f = null;
                        a("createContext");
                    }
                    Log.w("EglHelper", "createContext " + this.f + " tid=" + Thread.currentThread().getId());
                    this.d = null;
                    return;
                }
                throw new RuntimeException("eglInitialize failed");
            }
            throw new RuntimeException("eglGetDisplay failed");
        }

        public int g() {
            if (!this.b.eglSwapBuffers(this.c, this.d)) {
                return this.b.eglGetError();
            }
            return MessageConstant$CommandId.COMMAND_BASE;
        }

        public GL a() {
            GL gl = this.f.getGL();
            GLTextureView gLTextureView = this.f1084a.get();
            if (gLTextureView == null) {
                return gl;
            }
            if (gLTextureView.k != null) {
                gl = gLTextureView.k.wrap(gl);
            }
            if ((gLTextureView.l & 3) == 0) {
                return gl;
            }
            int i = 1;
            if ((gLTextureView.l & 1) == 0) {
                i = 0;
            }
            return GLDebugHelper.wrap(gl, i, (gLTextureView.l & 2) != 0 ? new i() : null);
        }

        private void a(String str) {
            b(str, this.b.eglGetError());
        }

        public static String a(String str, int i) {
            return str + " EGL failed code: " + i;
        }

        public static void b(String str, int i) {
            throw new RuntimeException(a(str, i));
        }
    }

    /* loaded from: classes.dex */
    public static class g extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1085a;
        private boolean b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean o;
        private f r;
        private WeakReference<GLTextureView> s;
        private ArrayList<Runnable> p = new ArrayList<>();
        private boolean q = true;
        private int k = 0;
        private int l = 0;
        private boolean n = true;
        private int m = 1;

        public g(WeakReference<GLTextureView> weakReference) {
            this.s = weakReference;
        }

        /* JADX WARNING: Removed duplicated region for block: B:152:0x035b  */
        /* JADX WARNING: Removed duplicated region for block: B:158:0x0373 A[Catch: all -> 0x0398, TryCatch #6 {all -> 0x0398, blocks: (B:4:0x001c, B:5:0x001e, B:107:0x024d, B:109:0x0257, B:111:0x0266, B:112:0x0268, B:119:0x027b, B:122:0x0291, B:124:0x02a2, B:130:0x02c4, B:132:0x02ef, B:134:0x02f7, B:136:0x0305, B:138:0x0313, B:142:0x0321, B:143:0x032a, B:149:0x0339, B:153:0x035c, B:156:0x0366, B:158:0x0373, B:159:0x0375, B:145:0x032c, B:146:0x0331, B:114:0x026a, B:115:0x026f, B:6:0x001f, B:8:0x0023, B:17:0x0032, B:19:0x003a, B:20:0x0048, B:22:0x004e, B:24:0x0059, B:26:0x0086, B:29:0x008c, B:31:0x00b1, B:33:0x00ba, B:36:0x00c0, B:38:0x00de, B:40:0x00e2, B:42:0x00ec, B:47:0x00f7, B:49:0x0101, B:51:0x0106, B:53:0x0121, B:55:0x012b, B:57:0x0132, B:58:0x014b, B:60:0x014f, B:63:0x0155, B:65:0x0171, B:66:0x0174, B:67:0x017f, B:69:0x0183, B:72:0x0189, B:75:0x01ad, B:76:0x01d0, B:78:0x01d6, B:82:0x01e0, B:84:0x01ea, B:86:0x01f0, B:88:0x01fa, B:89:0x0201, B:91:0x0204, B:93:0x0208, B:95:0x020c, B:96:0x0212, B:98:0x0216, B:100:0x021a, B:102:0x0220, B:104:0x0243, B:105:0x024a, B:166:0x038a, B:160:0x0376, B:161:0x0379), top: B:180:0x001c }] */
        /* JADX WARNING: Removed duplicated region for block: B:164:0x0385  */
        /* JADX WARNING: Removed duplicated region for block: B:184:0x0216 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void c() {
            /*
            // Method dump skipped, instructions count: 935
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.map.GLTextureView.g.c():void");
        }

        private boolean f() {
            if (this.d || !this.e || this.f || this.k <= 0 || this.l <= 0 || (!this.n && this.m != 1)) {
                return false;
            }
            return true;
        }

        private void j() {
            if (this.h) {
                this.r.e();
                this.h = false;
                GLTextureView.f1080a.a(this);
            }
        }

        private void k() {
            if (this.i) {
                this.i = false;
                this.r.c();
            }
        }

        public int b() {
            int i;
            synchronized (GLThreadShareLock.LOCK) {
                i = this.m;
            }
            return i;
        }

        public void d() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                Log.i("GLThread", "onPause tid=" + getId());
                this.c = true;
                obj.notifyAll();
                while (!this.b && !this.d) {
                    Log.i("Main thread", "onPause waiting for mPaused.");
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void e() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                Log.i("GLThread", "onResume tid=" + getId());
                this.c = false;
                this.n = true;
                this.o = false;
                obj.notifyAll();
                while (!this.b && this.d && !this.o) {
                    Log.i("Main thread", "onResume waiting for !mPaused.");
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void g() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f1085a = true;
                obj.notifyAll();
                while (!this.b) {
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void h() {
            this.j = true;
            GLThreadShareLock.LOCK.notifyAll();
        }

        public void i() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.n = true;
                obj.notifyAll();
            }
        }

        public void l() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.e = true;
                obj.notifyAll();
                while (this.g && !this.b) {
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void m() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.e = false;
                obj.notifyAll();
                while (!this.g && !this.b) {
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                c();
            } catch (InterruptedException unused) {
            } catch (Throwable th) {
                GLTextureView.f1080a.b(this);
                throw th;
            }
            GLTextureView.f1080a.b(this);
        }

        public boolean a() {
            return this.h && this.i && f();
        }

        public void a(int i) {
            if (i < 0 || i > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.m = i;
                obj.notifyAll();
            }
        }

        public void a(int i, int i2) {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.k = i;
                this.l = i2;
                this.q = true;
                this.n = true;
                this.o = false;
                obj.notifyAll();
                while (!this.b && !this.d && !this.o && a()) {
                    Log.i("Main thread", "onWindowResize waiting for render complete from tid=" + getId());
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void a(Runnable runnable) {
            if (runnable != null) {
                Object obj = GLThreadShareLock.LOCK;
                synchronized (obj) {
                    this.p.add(runnable);
                    obj.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        private static String f1086a = "GLThreadManager";
        private static final Class b;
        private static final Method c;
        private boolean d;
        private int e;
        private boolean f;
        private boolean g;
        private boolean h;
        private g i;

        static {
            try {
                Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
                b = cls;
                Method declaredMethod = cls.getDeclaredMethod(CloudAcrossProcDataProvider.METHOD_GET_INT, String.class, Integer.TYPE);
                c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        private h() {
        }

        public void a(g gVar) {
            if (this.i == gVar) {
                this.i = null;
            }
            GLThreadShareLock.LOCK.notifyAll();
        }

        public void b(g gVar) {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                gVar.b = true;
                if (this.i == gVar) {
                    this.i = null;
                }
                obj.notifyAll();
            }
        }

        public boolean c(g gVar) {
            g gVar2 = this.i;
            if (gVar2 == gVar || gVar2 == null) {
                this.i = gVar;
                GLThreadShareLock.LOCK.notifyAll();
                return true;
            }
            a();
            if (this.g) {
                return true;
            }
            g gVar3 = this.i;
            if (gVar3 == null) {
                return false;
            }
            gVar3.h();
            return false;
        }

        public /* synthetic */ h(a aVar) {
            this();
        }

        public void a(GL10 gl10) {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                if (!this.f) {
                    a();
                    String glGetString = gl10.glGetString(7937);
                    if (this.e < 131072) {
                        this.g = !glGetString.startsWith("Q3Dimension MSM7500 ");
                        obj.notifyAll();
                    }
                    this.h = !this.g;
                    String str = f1086a;
                    Log.w(str, "checkGLDriver renderer = \"" + glGetString + "\" multipleContextsAllowed = " + this.g + " mLimitedGLESContexts = " + this.h);
                    this.f = true;
                }
            }
        }

        public boolean b() {
            boolean z;
            synchronized (GLThreadShareLock.LOCK) {
                z = this.h;
            }
            return z;
        }

        public boolean c() {
            boolean z;
            synchronized (GLThreadShareLock.LOCK) {
                a();
                z = !this.g;
            }
            return z;
        }

        private void a() {
            if (!this.d) {
                try {
                    this.e = ((Integer) c.invoke(null, "ro.opengles.version", 0)).intValue();
                } catch (Exception unused) {
                    this.e = 65536;
                }
                if (this.e >= 131072) {
                    this.g = true;
                }
                String str = f1086a;
                Log.w(str, "checkGLESVersion mGLESVersion = " + this.e + " mMultipleGLESContextsAllowed = " + this.g);
                this.d = true;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class i extends Writer {

        /* renamed from: a  reason: collision with root package name */
        private StringBuilder f1087a = new StringBuilder();

        private void a() {
            if (this.f1087a.length() > 0) {
                StringBuilder sb = this.f1087a;
                sb.delete(0, sb.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    a();
                } else {
                    this.f1087a.append(c);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class j extends c {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public j(boolean r10) {
            /*
                r8 = this;
                com.baidu.platform.comapi.map.GLTextureView.this = r9
                r2 = 8
                r3 = 8
                r4 = 8
                r5 = 0
                if (r10 == 0) goto L_0x000e
                r10 = 16
                goto L_0x000f
            L_0x000e:
                r10 = 0
            L_0x000f:
                r6 = r10
                r7 = 0
                r0 = r8
                r1 = r9
                r0.<init>(r2, r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.map.GLTextureView.j.<init>(com.baidu.platform.comapi.map.GLTextureView, boolean):void");
        }
    }

    public GLTextureView(Context context) {
        super(context);
        c();
    }

    public Bitmap captureImageFromSurface(int i2, int i3, int i4, int i5, Object obj, Bitmap.Config config) {
        return a(i2, i3, i4, i5, (GL10) obj, config);
    }

    @Override // java.lang.Object
    public void finalize() {
        try {
            g gVar = this.e;
            if (gVar != null) {
                gVar.g();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.l;
    }

    public int getFPS() {
        return this.b;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.n;
    }

    public int getRenderMode() {
        return this.e.b();
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        int i2;
        super.onAttachedToWindow();
        al2.a(new StringBuilder("onAttachedToWindow reattach ="), this.g, "GLTextureView");
        if (this.g && this.f != null) {
            g gVar = this.e;
            if (gVar != null) {
                i2 = gVar.b();
            } else {
                i2 = 1;
            }
            g gVar2 = new g(this.d);
            this.e = gVar2;
            if (i2 != 1) {
                gVar2.a(i2);
            }
            this.e.start();
        }
        this.g = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        Log.d("GLTextureView", "onDetachedFromWindow");
        g gVar = this.e;
        if (gVar != null) {
            gVar.g();
        }
        this.g = true;
        super.onDetachedFromWindow();
    }

    public void onPause() {
        g gVar = this.e;
        if (gVar != null) {
            gVar.d();
        }
    }

    public void onResume() {
        g gVar = this.e;
        if (gVar != null) {
            gVar.e();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        surfaceCreated(surfaceTexture);
        surfaceChanged(surfaceTexture, 0, i2, i3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceDestroyed(surfaceTexture);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        surfaceChanged(surfaceTexture, 0, i2, i3);
    }

    public void queueEvent(Runnable runnable) {
        g gVar = this.e;
        if (gVar != null) {
            gVar.a(runnable);
        }
    }

    public void requestRender() {
        g gVar = this.e;
        if (gVar != null) {
            gVar.i();
        }
    }

    public void setDebugFlags(int i2) {
        this.l = i2;
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        b();
        this.h = eGLConfigChooser;
    }

    public void setEGLContextClientVersion(int i2) {
        b();
        this.m = i2;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        b();
        this.i = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        b();
        this.j = eGLWindowSurfaceFactory;
    }

    public void setFPS(int i2) {
        this.b = i2;
    }

    public void setGLWrapper(GLSurfaceView.GLWrapper gLWrapper) {
        this.k = gLWrapper;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.n = z;
    }

    public void setRenderMode(int i2) {
        this.e.a(i2);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:? */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.opengl.GLSurfaceView$EGLContextFactory] */
    /* JADX WARN: Type inference failed for: r0v7 */
    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        boolean z;
        b();
        if (this.h == null) {
            z = 1;
            try {
                if (EglConfigUtils.isSupportConfig(8, 8, 8, 0, 24, 8, 0, 0)) {
                    setEGLConfigChooser(8, 8, 8, 0, 24, 8);
                } else {
                    setEGLConfigChooser(true);
                }
            } catch (IllegalArgumentException unused) {
                setEGLConfigChooser(z);
            }
        }
        z = this.i;
        if (z == 0) {
            this.i = new d(this, null);
        }
        if (this.j == null) {
            this.j = new e(null);
        }
        this.f = surfaceRenderer;
        g gVar = new g(this.d);
        this.e = gVar;
        gVar.start();
    }

    public void surfaceChanged(SurfaceTexture surfaceTexture, int i2, int i3, int i4) {
        g gVar = this.e;
        if (gVar != null) {
            gVar.a(i3, i4);
        }
    }

    public void surfaceCreated(SurfaceTexture surfaceTexture) {
        g gVar = this.e;
        if (gVar != null) {
            gVar.l();
        }
    }

    public void surfaceDestroyed(SurfaceTexture surfaceTexture) {
        g gVar = this.e;
        if (gVar != null) {
            gVar.m();
        }
    }

    /* loaded from: classes.dex */
    public class d implements GLSurfaceView.EGLContextFactory {

        /* renamed from: a  reason: collision with root package name */
        private int f1083a;

        private d() {
            this.f1083a = 12440;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f1083a, GLTextureView.this.m, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (GLTextureView.this.m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                f.b("eglDestroyContex", egl10.eglGetError());
            }
        }

        public /* synthetic */ d(GLTextureView gLTextureView, a aVar) {
            this();
        }
    }

    private void b() {
        if (this.e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    private void c() {
        setSurfaceTextureListener(this);
        addOnLayoutChangeListener(this.c);
    }

    private Bitmap a(int i2, int i3, int i4, int i5, GL10 gl10, Bitmap.Config config) {
        int i6 = i4 * i5;
        int[] iArr = new int[i6];
        int[] iArr2 = new int[i6];
        IntBuffer wrap = IntBuffer.wrap(iArr);
        wrap.position(0);
        try {
            gl10.glReadPixels(i2, i3, i4, i5, 6408, 5121, wrap);
            for (int i7 = 0; i7 < i5; i7++) {
                int i8 = i7 * i4;
                int i9 = ((i5 - i7) - 1) * i4;
                for (int i10 = 0; i10 < i4; i10++) {
                    int i11 = iArr[i8 + i10];
                    iArr2[i9 + i10] = (i11 & -16711936) | ((i11 << 16) & 16711680) | ((i11 >> 16) & 255);
                }
            }
            if (config == null) {
                return Bitmap.createBitmap(iArr2, i4, i5, Bitmap.Config.ARGB_8888);
            }
            return Bitmap.createBitmap(iArr2, i4, i5, config);
        } catch (GLException unused) {
            return null;
        } catch (OutOfMemoryError e2) {
            Log.e("OutOfMemoryError", " createBitmap cause OutOfMemoryError : " + e2.getMessage());
            return null;
        }
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new j(z));
    }

    public void setEGLConfigChooser(int i2, int i3, int i4, int i5, int i6, int i7) {
        setEGLConfigChooser(new c(i2, i3, i4, i5, i6, i7));
    }

    public void setEGLConfigChooser(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        setEGLConfigChooser(new c(i2, i3, i4, i5, i6, i7, i8));
    }

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    /* loaded from: classes.dex */
    public class c extends b {
        private int[] c;
        protected int d;
        protected int e;
        protected int f;
        protected int g;
        protected int h;
        protected int i;
        protected int j;

        public c(int i, int i2, int i3, int i4, int i5, int i6) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
            this.c = new int[1];
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = i6;
            this.j = 1;
        }

        @Override // com.baidu.platform.comapi.map.GLTextureView.b
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            EGLConfig eGLConfig = null;
            for (EGLConfig eGLConfig2 : eGLConfigArr) {
                int a2 = a(egl10, eGLDisplay, eGLConfig2, 12325, 0);
                int a3 = a(egl10, eGLDisplay, eGLConfig2, 12326, 0);
                if (a2 >= this.h && a3 >= this.i) {
                    int a4 = a(egl10, eGLDisplay, eGLConfig2, 12324, 0);
                    int a5 = a(egl10, eGLDisplay, eGLConfig2, 12323, 0);
                    int a6 = a(egl10, eGLDisplay, eGLConfig2, 12322, 0);
                    int a7 = a(egl10, eGLDisplay, eGLConfig2, 12321, 0);
                    if (a4 == this.d && a5 == this.e && a6 == this.f && a7 == this.g) {
                        if (eGLConfig == null) {
                            eGLConfig = eGLConfig2;
                        }
                        if (a(egl10, eGLDisplay, eGLConfig2, 12337, 0) == this.j) {
                            return eGLConfig2;
                        }
                    }
                }
            }
            return eGLConfig;
        }

        public c(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12338, 1, 12337, i7, 12344});
            this.c = new int[1];
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = i6;
            this.j = i7;
        }

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.c) ? this.c[0] : i2;
        }
    }

    public GLTextureView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        c();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
