package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.anim.RenderMode;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: EffectiveAnimationDrawable.java */
/* loaded from: classes7.dex */
public final class az6 extends Drawable implements Drawable.Callback, Animatable {
    public Rect A;
    public RectF B;
    public lgb C;
    public Rect D;
    public Rect E;
    public RectF F;
    public RectF G;
    public Matrix H;
    public Matrix O;

    /* renamed from: a  reason: collision with root package name */
    public ky6 f2156a;
    public final zz6 b;
    public final a h;
    @Nullable
    public ira i;
    @Nullable
    public String j;
    @Nullable
    public l48 k;
    @Nullable
    public Map<String, Typeface> l;
    @Nullable
    public String m;
    public boolean n;
    @Nullable
    public com.oplus.anim.model.layer.b q;
    public boolean s;
    public boolean t;
    public boolean u;
    public Bitmap y;
    public Canvas z;
    public boolean c = true;
    public boolean d = false;
    public boolean e = false;
    public c f = c.NONE;
    public final ArrayList<b> g = new ArrayList<>();
    public boolean o = false;
    public boolean p = true;
    public int r = 255;
    public RenderMode v = RenderMode.AUTOMATIC;
    public boolean w = false;
    public final Matrix x = new Matrix();
    public boolean P = false;

    /* compiled from: EffectiveAnimationDrawable.java */
    /* loaded from: classes7.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f;
            az6 az6 = az6.this;
            com.oplus.anim.model.layer.b bVar = az6.q;
            if (bVar != null) {
                zz6 zz6 = az6.b;
                ky6 ky6 = zz6.m;
                if (ky6 == null) {
                    f = 0.0f;
                } else {
                    float f2 = zz6.i;
                    float f3 = ky6.k;
                    f = (f2 - f3) / (ky6.l - f3);
                }
                bVar.s(f);
            }
        }
    }

    /* compiled from: EffectiveAnimationDrawable.java */
    /* loaded from: classes7.dex */
    public interface b {
        void run();
    }

    /* compiled from: EffectiveAnimationDrawable.java */
    /* loaded from: classes7.dex */
    public enum c {
        NONE,
        PLAY,
        RESUME
    }

    public az6() {
        zz6 zz6 = new zz6();
        this.b = zz6;
        a aVar = new a();
        this.h = aVar;
        zz6.addUpdateListener(aVar);
    }

    public static void f(RectF rectF, Rect rect) {
        rect.set((int) Math.floor((double) rectF.left), (int) Math.floor((double) rectF.top), (int) Math.ceil((double) rectF.right), (int) Math.ceil((double) rectF.bottom));
    }

    public final <T> void a(web web, T t, @Nullable a07<T> a07) {
        float f;
        com.oplus.anim.model.layer.b bVar = this.q;
        if (bVar == null) {
            this.g.add(new b(web, t, a07) { // from class: com.oplus.aiunit.vision.zy6
                public final /* synthetic */ web b;
                public final /* synthetic */ Object c;
                public final /* synthetic */ a07 d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.a(this.b, this.c, this.d);
                }
            });
            return;
        }
        boolean z = true;
        if (web == web.c) {
            bVar.f(a07, t);
        } else {
            yeb yeb = web.b;
            if (yeb != null) {
                yeb.f(a07, t);
            } else {
                List<web> m = m(web);
                for (int i = 0; i < m.size(); i++) {
                    m.get(i).b.f(a07, t);
                }
                z = true ^ m.isEmpty();
            }
        }
        if (z) {
            invalidateSelf();
            if (t == cz6.E) {
                zz6 zz6 = this.b;
                ky6 ky6 = zz6.m;
                if (ky6 == null) {
                    f = 0.0f;
                } else {
                    float f2 = zz6.i;
                    float f3 = ky6.k;
                    f = (f2 - f3) / (ky6.l - f3);
                }
                z(f);
            }
        }
    }

    public final boolean b() {
        if (this.c || this.d) {
            return true;
        }
        return false;
    }

    public final void c() {
        ky6 ky6 = this.f2156a;
        if (ky6 != null) {
            JsonReader.a aVar = xkb.f12156a;
            Rect rect = ky6.j;
            com.oplus.anim.model.layer.b bVar = new com.oplus.anim.model.layer.b(this, new Layer(Collections.emptyList(), ky6, "__container", -1, Layer.LayerType.PRE_COMP, -1, null, Collections.emptyList(), new qw0(), 0, 0, 0, 0.0f, 0.0f, (float) rect.width(), (float) rect.height(), null, null, Collections.emptyList(), Layer.MatteType.NONE, null, false, null, null), ky6.i, ky6);
            this.q = bVar;
            if (this.t) {
                bVar.r(true);
            }
            this.q.J = this.p;
        }
    }

    public final void d() {
        zz6 zz6 = this.b;
        if (zz6.n) {
            zz6.cancel();
            if (!isVisible()) {
                this.f = c.NONE;
            }
        }
        this.f2156a = null;
        this.q = null;
        this.i = null;
        zz6.m = null;
        zz6.k = -2.1474836E9f;
        zz6.l = 2.1474836E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (this.e) {
            try {
                if (this.w) {
                    l(canvas, this.q);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused) {
                l0c.f6569a.getClass();
            }
        } else if (this.w) {
            l(canvas, this.q);
        } else {
            g(canvas);
        }
        this.P = false;
        hgb.a();
    }

    public final void e() {
        ky6 ky6 = this.f2156a;
        if (ky6 != null) {
            this.w = this.v.useSoftwareRendering(Build.VERSION.SDK_INT, ky6.n, ky6.o);
        }
    }

    public final void g(Canvas canvas) {
        com.oplus.anim.model.layer.b bVar = this.q;
        ky6 ky6 = this.f2156a;
        if (bVar != null && ky6 != null) {
            Matrix matrix = this.x;
            matrix.reset();
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                matrix.preScale(((float) bounds.width()) / ((float) ky6.j.width()), ((float) bounds.height()) / ((float) ky6.j.height()));
                matrix.preTranslate((float) bounds.left, (float) bounds.top);
            }
            bVar.c(canvas, matrix, this.r);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            return -1;
        }
        return ky6.j.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            return -1;
        }
        return ky6.j.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final l48 h() {
        if (getCallback() == null) {
            return null;
        }
        if (this.k == null) {
            l48 l48 = new l48(getCallback());
            this.k = l48;
            String str = this.m;
            if (str != null) {
                l48.e = str;
            }
        }
        return this.k;
    }

    public final ira i() {
        Context context;
        boolean z;
        ira ira = this.i;
        if (ira != null) {
            Drawable.Callback callback = getCallback();
            if (callback != null && (callback instanceof View)) {
                context = ((View) callback).getContext();
            } else {
                context = null;
            }
            Context context2 = ira.f5612a;
            if (!(context == null && context2 == null) && !context2.equals(context)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                this.i = null;
            }
        }
        if (this.i == null) {
            this.i = new ira(getCallback(), this.j, this.f2156a.d);
        }
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (!this.P) {
            this.P = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        zz6 zz6 = this.b;
        if (zz6 == null) {
            return false;
        }
        return zz6.n;
    }

    public final void j() {
        this.g.clear();
        zz6 zz6 = this.b;
        zz6.j(true);
        zz6.h();
        Iterator it = zz6.c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(zz6);
        }
        if (!isVisible()) {
            this.f = c.NONE;
        }
    }

    @MainThread
    public final void k() {
        float f;
        float f2;
        if (this.q == null) {
            this.g.add(new b() { // from class: com.oplus.aiunit.vision.py6
                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.k();
                }
            });
            return;
        }
        e();
        boolean b2 = b();
        zz6 zz6 = this.b;
        if (b2 || zz6.getRepeatCount() == 0) {
            if (isVisible()) {
                zz6.n = true;
                zz6.i();
                boolean g = zz6.g();
                Iterator it = zz6.b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(zz6, g);
                }
                if (zz6.g()) {
                    f2 = zz6.e();
                } else {
                    f2 = zz6.f();
                }
                zz6.n((float) ((int) f2));
                zz6.g = 0;
                zz6.j = 0;
                if (zz6.n) {
                    zz6.j(false);
                    Choreographer.getInstance().postFrameCallback(zz6);
                }
                this.f = c.NONE;
            } else {
                this.f = c.PLAY;
            }
        }
        if (!b()) {
            if (zz6.e < 0.0f) {
                f = zz6.f();
            } else {
                f = zz6.e();
            }
            o((int) f);
            zz6.d();
            if (!isVisible()) {
                this.f = c.NONE;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x00eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(android.graphics.Canvas r10, com.oplus.anim.model.layer.b r11) {
        /*
        // Method dump skipped, instructions count: 427
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.az6.l(android.graphics.Canvas, com.oplus.anim.model.layer.b):void");
    }

    public final List<web> m(web web) {
        if (this.q == null) {
            l0c.b("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.q.h(web, 0, arrayList, new web(new String[0]));
        return arrayList;
    }

    @MainThread
    public final void n() {
        float f;
        if (this.q == null) {
            this.g.add(new b() { // from class: com.oplus.aiunit.vision.qy6
                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.n();
                }
            });
            return;
        }
        e();
        boolean b2 = b();
        zz6 zz6 = this.b;
        if (b2 || zz6.getRepeatCount() == 0) {
            if (isVisible()) {
                zz6.n = true;
                zz6.j(false);
                Choreographer.getInstance().postFrameCallback(zz6);
                zz6.g = 0;
                if (zz6.g() && zz6.i == zz6.f()) {
                    zz6.n(zz6.e());
                } else if (!zz6.g() && zz6.i == zz6.e()) {
                    zz6.n(zz6.f());
                }
                zz6.i();
                Iterator it = zz6.c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(zz6);
                }
                this.f = c.NONE;
            } else {
                this.f = c.RESUME;
            }
        }
        if (!b()) {
            if (zz6.e < 0.0f) {
                f = zz6.f();
            } else {
                f = zz6.e();
            }
            o((int) f);
            zz6.d();
            if (!isVisible()) {
                this.f = c.NONE;
            }
        }
    }

    public final void o(int i) {
        if (this.f2156a == null) {
            this.g.add(new b(i) { // from class: com.oplus.aiunit.vision.wy6
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.o(this.b);
                }
            });
        } else {
            this.b.n((float) i);
        }
    }

    public final void p(int i) {
        if (this.f2156a == null) {
            this.g.add(new b(i) { // from class: com.oplus.aiunit.vision.my6
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.p(this.b);
                }
            });
            return;
        }
        zz6 zz6 = this.b;
        zz6.o(zz6.k, ((float) i) + 0.99f);
    }

    public final void q(String str) {
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            this.g.add(new b(str) { // from class: com.oplus.aiunit.vision.ty6
                public final /* synthetic */ String b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.q(this.b);
                }
            });
            return;
        }
        o9c c2 = ky6.c(str);
        if (c2 != null) {
            p((int) (c2.b + c2.c));
            return;
        }
        throw new IllegalArgumentException(if3.a("Cannot find marker with name ", str, "."));
    }

    public final void r(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            this.g.add(new b(f) { // from class: com.oplus.aiunit.vision.ny6
                public final /* synthetic */ float b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.r(this.b);
                }
            });
            return;
        }
        float f2 = ky6.k;
        float f3 = ky6.l;
        PointF pointF = w0d.f11513a;
        float a2 = kw5.a(f3, f2, f, f2);
        zz6 zz6 = this.b;
        zz6.o(zz6.k, a2);
    }

    public final void s(int i, int i2) {
        if (this.f2156a == null) {
            this.g.add(new b(i, i2) { // from class: com.oplus.aiunit.vision.xy6
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.s(this.b, this.c);
                }
            });
            return;
        }
        this.b.o((float) i, ((float) i2) + 0.99f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(@IntRange(from = 0, to = 255) int i) {
        this.r = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        l0c.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            c cVar = this.f;
            if (cVar == c.PLAY) {
                k();
            } else if (cVar == c.RESUME) {
                n();
            }
        } else if (this.b.n) {
            j();
            this.f = c.RESUME;
        } else if (!z3) {
            this.f = c.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void start() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View) || !((View) callback).isInEditMode()) {
            k();
        }
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void stop() {
        this.g.clear();
        this.b.d();
        if (!isVisible()) {
            this.f = c.NONE;
        }
    }

    public final void t(String str) {
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            this.g.add(new b(str) { // from class: com.oplus.aiunit.vision.yy6
                public final /* synthetic */ String b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.t(this.b);
                }
            });
            return;
        }
        o9c c2 = ky6.c(str);
        if (c2 != null) {
            int i = (int) c2.b;
            s(i, ((int) c2.c) + i);
            return;
        }
        throw new IllegalArgumentException(if3.a("Cannot find marker with name ", str, "."));
    }

    public final void u(String str, String str2, boolean z) {
        float f;
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            this.g.add(new b(str, str2, z) { // from class: com.oplus.aiunit.vision.ry6
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;
                public final /* synthetic */ boolean d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.u(this.b, this.c, this.d);
                }
            });
            return;
        }
        o9c c2 = ky6.c(str);
        if (c2 != null) {
            int i = (int) c2.b;
            o9c c3 = this.f2156a.c(str2);
            if (c3 != null) {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                s(i, (int) (c3.b + f));
                return;
            }
            throw new IllegalArgumentException(if3.a("Cannot find marker with name ", str2, "."));
        }
        throw new IllegalArgumentException(if3.a("Cannot find marker with name ", str, "."));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            this.g.add(new b(f, f2) { // from class: com.oplus.aiunit.vision.uy6
                public final /* synthetic */ float b;
                public final /* synthetic */ float c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.v(this.b, this.c);
                }
            });
            return;
        }
        float f3 = ky6.k;
        float f4 = ky6.l;
        PointF pointF = w0d.f11513a;
        s((int) kw5.a(f4, f3, f, f3), (int) kw5.a(f4, f3, f2, f3));
    }

    public final void w(int i) {
        if (this.f2156a == null) {
            this.g.add(new b(i) { // from class: com.oplus.aiunit.vision.sy6
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.w(this.b);
                }
            });
            return;
        }
        zz6 zz6 = this.b;
        zz6.o((float) i, (float) ((int) zz6.l));
    }

    public final void x(String str) {
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            this.g.add(new b(str) { // from class: com.oplus.aiunit.vision.oy6
                public final /* synthetic */ String b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.x(this.b);
                }
            });
            return;
        }
        o9c c2 = ky6.c(str);
        if (c2 != null) {
            w((int) c2.b);
            return;
        }
        throw new IllegalArgumentException(if3.a("Cannot find marker with name ", str, "."));
    }

    public final void y(float f) {
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            this.g.add(new b(f) { // from class: com.oplus.aiunit.vision.ly6
                public final /* synthetic */ float b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.y(this.b);
                }
            });
            return;
        }
        float f2 = ky6.k;
        float f3 = ky6.l;
        PointF pointF = w0d.f11513a;
        w((int) kw5.a(f3, f2, f, f2));
    }

    public final void z(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        ky6 ky6 = this.f2156a;
        if (ky6 == null) {
            this.g.add(new b(f) { // from class: com.oplus.aiunit.vision.vy6
                public final /* synthetic */ float b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.az6.b
                public final void run() {
                    az6.this.z(this.b);
                }
            });
            return;
        }
        float f2 = ky6.k;
        float f3 = ky6.l;
        PointF pointF = w0d.f11513a;
        this.b.n(kw5.a(f3, f2, f, f2));
        hgb.a();
    }
}
