package com.oplus.gallery.photoeditor.base;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.co;
import com.oplus.aiunit.vision.cy8;
import com.oplus.aiunit.vision.dzk;
import com.oplus.aiunit.vision.hg8;
import com.oplus.aiunit.vision.hia;
import com.oplus.aiunit.vision.hs6;
import com.oplus.aiunit.vision.jt6;
import com.oplus.aiunit.vision.jy8;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l9e;
import com.oplus.aiunit.vision.ohl;
import com.oplus.aiunit.vision.pe8;
import com.oplus.aiunit.vision.rm4;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.uf8;
import com.oplus.aiunit.vision.wed;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.xri;
import com.oplus.aiunit.vision.yyl;
import com.oplus.aiunit.vision.zy1;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Vector;
import com.oplus.gallery.photoeditor.gl.texure.AnimationGradientTexture;
import com.oplus.gallery.photoeditor.screennail.PreviewScreenNail;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PhotoEditorView extends hg8 implements l9e, cy8.a, cy8.c {
    public float Q;
    public hia R;
    public final boolean Z;
    public final cy8 d0;
    public wed e0;
    public PreviewScreenNail p;
    public yyl q;
    public yyl r;
    public wed s;
    public wed t;
    public zy1 u;
    public c v;
    public d w;
    public final jy8 y;
    public final CopyOnWriteArrayList m = new CopyOnWriteArrayList();
    public final PathInterpolator n = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public final CopyOnWriteArrayList<f> o = new CopyOnWriteArrayList<>();
    public g x = null;
    public PreviewMode z = PreviewMode.PREVIEW;
    public cy8 A = null;
    public RectF B = new RectF();
    public boolean C = false;
    public boolean D = true;
    public boolean E = false;
    public boolean F = false;
    public boolean G = true;
    public boolean H = false;
    public float O = 1.0f;
    public float P = 0.0f;
    public boolean S = false;
    public boolean U = false;
    public boolean V = false;
    public boolean W = false;
    public boolean X = false;
    public boolean Y = false;
    public h a0 = null;
    public final CopyOnWriteArrayList<e> b0 = new CopyOnWriteArrayList<>();
    public ConcurrentLinkedQueue<Matrix> c0 = null;
    public boolean f0 = false;
    public boolean g0 = false;
    public a h0 = a.UNINITIALIZED;
    public int T = wp4.d.b;

    /* loaded from: classes10.dex */
    public enum PreviewMode {
        EDIT,
        PREVIEW
    }

    /* loaded from: classes10.dex */
    public enum a {
        UNINITIALIZED,
        STARTED,
        ENDED
    }

    /* loaded from: classes10.dex */
    public interface b {
        void n();

        void onAnimationEnd(int i);

        void onAnimationStart(int i);
    }

    /* loaded from: classes10.dex */
    public interface c {
    }

    /* loaded from: classes10.dex */
    public interface d {
    }

    /* loaded from: classes10.dex */
    public interface e {
        void a();

        void b(Matrix matrix);
    }

    /* loaded from: classes10.dex */
    public interface f {
        void a(int i);
    }

    /* loaded from: classes10.dex */
    public interface g {
        void c();
    }

    /* loaded from: classes10.dex */
    public interface h {
    }

    public PhotoEditorView(BaseActivity baseActivity, boolean z) {
        this.Z = true;
        this.Z = z;
        this.y = new jy8(baseActivity, this);
        cy8 cy8 = new cy8();
        this.d0 = cy8;
        cy8.S(wp4.d.d, wp4.d.e);
        cy8.B = this;
        cy8.d(this);
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final boolean C(MotionEvent motionEvent) {
        RectF rectF;
        RectF rectF2;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        h hVar = this.a0;
        if (hVar != null) {
            jt6 jt6 = (jt6) ((co) hVar).f2917a;
            Intrinsics.checkNotNullParameter(jt6, "this$0");
            if (motionEvent.getAction() == 0) {
                jt6.c.h0(true);
                jt6.c.b0.add(jt6.G);
            }
            ohl ohl = jt6.O;
            Intrinsics.checkNotNull(motionEvent);
            ohl.getClass();
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            SuperTextSelectionLayout superTextSelectionLayout = ohl.e;
            if (superTextSelectionLayout != null) {
                z = superTextSelectionLayout.d(motionEvent);
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        if (this.z == PreviewMode.PREVIEW) {
            RectF u = this.A.u();
            cy8 cy8 = this.A;
            if (cy8 != null) {
                rectF = cy8.t();
            } else {
                rectF = null;
            }
            cy8 cy82 = this.A;
            synchronized (cy82) {
                rectF2 = cy82.l;
            }
            if (!(u == null || rectF == null)) {
                float width = u.width();
                float height = u.height();
                float width2 = rectF.width();
                float height2 = rectF.height();
                if (width < width2) {
                    float max = Math.max(width, Math.min(rectF2.width(), width2));
                    f2 = rectF.centerX() - (max / 2.0f);
                    f3 = max + f2;
                } else {
                    f2 = rectF.left;
                    f3 = rectF.right;
                }
                if (height < height2) {
                    float max2 = Math.max(height, Math.min(rectF2.height(), height2));
                    f4 = rectF.centerY() - (max2 / 2.0f);
                    f5 = max2 + f4;
                } else {
                    float f6 = rectF.top;
                    float f7 = rectF.bottom;
                    f4 = f6;
                    f5 = f7;
                }
                cy8 cy83 = this.A;
                if (cy83 != null) {
                    cy83.P(f2, f4, f3, f5);
                }
            }
        }
        t();
        return this.y.a(motionEvent);
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void G(uf8 uf8) {
        Matrix matrix;
        T t;
        boolean z;
        if (!this.g0) {
            CopyOnWriteArrayList<e> copyOnWriteArrayList = this.b0;
            if (copyOnWriteArrayList != null) {
                Iterator<e> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            }
            if (this.U) {
                uf8.V(wp4.d.f11805a);
            } else if (this.X) {
                uf8.V(0);
            } else {
                uf8.V(wp4.d.b);
            }
            uf8.t();
            if (!this.W) {
                H(uf8);
            }
            wed wed = this.e0;
            cy8 cy8 = this.d0;
            if (wed != null) {
                cy8.e();
            }
            if (this.A.e() || this.S) {
                cy8 cy82 = this.A;
                if (cy82.F || cy82.G) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    t();
                }
            }
            d dVar = this.w;
            if (!(dVar == null || (t = xri.this.r) == 0)) {
                t.k();
            }
            if (this.H) {
                if (this.p != null) {
                    if (this.V) {
                        cy8 cy83 = this.A;
                        synchronized (cy83) {
                            cy83.h.makeFinalMatrix(cy83.r(), cy83.s());
                            matrix = cy83.h.getFinalMatrix();
                        }
                    } else {
                        matrix = this.A.c();
                    }
                    if (copyOnWriteArrayList != null) {
                        Iterator<e> it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            it2.next().b(matrix);
                        }
                    }
                    uf8.l(-1);
                    uf8.R(matrix.getMatrix());
                    this.p.draw(uf8);
                    uf8.j();
                }
            } else if (this.e0 != null) {
                uf8.l(-1);
                uf8.U(this.A.A.c / 255.0f);
                T(uf8);
                uf8.j();
                uf8.l(-1);
                uf8.U(cy8.A.c / 255.0f);
                wed wed2 = this.e0;
                if (wed2 != null) {
                    if (!wed2.q(wed2.n)) {
                        wed2.r(uf8, wed2.n);
                    }
                    Matrix c2 = cy8.c();
                    uf8.l(-1);
                    uf8.R(c2.getMatrix());
                    if (wed2.e != 0) {
                        wed2.k(0, 0, uf8);
                    }
                    uf8.T();
                    uf8.j();
                }
                uf8.j();
            } else if (this.W) {
                uf8.l(-1);
                Q(uf8, 1.0f - this.Q, ViewCompat.MEASURED_STATE_MASK);
                uf8.j();
                Q(uf8, this.Q, wp4.d.b);
                uf8.U(1.0f - this.Q);
                R(uf8, this.u, this.q, false);
                yyl yyl = this.r;
                float f2 = this.Q;
                if (yyl == null) {
                    kg8.K("PhotoEditorView", "renderCoverTexture, destTexture is null", null);
                    return;
                }
                uf8.l(-1);
                uf8.U(f2);
                yyl.b(uf8);
                uf8.j();
            } else if (this.u != null) {
                kg8.e("PhotoEditorView", "render: renderMultiTexture with mBackgroundTexture", null);
                R(uf8, this.u, this.q, true);
            } else {
                wed wed3 = this.s;
                if (wed3 != null) {
                    S(uf8, this.q, wed3, this.t);
                    return;
                }
                wed wed4 = this.t;
                if (wed4 != null) {
                    S(uf8, this.q, wed4, null);
                } else {
                    T(uf8);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void H(uf8 uf8) {
        uf8.L(0.0f, 0.0f, (float) s(), (float) p(), this.T);
    }

    public final void M(b bVar) {
        if (bVar != null) {
            this.m.add(bVar);
        }
    }

    public final void N(int i) {
        CopyOnWriteArrayList<f> copyOnWriteArrayList = this.o;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<f> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().a(i);
            }
        }
    }

    public final void O(Rect rect) {
        if (rect != null && !rect.isEmpty()) {
            this.B.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
            PreviewScreenNail previewScreenNail = this.p;
            if (previewScreenNail != null && previewScreenNail.getVisibleRect() != null) {
                this.p.getVisibleRect().set(rect);
            }
        }
    }

    public final void P(b bVar) {
        if (bVar != null) {
            this.m.remove(bVar);
        }
    }

    public final void Q(uf8 uf8, float f2, int i) {
        Float valueOf = Float.valueOf(f2);
        Float valueOf2 = Float.valueOf(0.0f);
        Float valueOf3 = Float.valueOf(1.0f);
        uf8.L(0.0f, 0.0f, (float) s(), (float) p(), Color.argb(((Float) tgc.f(Float.valueOf((1.0f - ((Float) tgc.f(valueOf, valueOf2, valueOf3)).floatValue()) * (((float) ((i >> 24) & 255)) / 255.0f)), valueOf2, valueOf3)).floatValue(), ((float) ((i >> 16) & 255)) / 255.0f, ((float) ((i >> 8) & 255)) / 255.0f, ((float) ((i >> 0) & 255)) / 255.0f));
    }

    public final void R(uf8 uf8, zy1 zy1, yyl yyl, boolean z) {
        if (zy1 == null || yyl == null) {
            kg8.K("PhotoEditorView", "renderMultiTexture, destTexture is null", null);
            return;
        }
        if (!yyl.g()) {
            kg8.K("PhotoEditorView", "renderMultiTexture, overlayTexture  isContentValid", null);
            yyl.n(uf8);
        }
        uf8.l(-1);
        Matrix c2 = this.A.c();
        hia hia = this.R;
        RectF rectF = yyl.c;
        RectF rectF2 = yyl.b;
        if (hia != null) {
            c2 = hia.b(c2);
            rectF2.set(this.R.a(rectF2));
            rectF.set(this.R.c(rectF, rectF2));
        }
        float[] matrix = c2.getMatrix();
        if (z) {
            uf8.R(matrix);
        }
        if (zy1.getTarget() == -2) {
            AnimationGradientTexture animationGradientTexture = (AnimationGradientTexture) zy1;
            Intrinsics.checkNotNullParameter(uf8, "canvas");
            animationGradientTexture.m(uf8, animationGradientTexture.o, animationGradientTexture.n);
        } else {
            zy1.m(uf8, rectF, rectF2);
        }
        boolean glIsEnabled = GLES20.glIsEnabled(3042);
        yyl.f12773a.v = false;
        yyl.b(uf8);
        pe8.J(glIsEnabled);
        uf8.j();
    }

    public final void S(uf8 uf8, yyl yyl, wed wed, wed wed2) {
        yyl yyl2;
        if (yyl == null) {
            kg8.K("PhotoEditorView", "renderMultiTexture, destTexture is null", null);
            return;
        }
        if (!yyl.g() && (yyl2 = this.q) != null && !yyl2.g()) {
            yyl2.n(uf8);
        }
        if (wed != null && !wed.q(wed.n)) {
            wed.r(uf8, wed.n);
        }
        if (wed2 != null && !wed2.q(wed2.n)) {
            wed2.r(uf8, wed2.n);
        }
        Matrix c2 = this.A.c();
        uf8.l(-1);
        uf8.R(c2.getMatrix());
        uf8.F(yyl.f12773a, wed, yyl.f(), yyl.d());
        if (wed2 != null) {
            uf8.c(wed2, 0, 0, yyl.f(), yyl.d());
        }
        uf8.j();
    }

    public final void T(uf8 uf8) {
        yyl yyl;
        float f2;
        float[] partialAreaPointList;
        if (!this.Y && (yyl = this.q) != null) {
            if (!yyl.g() && !yyl.g()) {
                yyl.n(uf8);
            }
            Matrix c2 = this.A.c();
            CopyOnWriteArrayList<e> copyOnWriteArrayList = this.b0;
            if (copyOnWriteArrayList != null) {
                Iterator<e> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().b(c2);
                }
            }
            ConcurrentLinkedQueue<Matrix> concurrentLinkedQueue = this.c0;
            if (concurrentLinkedQueue != null) {
                if (concurrentLinkedQueue.isEmpty()) {
                    this.c0.add(c2);
                }
                this.c0.add(c2);
                c2 = this.c0.poll();
            }
            if (c2 != null) {
                uf8.l(-1);
                float[] matrix = c2.getMatrix();
                cy8 cy8 = this.A;
                synchronized (cy8) {
                    f2 = cy8.H;
                }
                uf8.b0(f2);
                uf8.R(matrix);
                cy8 cy82 = this.A;
                synchronized (cy82) {
                    partialAreaPointList = cy82.g.getPartialAreaPointList(cy82.r.width(), cy82.r.height(), cy82.p);
                }
                if (partialAreaPointList != null) {
                    boolean glIsEnabled = GLES20.glIsEnabled(3042);
                    boolean booleanValue = Boolean.valueOf(yyl.f12773a.v).booleanValue();
                    rm4 rm4 = yyl.f12773a;
                    rm4.v = false;
                    if (!rm4.u()) {
                        yyl.f12773a.x(uf8);
                    }
                    RectF rectF = yyl.b;
                    uf8.H(yyl.f12773a, partialAreaPointList, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height());
                    yyl.f12773a.v = Boolean.valueOf(booleanValue).booleanValue();
                    pe8.J(glIsEnabled);
                } else {
                    yyl.a(uf8);
                }
                uf8.T();
                uf8.j();
            }
        }
    }

    public final void U(boolean z) {
        cy8 cy8 = this.A;
        if (cy8 != null) {
            cy8.F(z);
            t();
        }
    }

    public final void V(AnimationGradientTexture animationGradientTexture) {
        kg8.e("PhotoEditorView", "setBackgroundTexture: texture = " + animationGradientTexture, null);
        zy1 zy1 = this.u;
        if (zy1 != null) {
            zy1.o();
        }
        this.u = animationGradientTexture;
        t();
    }

    public final void W(RectF rectF, boolean z, int i) {
        cy8 cy8 = this.d0;
        if (rectF != null) {
            kg8.e("PhotoEditorView", String.format(Locale.ENGLISH, "[setDisplayRect] display rect is [%f, %f - %f, %f]", Float.valueOf(rectF.left), Float.valueOf(rectF.top), Float.valueOf(rectF.right), Float.valueOf(rectF.bottom)), null);
            this.A.Q(rectF, z, i);
            cy8.Q(rectF, z, i);
        }
        if (this.e0 != null) {
            cy8 cy82 = this.A;
            dzk dzk = cy82.A;
            dzk.c = 0.0f;
            dzk.d = 255.0f;
            cy82.E();
            dzk dzk2 = cy8.A;
            dzk2.c = 255.0f;
            dzk2.d = 0.0f;
            cy8.E();
            cy8 cy83 = this.A;
            PathInterpolator pathInterpolator = this.n;
            cy83.V(333, pathInterpolator, false);
            cy8.V(333, pathInterpolator, false);
        } else {
            f0();
        }
        t();
    }

    public final void X() {
        cy8 cy8 = this.A;
        dzk dzk = cy8.A;
        dzk.c = 0.0f;
        dzk.d = 255.0f;
        cy8.E();
    }

    public final void Y(wed wed) {
        wed wed2 = this.t;
        if (wed2 != wed) {
            if (wed2 != null) {
                wed2.n();
            }
            this.t = wed;
            t();
            return;
        }
        kg8.e("PhotoEditorView", "setHighlightTexture repeated", null);
    }

    public final void Z(boolean z) {
        this.S = z;
        if (z) {
            t();
        }
    }

    public final void a0(wed wed) {
        wed wed2 = this.s;
        if (wed2 != wed) {
            if (wed2 != null) {
                wed2.n();
            }
            this.s = wed;
        }
        t();
    }

    public final void b0(@Nullable wed wed, boolean z) {
        this.f0 = true;
        wed wed2 = this.e0;
        if (wed2 != wed) {
            if (wed2 != null) {
                wed2.n();
            }
            this.e0 = wed;
            if (wed != null) {
                int i = wed.f13182a;
                int i2 = wed.b;
                cy8 cy8 = this.d0;
                cy8.R(i, i2);
                dzk dzk = cy8.A;
                if (z) {
                    dzk.c = 0.0f;
                    dzk.d = 255.0f;
                    cy8.E();
                    return;
                }
                dzk.c = 255.0f;
                dzk.d = 0.0f;
                cy8.E();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public final void c(int i) {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((b) it.next()).n();
        }
        t();
    }

    public final void c0(PreviewScreenNail previewScreenNail) {
        this.p = previewScreenNail;
        if (previewScreenNail != null && this.H) {
            this.A.R(previewScreenNail.getWidth(), this.p.getHeight());
        }
        f0();
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        if (!this.D) {
            return false;
        }
        float f8 = f7 / this.O;
        float f9 = f4 - this.P;
        if (!this.A.A()) {
            if (!(kdj == null || Float.compare(f8, 1.0f) == 0)) {
                PointF pointF = kdj.i;
                if (bi8.g0()) {
                    kg8.d("PhotoEditorView", "dampingScaleAndAngle centerP x:" + pointF.x + " y:" + pointF.y + " scale:" + f8);
                }
                this.A.I(f8, pointF.x, pointF.y);
            }
            Float.compare(f9, 0.0f);
        }
        this.O = f7;
        this.P = f4;
        return true;
    }

    public final void d0(yyl yyl) {
        if (bi8.A() == 1) {
            kg8.e("PhotoEditorView", "[setTexture] texture: " + yyl + ", \nstack: " + Log.getStackTraceString(new Throwable()), null);
        }
        if (this.q == yyl) {
            t();
            return;
        }
        this.q = yyl;
        if (yyl != null) {
            g gVar = this.x;
            if (gVar != null) {
                gVar.c();
            }
            yyl yyl2 = this.q;
            Boolean valueOf = Boolean.valueOf(this.Z);
            yyl2.f12773a.v = valueOf.booleanValue();
            this.A.R(this.q.f(), this.q.d());
            t();
        }
    }

    public final void e0(yyl yyl) {
        if (this.q == null) {
            kg8.G(5, "PhotoEditorView", "[setTextureNotInvalidate] mTexture is null");
        }
        this.q = yyl;
        Boolean valueOf = Boolean.valueOf(this.Z);
        yyl.f12773a.v = valueOf.booleanValue();
    }

    public final synchronized void f0() {
        if (this.p != null && this.A.B() && !this.E) {
            kg8.A("PhotoEditorView", "[setupAnimatorToOpeningTransform] reverting to opening animation");
            RectF visibleRect = this.p.getVisibleRect();
            RectF u = this.A.u();
            if (!(visibleRect == null || u == null)) {
                this.A.W(visibleRect, u);
                cy8 cy8 = this.A;
                if (cy8.E) {
                    cy8.V(333, this.n, true);
                } else {
                    Vector.setDiffFactor(0.7f);
                }
                this.F = true;
                this.E = true;
                N(1);
            }
            cy8 cy82 = this.A;
            cy82.d = true;
            cy82.F(false);
            this.A.d = false;
        }
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean g() {
        return true;
    }

    public final void g0(boolean z) {
        PreviewScreenNail previewScreenNail;
        if (this.H != z) {
            this.H = z;
            if (!z || (previewScreenNail = this.p) == null) {
                yyl yyl = this.q;
                if (yyl != null) {
                    this.A.R(yyl.f(), this.q.d());
                }
            } else {
                this.A.R(previewScreenNail.getWidth(), this.p.getHeight());
            }
            t();
        }
    }

    public final void h0(boolean z) {
        if (z) {
            this.c0 = new ConcurrentLinkedQueue<>();
            return;
        }
        ConcurrentLinkedQueue<Matrix> concurrentLinkedQueue = this.c0;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
            this.c0 = null;
        }
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        if (!this.D) {
            return false;
        }
        this.O = f7;
        this.P = f4;
        return true;
    }

    public final void i0(Size size) {
        this.A.R(size.getWidth(), size.getHeight());
        t();
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        return true;
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public final void m(int i) {
        wed wed;
        this.h0 = a.ENDED;
        if (this.F) {
            this.F = false;
            N(2);
        }
        if (this.f0 && (wed = this.e0) != null) {
            wed.n();
            this.e0 = null;
        }
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onAnimationEnd(i);
        }
        t();
    }

    @Override // com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        cy8 cy8 = this.A;
        if (cy8 != null) {
            cy8.K();
            this.A.N();
        }
        if (!this.C) {
            return true;
        }
        this.C = false;
        c cVar = this.v;
        if (cVar == null) {
            return true;
        }
        ((hs6) cVar).c();
        return true;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean o() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public final void onAnimationStart(int i) {
        this.h0 = a.STARTED;
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onAnimationStart(i);
        }
        t();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        cy8 cy8 = this.A;
        if (cy8 == null || !cy8.C()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.o("PhotoEditorView", "[onDoubleTap] revert", null);
            this.A.F(true);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return this.G;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        if (this.G) {
            this.C = true;
            c cVar = this.v;
            if (cVar != null) {
                ((hs6) cVar).a();
            }
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (!this.D) {
            return false;
        }
        if (this.A.A()) {
            return true;
        }
        this.A.M(f2, f3);
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void B() {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void z(boolean z, int i, int i2, int i3, int i4) {
    }
}
