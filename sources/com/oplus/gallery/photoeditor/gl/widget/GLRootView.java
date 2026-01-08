package com.oplus.gallery.photoeditor.gl.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Process;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.WindowManager;
import com.oplus.aiunit.vision.a3b;
import com.oplus.aiunit.vision.a6i;
import com.oplus.aiunit.vision.cm0;
import com.oplus.aiunit.vision.dma;
import com.oplus.aiunit.vision.es6;
import com.oplus.aiunit.vision.gy2;
import com.oplus.aiunit.vision.hg8;
import com.oplus.aiunit.vision.hzl;
import com.oplus.aiunit.vision.j4a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.m8h;
import com.oplus.aiunit.vision.mk4;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.pe8;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qe8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.sdd;
import com.oplus.aiunit.vision.sga;
import com.oplus.aiunit.vision.t28;
import com.oplus.aiunit.vision.tf8;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.uf8;
import com.oplus.aiunit.vision.vgd;
import com.oplus.aiunit.vision.w6n;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$styleable;
import com.oplus.gallery.photoeditor.gl.widget.a;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes10.dex */
public class GLRootView extends GLSurfaceView implements GLSurfaceView.Renderer, a {
    public static final /* synthetic */ int O = 0;
    public boolean A;
    public final boolean B;
    public final k C;
    public tf8 D;
    public boolean E;
    public final CopyOnWriteArrayList F;
    public final Choreographer G;
    public final a H;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<gy2> f15131a;
    public final PriorityBlockingQueue b;
    public final j c;
    public final ReentrantLock d;
    public final Condition e;
    public uf8 f;
    public hg8 g;
    public sga h;
    public int i;
    public int j;
    public volatile boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public View u;
    public WindowManager v;
    public sdd w;
    public final ArrayList<a.b> x;
    public final ArrayList<a.c> y;
    public boolean z;

    /* loaded from: classes10.dex */
    public class a implements Choreographer.FrameCallback {
        public a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            GLRootView gLRootView = GLRootView.this;
            GLRootView.k(gLRootView);
            synchronized (gLRootView.y) {
                Iterator<a.c> it = gLRootView.y.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            }
        }
    }

    /* loaded from: classes10.dex */
    public class b implements GLSurfaceView.EGLWindowSurfaceFactory {
        public b() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public final EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            int[] iArr;
            mk4 mk4 = mk4.f7211a;
            mk4.getClass();
            if (!mk4.e) {
                mk4.getClass();
                if (!mk4.f) {
                    iArr = null;
                    return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, iArr);
                }
            }
            iArr = new int[]{12445, 13456, 12344};
            return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, iArr);
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public final void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* loaded from: classes10.dex */
    public class c implements GLSurfaceView.EGLContextFactory {
        public c() {
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public final EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            EGLContext eglCreateContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 3, 12344});
            if (eglCreateContext != null) {
                int i = GLRootView.O;
                GLRootView.this.getClass();
            }
            return eglCreateContext;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public final void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                kg8.n("GLRootView", "[destroyContext] display:" + eGLDisplay + " context: " + eGLContext);
            }
        }
    }

    /* loaded from: classes10.dex */
    public class d implements Comparator<a.AbstractC0968a> {
        public d() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(a.AbstractC0968a aVar, a.AbstractC0968a aVar2) {
            a.AbstractC0968a aVar3 = aVar;
            a.AbstractC0968a aVar4 = aVar2;
            int i = aVar4.f15140a - aVar3.f15140a;
            if (i == 0) {
                return (int) (aVar3.b - aVar4.b);
            }
            return i;
        }
    }

    /* loaded from: classes10.dex */
    public class e implements Function<j4a, Object> {
        public e() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.util.function.Function
        public final Object apply(j4a j4a) {
            j4a j4a2 = j4a;
            k kVar = GLRootView.this.C;
            synchronized (kVar.f15139a) {
                kVar.f15139a.put(j4a2, null);
            }
            return null;
        }
    }

    /* loaded from: classes10.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = GLRootView.O;
            GLRootView gLRootView = GLRootView.this;
            gLRootView.getClass();
            View findViewById = gLRootView.getRootView().findViewById(R$id.picture_gl_root_cover);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    /* loaded from: classes10.dex */
    public interface g {
    }

    /* loaded from: classes10.dex */
    public interface h {
    }

    /* loaded from: classes10.dex */
    public interface i {
        void a(GLCanvas gLCanvas);
    }

    /* loaded from: classes10.dex */
    public class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15138a = false;

        public j() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (GLRootView.this.b) {
                boolean z = false;
                this.f15138a = false;
                if (!GLRootView.this.b.isEmpty()) {
                    a.AbstractC0968a aVar = (a.AbstractC0968a) GLRootView.this.b.poll();
                    GLRootView.this.d.lock();
                    try {
                        GLRootView gLRootView = GLRootView.this;
                        if (!gLRootView.p) {
                            synchronized (gLRootView.b) {
                                if (!GLRootView.this.b.contains(aVar)) {
                                    GLRootView.this.b.offer(aVar);
                                }
                            }
                        } else {
                            if (aVar != null) {
                                z = aVar.b(gLRootView.f);
                            }
                            synchronized (GLRootView.this.b) {
                                if (z || !GLRootView.this.b.isEmpty()) {
                                    GLRootView.this.d.unlock();
                                    synchronized (GLRootView.this.b) {
                                        if (z) {
                                            if (!GLRootView.this.b.contains(aVar)) {
                                                aVar.getClass();
                                                aVar.b = System.nanoTime();
                                                GLRootView.this.b.offer(aVar);
                                            }
                                        }
                                        if (!GLRootView.this.k && !this.f15138a) {
                                            this.f15138a = true;
                                            GLRootView.this.queueEvent(this);
                                        }
                                    }
                                }
                            }
                        }
                    } finally {
                        GLRootView.this.d.unlock();
                    }
                }
            }
        }
    }

    /* loaded from: classes10.dex */
    public static class k {

        /* renamed from: a  reason: collision with root package name */
        public final WeakHashMap<j4a, Object> f15139a = new WeakHashMap<>();
    }

    public GLRootView(Context context) {
        this(context, null);
    }

    private int getSystemDisplayRotation() {
        if (this.v == null) {
            this.v = (WindowManager) getContext().getSystemService("window");
        }
        return this.v.getDefaultDisplay().getRotation();
    }

    public static void k(GLRootView gLRootView) {
        super.requestRender();
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final boolean a() {
        sga sga = this.h;
        if (sga != null) {
            return sga.a();
        }
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final void b(a.AbstractC0968a aVar) {
        synchronized (this.b) {
            if (aVar != null) {
                if (!this.b.contains(aVar)) {
                    aVar.b = System.nanoTime();
                    this.b.offer(aVar);
                    j jVar = this.c;
                    if (!jVar.f15138a) {
                        jVar.f15138a = true;
                        GLRootView.this.queueEvent(jVar);
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final void c() {
        int i2;
        if (!vgd.b()) {
            i2 = VideoUtils.VIDEO_RESOLUTION_1280;
        } else {
            i2 = 1792;
        }
        setSystemUiVisibility(i2);
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final void d() {
        setSystemUiVisibility(getSystemUiVisibility());
        if (this.D == null) {
            this.D = new tf8(this);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.D);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ReentrantLock reentrantLock = this.d;
        boolean z = false;
        if (!this.A || !isEnabled()) {
            return false;
        }
        qi8.d("TouchEvent");
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.l = false;
        } else if (!this.l && action != 0) {
            qi8.g();
            return false;
        }
        try {
            reentrantLock.lock();
            hg8 hg8 = this.g;
            if (hg8 != null && hg8.b(motionEvent)) {
                z = true;
            }
            if (action == 0 && z) {
                this.l = true;
            }
            return z;
        } finally {
            reentrantLock.unlock();
            qi8.g();
        }
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final void e() {
        ReentrantLock reentrantLock = this.d;
        try {
            if (reentrantLock.isLocked() && reentrantLock.isHeldByCurrentThread()) {
                reentrantLock.unlock();
            }
        } catch (Exception e2) {
            kg8.e("GLRootView", "unlockRenderThread", e2);
        }
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final void f() {
        setZOrderOnTop(false);
    }

    @Override // android.opengl.GLSurfaceView, java.lang.Object
    public final void finalize() {
        try {
            m();
        } finally {
            super.finalize();
        }
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final void g() {
        this.d.lock();
    }

    public int getDisplayRotation() {
        return this.i;
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final void h(es6 es6) {
        synchronized (this.y) {
            if (es6 != null) {
                this.y.remove(es6);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final void i(es6 es6) {
        synchronized (this.y) {
            if (es6 != null) {
                this.y.add(es6);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public final void j() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            if (this.g != null) {
                int i2 = this.j;
                if ((i2 & 2) == 0) {
                    if ((i2 & 1) != 0) {
                        this.j = i2 | 2;
                        requestRender();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void l() {
        boolean z;
        uf8 uf8 = this.f;
        synchronized (uf8.m) {
            try {
                a3b a3b = uf8.m;
                int i2 = a3b.b;
                z = false;
                if (i2 > 0) {
                    qe8 qe8 = uf8.w;
                    int[] iArr = a3b.f1771a;
                    qe8.getClass();
                    GLES20.glDeleteTextures(i2, iArr, 0);
                    pe8.q();
                    a3b.b = 0;
                    if (a3b.f1771a.length != 8) {
                        a3b.f1771a = new int[8];
                    }
                }
                a3b a3b2 = uf8.n;
                int i3 = a3b2.b;
                if (i3 > 0) {
                    qe8 qe82 = uf8.w;
                    int[] iArr2 = a3b2.f1771a;
                    qe82.getClass();
                    GLES20.glDeleteBuffers(i3, iArr2, 0);
                    pe8.q();
                    a3b2.b = 0;
                    if (a3b2.f1771a.length != 8) {
                        a3b2.f1771a = new int[8];
                    }
                }
            } finally {
            }
        }
        w6n.t = 0;
        this.k = false;
        int i4 = this.j;
        if ((i4 & 2) != 0) {
            this.j = i4 & -3;
            int width = getWidth();
            int height = getHeight();
            this.i = getSystemDisplayRotation();
            if (!(width == this.s && height == this.t)) {
                this.s = width;
                this.t = height;
            }
            hg8 hg8 = this.g;
            if (!(hg8 == null || width == 0 || height == 0)) {
                hg8.u(0, 0, width, height);
            }
        }
        this.f.l(-1);
        hg8 hg82 = this.g;
        if (hg82 != null) {
            hg82.G(this.f);
        }
        this.f.j();
        if (!this.f15131a.isEmpty()) {
            long j2 = t28.f10190a;
            int size = this.f15131a.size();
            for (int i5 = 0; i5 < size; i5++) {
                gy2 gy2 = this.f15131a.get(i5);
                gy2.e = 0;
                gy2.f6952a = j2;
            }
            this.f15131a.clear();
        }
        if (w6n.t > 100) {
            z = true;
        }
        if (z) {
            requestRender();
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    j jVar = this.c;
                    if (!jVar.f15138a) {
                        jVar.f15138a = true;
                        GLRootView.this.queueEvent(jVar);
                    }
                }
            } finally {
            }
        }
        if ((this.j & 4) != 0) {
            sdd sdd = this.w;
            if (sdd != null) {
                sdd.a();
            }
            if (vgd.b()) {
                synchronized (this.x) {
                    Iterator<a.b> it = this.x.iterator();
                    while (it.hasNext()) {
                        it.next().a();
                    }
                }
            }
            this.j &= -5;
        }
        if (this.o) {
            this.f.V(getContext().getColor(R$color.common_white));
            this.f.t();
        }
    }

    @Override // android.view.View
    public final void layout(int i2, int i3, int i4, int i5) {
        sga sga = this.h;
        if (sga != null) {
            this.i = sga.b();
        } else {
            this.i = getSystemDisplayRotation();
        }
        super.layout(i2, i3, i4, i5);
    }

    public final void m() {
        ReentrantLock reentrantLock = this.d;
        kg8.e("GLRootView", "unfreeze", null);
        try {
            reentrantLock.lock();
            this.e.signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        m();
        super.onDetachedFromWindow();
    }

    /* JADX INFO: finally extract failed */
    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        t28.f10190a = SystemClock.uptimeMillis();
        qi8.d("Draw.Lock");
        try {
            this.d.lock();
            qi8.g();
            qi8.d("Draw.freeze");
            qi8.g();
            qi8.d("Draw.draw");
            l();
            this.d.unlock();
            qi8.g();
            if (this.m) {
                this.m = false;
                post(new f());
            }
        } catch (Throwable th) {
            this.d.unlock();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2;
        boolean z3;
        sdd sdd = this.w;
        boolean z4 = false;
        if (sdd != null) {
            z2 = sdd.a();
        } else {
            z2 = false;
        }
        boolean z5 = !qol.b(this);
        if (z5 != this.z) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 != this.r) {
            z4 = true;
        }
        if (z4 || z3) {
            this.j |= 4;
            this.r = z2;
            this.z = z5;
        }
        StringBuilder b2 = nx9.b("onLayout, changed = ", z, ", visibleChanged = ", z4, ", gestureChanged = ");
        cm0.b(b2, z3, ", isNavBarShowing = ", z2, ", isGestureBarEnable = ");
        b2.append(z5);
        b2.append(", left = ");
        b2.append(i2);
        b2.append(", top = ");
        u61.b(b2, i3, ", right = ", i4, ", bottom = ");
        b2.append(i5);
        kg8.d("GLRootView", b2.toString());
        if (z) {
            j();
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        m();
        try {
            this.d.lock();
            this.q = false;
            this.p = false;
            this.d.unlock();
            super.onPause();
            uf8 uf8 = this.f;
            if (uf8 != null) {
                synchronized (uf8.M) {
                    for (GLCanvas.a aVar : uf8.M) {
                        aVar.onPause();
                    }
                }
            }
        } catch (Throwable th) {
            this.d.unlock();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        try {
            this.d.lock();
            this.q = true;
            this.d.unlock();
            super.onResume();
            uf8 uf8 = this.f;
            if (uf8 != null) {
                synchronized (uf8.M) {
                    for (GLCanvas.a aVar : uf8.M) {
                        aVar.onResume();
                    }
                }
            }
        } catch (Throwable th) {
            this.d.unlock();
            throw th;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i2, int i3) {
        hg8 hg8 = this.g;
        if (hg8 != null) {
            hg8.B();
        }
        Process.setThreadPriority(-4);
        if (i2 <= 480 || i3 <= 480) {
            this.f.getClass();
            GLES20.glEnable(3024);
        }
        this.f.Y(i2, i3);
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        if (glIsEnabled) {
            GLES20.glDisable(3089);
        }
        GLES20.glClear(16384);
        if (glIsEnabled) {
            GLES20.glEnable(3089);
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        a6i a2;
        ThreadLocal<hzl> threadLocal = hzl.c;
        hzl.a.a().a(this.f);
        a6i.a aVar = a6i.c;
        synchronized (a6i.class) {
            a2 = a6i.c.a();
        }
        a2.a();
        this.d.lock();
        try {
            uf8 uf8 = this.f;
            if (uf8 != null) {
                qe8 qe8 = uf8.w;
                if (qe8 instanceof qe8) {
                    qe8.b = null;
                }
            }
            uf8 uf82 = new uf8();
            this.f = uf82;
            uf82.e = this.E;
            kg8.e("GLRootView", "onSurfaceCreated, GLCanvas is initialized by " + this.f + ", mIsActive: " + this.q, null);
            if (this.q) {
                this.p = true;
            }
            uf8 uf83 = this.f;
            uf83.w.b = new e();
            wp4.d.c = tgc.m(uf83.P());
            Iterator it = this.F.iterator();
            while (it.hasNext()) {
                ((i) it.next()).a(this.f);
            }
            k kVar = this.C;
            synchronized (kVar.f15139a) {
                for (j4a j4a : kVar.f15139a.keySet()) {
                    j4a.reset();
                }
            }
            this.d.unlock();
            int P = this.f.P();
            if (P < m6m.g) {
                m6m.g = P;
            }
            setRenderMode(0);
        } catch (Throwable th) {
            this.d.unlock();
            throw th;
        }
    }

    @Override // android.opengl.GLSurfaceView, com.oplus.gallery.photoeditor.gl.widget.a
    public final void requestRender() {
        if (this.n) {
            kg8.K("GLRootView", "requestRender Activity.finish() so return", null);
        } else if (!this.k) {
            this.k = true;
            this.G.postFrameCallback(this.H);
        }
    }

    public void setBackground(View view) {
        this.u = view;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        View view = this.u;
        if (view != null) {
            if (view.getVisibility() != 0) {
                this.u.setVisibility(0);
            }
            this.u.setBackgroundColor(i2);
            this.u.invalidate();
        }
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a
    public void setContentPane(hg8 hg8) {
        a6i a2;
        hg8 hg82 = this.g;
        if (hg82 != hg8) {
            if (hg82 != null) {
                if (this.l) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    this.g.b(obtain);
                    obtain.recycle();
                    this.l = false;
                }
                this.g.y();
                k kVar = this.C;
                synchronized (kVar.f15139a) {
                    for (j4a j4a : kVar.f15139a.keySet()) {
                        j4a.d();
                    }
                }
                ThreadLocal<hzl> threadLocal = hzl.c;
                hzl.a.a().a(this.f);
                a6i.a aVar = a6i.c;
                synchronized (a6i.class) {
                    a2 = a6i.c.a();
                }
                a2.a();
            }
            this.g = hg8;
            if (hg8 != null) {
                hg8.x(this);
                j();
            }
        }
    }

    public void setDrawWhiteBackground(boolean z) {
        this.o = z;
    }

    public void setFinish(boolean z) {
        this.n = z;
    }

    public void setMultiWindowManager(sdd sdd) {
        this.w = sdd;
        setShowNavBarOrGestureBar(sdd.a());
    }

    public void setOrientationManager(sga sga) {
        this.h = sga;
    }

    public synchronized void setShowNavBarOrGestureBar(boolean z) {
        this.r = z;
    }

    public void setTouchable(boolean z) {
        kg8.I("GLRootView", "setTouchable, touchable = " + z);
        this.A = z;
    }

    public void setUseTexturePool(boolean z) {
        this.E = z;
        uf8 uf8 = this.f;
        if (uf8 != null) {
            uf8.e = z;
        }
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        m();
        super.surfaceChanged(surfaceHolder, i2, i3, i4);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        m();
        super.surfaceCreated(surfaceHolder);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        kg8.e("GLRootView", "surfaceDestroyed", null);
        m();
        super.surfaceDestroyed(surfaceHolder);
        uf8 uf8 = this.f;
        if (uf8 != null) {
            qe8 qe8 = uf8.w;
            if (qe8 instanceof qe8) {
                qe8.b = null;
            }
        }
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        m();
        super.surfaceRedrawNeeded(surfaceHolder);
    }

    public GLRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15131a = new ArrayList<>();
        this.c = new j();
        ReentrantLock reentrantLock = new ReentrantLock();
        this.d = reentrantLock;
        this.e = reentrantLock.newCondition();
        this.i = 0;
        this.j = 2;
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = 0;
        this.t = 0;
        this.x = new ArrayList<>();
        this.y = new ArrayList<>();
        this.z = !qol.b(this);
        this.A = true;
        this.B = false;
        this.C = new k();
        this.E = true;
        this.F = new CopyOnWriteArrayList();
        this.G = Choreographer.getInstance();
        this.H = new a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.picture3d_GLRootView);
            this.B = obtainStyledAttributes.getBoolean(R$styleable.picture3d_GLRootView_picture3d_glRootViewZOrderOnTop, false);
            obtainStyledAttributes.recycle();
        }
        this.j |= 1;
        setBackgroundDrawable(null);
        setEGLContextClientVersion(3);
        int i2 = m8h.f7080a;
        if (ps7.i()) {
            setEGLConfigChooser(10, 10, 10, 2, 16, 0);
        } else {
            setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        }
        getHolder().setFormat(-3);
        setEGLWindowSurfaceFactory(new b());
        setEGLContextFactory(new c());
        setRenderer(this);
        setZOrderOnTop(this.B);
        this.v = (WindowManager) context.getSystemService("window");
        this.b = new PriorityBlockingQueue(11, new d());
    }

    public void setCoverListener(g gVar) {
    }

    public void setEGLContextCreatedCallback(h hVar) {
    }

    public void setGLContextCreator(dma dma) {
    }
}
