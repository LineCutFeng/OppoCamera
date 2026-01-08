package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: LottieDrawable.java */
/* loaded from: classes.dex */
public final class g1c extends Drawable implements Drawable.Callback, Animatable {
    public y0c b;
    public final q1c c;
    @Nullable
    public jra h;
    @Nullable
    public String i;
    @Nullable
    public m48 j;
    public boolean k;
    @Nullable
    public com.airbnb.lottie.model.layer.b l;
    public boolean n;
    public boolean o;
    public boolean p;

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f4375a = new Matrix();
    public float d = 1.0f;
    public boolean e = true;
    public boolean f = false;
    public final ArrayList<o> g = new ArrayList<>();
    public int m = 255;
    public final boolean q = true;
    public boolean r = false;

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class a implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f4376a;

        public a(String str) {
            this.f4376a = str;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.l(this.f4376a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class b implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f4377a;
        public final /* synthetic */ int b;

        public b(int i, int i2) {
            this.f4377a = i;
            this.b = i2;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.k(this.f4377a, this.b);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class c implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f4378a;

        public c(int i) {
            this.f4378a = i;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.g(this.f4378a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class d implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ float f4379a;

        public d(float f) {
            this.f4379a = f;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.p(this.f4379a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class e implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ xeb f4380a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ r1c c;

        public e(xeb xeb, Object obj, r1c r1c) {
            this.f4380a = xeb;
            this.b = obj;
            this.c = r1c;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.a(this.f4380a, this.b, this.c);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class f implements ValueAnimator.AnimatorUpdateListener {
        public f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f;
            g1c g1c = g1c.this;
            com.airbnb.lottie.model.layer.b bVar = g1c.l;
            if (bVar != null) {
                q1c q1c = g1c.c;
                y0c y0c = q1c.j;
                if (y0c == null) {
                    f = 0.0f;
                } else {
                    float f2 = q1c.f;
                    float f3 = y0c.k;
                    f = (f2 - f3) / (y0c.l - f3);
                }
                bVar.p(f);
            }
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class g implements o {
        public g() {
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.e();
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class h implements o {
        public h() {
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.f();
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class i implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f4384a;

        public i(int i) {
            this.f4384a = i;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.m(this.f4384a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class j implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ float f4385a;

        public j(float f) {
            this.f4385a = f;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.o(this.f4385a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class k implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f4386a;

        public k(int i) {
            this.f4386a = i;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.h(this.f4386a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class l implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ float f4387a;

        public l(float f) {
            this.f4387a = f;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.j(this.f4387a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class m implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f4388a;

        public m(String str) {
            this.f4388a = str;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.n(this.f4388a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class n implements o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f4389a;

        public n(String str) {
            this.f4389a = str;
        }

        @Override // com.oplus.aiunit.vision.g1c.o
        public final void run() {
            g1c.this.i(this.f4389a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public interface o {
        void run();
    }

    public g1c() {
        q1c q1c = new q1c();
        this.c = q1c;
        f fVar = new f();
        q1c.addUpdateListener(fVar);
    }

    public final <T> void a(xeb xeb, T t, r1c<T> r1c) {
        float f2;
        com.airbnb.lottie.model.layer.b bVar = this.l;
        if (bVar == null) {
            this.g.add(new e(xeb, t, r1c));
            return;
        }
        boolean z = true;
        if (xeb == xeb.c) {
            bVar.g(r1c, t);
        } else {
            zeb zeb = xeb.b;
            if (zeb != null) {
                zeb.g(r1c, t);
            } else {
                ArrayList arrayList = new ArrayList();
                this.l.f(xeb, 0, arrayList, new xeb(new String[0]));
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((xeb) arrayList.get(i2)).b.g(r1c, t);
                }
                z = true ^ arrayList.isEmpty();
            }
        }
        if (z) {
            invalidateSelf();
            if (t == m1c.C) {
                q1c q1c = this.c;
                y0c y0c = q1c.j;
                if (y0c == null) {
                    f2 = 0.0f;
                } else {
                    float f3 = q1c.f;
                    float f4 = y0c.k;
                    f2 = (f3 - f4) / (y0c.l - f4);
                }
                p(f2);
            }
        }
    }

    public final void b() {
        y0c y0c = this.b;
        JsonReader.a aVar = wkb.f11727a;
        Rect rect = y0c.j;
        Layer layer = new Layer(Collections.emptyList(), y0c, "__container", -1, Layer.LayerType.PRE_COMP, -1, null, Collections.emptyList(), new rw0(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), Layer.MatteType.NONE, null, false);
        y0c y0c2 = this.b;
        com.airbnb.lottie.model.layer.b bVar = new com.airbnb.lottie.model.layer.b(this, layer, y0c2.i, y0c2);
        this.l = bVar;
        if (this.o) {
            bVar.o(true);
        }
    }

    public final void c() {
        q1c q1c = this.c;
        if (q1c.k) {
            q1c.cancel();
        }
        this.b = null;
        this.l = null;
        this.h = null;
        q1c.j = null;
        q1c.h = -2.1474836E9f;
        q1c.i = 2.1474836E9f;
        invalidateSelf();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(@androidx.annotation.NonNull android.graphics.Canvas r10) {
        /*
        // Method dump skipped, instructions count: 283
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g1c.d(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.r = false;
        if (this.f) {
            try {
                d(canvas);
            } catch (Throwable unused) {
                p0c.f8300a.getClass();
            }
        } else {
            d(canvas);
        }
        jgb.a();
    }

    @MainThread
    public final void e() {
        float f2;
        float f3;
        if (this.l == null) {
            this.g.add(new g());
            return;
        }
        boolean z = this.e;
        q1c q1c = this.c;
        if (z || q1c.getRepeatCount() == 0) {
            q1c.k = true;
            boolean f4 = q1c.f();
            Iterator it = q1c.b.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationStart(q1c, f4);
            }
            if (q1c.f()) {
                f3 = q1c.d();
            } else {
                f3 = q1c.e();
            }
            q1c.i((float) ((int) f3));
            q1c.e = 0;
            q1c.g = 0;
            if (q1c.k) {
                q1c.g(false);
                Choreographer.getInstance().postFrameCallback(q1c);
            }
        }
        if (!this.e) {
            if (q1c.c < 0.0f) {
                f2 = q1c.e();
            } else {
                f2 = q1c.d();
            }
            g((int) f2);
            q1c.b();
        }
    }

    @MainThread
    public final void f() {
        float f2;
        if (this.l == null) {
            this.g.add(new h());
            return;
        }
        boolean z = this.e;
        q1c q1c = this.c;
        if (z || q1c.getRepeatCount() == 0) {
            q1c.k = true;
            q1c.g(false);
            Choreographer.getInstance().postFrameCallback(q1c);
            q1c.e = 0;
            if (q1c.f() && q1c.f == q1c.e()) {
                q1c.f = q1c.d();
            } else if (!q1c.f() && q1c.f == q1c.d()) {
                q1c.f = q1c.e();
            }
        }
        if (!this.e) {
            if (q1c.c < 0.0f) {
                f2 = q1c.e();
            } else {
                f2 = q1c.d();
            }
            g((int) f2);
            q1c.b();
        }
    }

    public final void g(int i2) {
        if (this.b == null) {
            this.g.add(new c(i2));
        } else {
            this.c.i((float) i2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        y0c y0c = this.b;
        if (y0c == null) {
            return -1;
        }
        return (int) (((float) y0c.j.height()) * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        y0c y0c = this.b;
        if (y0c == null) {
            return -1;
        }
        return (int) (((float) y0c.j.width()) * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(int i2) {
        if (this.b == null) {
            this.g.add(new k(i2));
            return;
        }
        q1c q1c = this.c;
        q1c.j(q1c.h, ((float) i2) + 0.99f);
    }

    public final void i(String str) {
        y0c y0c = this.b;
        if (y0c == null) {
            this.g.add(new n(str));
            return;
        }
        p9c c2 = y0c.c(str);
        if (c2 != null) {
            h((int) (c2.b + c2.c));
            return;
        }
        throw new IllegalArgumentException(if3.a("Cannot find marker with name ", str, "."));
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
        if (!this.r) {
            this.r = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        q1c q1c = this.c;
        if (q1c == null) {
            return false;
        }
        return q1c.k;
    }

    public final void j(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        y0c y0c = this.b;
        if (y0c == null) {
            this.g.add(new l(f2));
            return;
        }
        float f3 = y0c.k;
        float f4 = y0c.l;
        PointF pointF = x0d.f11925a;
        h((int) kw5.a(f4, f3, f2, f3));
    }

    public final void k(int i2, int i3) {
        if (this.b == null) {
            this.g.add(new b(i2, i3));
            return;
        }
        this.c.j((float) i2, ((float) i3) + 0.99f);
    }

    public final void l(String str) {
        y0c y0c = this.b;
        if (y0c == null) {
            this.g.add(new a(str));
            return;
        }
        p9c c2 = y0c.c(str);
        if (c2 != null) {
            int i2 = (int) c2.b;
            k(i2, ((int) c2.c) + i2);
            return;
        }
        throw new IllegalArgumentException(if3.a("Cannot find marker with name ", str, "."));
    }

    public final void m(int i2) {
        if (this.b == null) {
            this.g.add(new i(i2));
            return;
        }
        q1c q1c = this.c;
        q1c.j((float) i2, (float) ((int) q1c.i));
    }

    public final void n(String str) {
        y0c y0c = this.b;
        if (y0c == null) {
            this.g.add(new m(str));
            return;
        }
        p9c c2 = y0c.c(str);
        if (c2 != null) {
            m((int) c2.b);
            return;
        }
        throw new IllegalArgumentException(if3.a("Cannot find marker with name ", str, "."));
    }

    public final void o(float f2) {
        y0c y0c = this.b;
        if (y0c == null) {
            this.g.add(new j(f2));
            return;
        }
        float f3 = y0c.k;
        float f4 = y0c.l;
        PointF pointF = x0d.f11925a;
        m((int) kw5.a(f4, f3, f2, f3));
    }

    public final void p(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        y0c y0c = this.b;
        if (y0c == null) {
            this.g.add(new d(f2));
            return;
        }
        float f3 = y0c.k;
        float f4 = y0c.l;
        PointF pointF = x0d.f11925a;
        this.c.i(kw5.a(f4, f3, f2, f3));
        jgb.a();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(@IntRange(from = 0, to = 255) int i2) {
        this.m = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        p0c.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && !((View) callback).isInEditMode()) {
            e();
        }
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void stop() {
        this.g.clear();
        this.c.b();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
