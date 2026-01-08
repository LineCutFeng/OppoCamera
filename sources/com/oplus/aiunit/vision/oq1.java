package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BaseKeyframeAnimation.java */
/* loaded from: classes.dex */
public abstract class oq1<K, A> {
    public final c<K> c;
    @Nullable
    public r1c<A> e;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f8160a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    @Nullable
    public A f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes.dex */
    public interface a {
        void d();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes.dex */
    public static final class b<T> implements c<T> {
        @Override // com.oplus.aiunit.vision.oq1.c
        public final ffb<T> a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final float b() {
            return 0.0f;
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final boolean c(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final boolean d(float f) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final float e() {
            return 1.0f;
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final boolean isEmpty() {
            return true;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes.dex */
    public interface c<T> {
        ffb<T> a();

        @FloatRange(from = 0.0d, to = 1.0d)
        float b();

        boolean c(float f);

        boolean d(float f);

        @FloatRange(from = 0.0d, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes.dex */
    public static final class d<T> implements c<T> {

        /* renamed from: a  reason: collision with root package name */
        public final List<? extends ffb<T>> f8161a;
        public ffb<T> c = null;
        public float d = -1.0f;
        @NonNull
        public ffb<T> b = f(0.0f);

        public d(List<? extends ffb<T>> list) {
            this.f8161a = list;
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        @NonNull
        public final ffb<T> a() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final float b() {
            return ((ffb) this.f8161a.get(0)).b();
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final boolean c(float f) {
            ffb<T> ffb = this.c;
            ffb<T> ffb2 = this.b;
            if (ffb == ffb2 && this.d == f) {
                return true;
            }
            this.c = ffb2;
            this.d = f;
            return false;
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final boolean d(float f) {
            boolean z;
            ffb<T> ffb = this.b;
            if (f < ffb.b() || f >= ffb.a()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return !this.b.c();
            }
            this.b = f(f);
            return true;
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final float e() {
            return ((ffb) l73.a(this.f8161a, -1)).a();
        }

        public final ffb<T> f(float f) {
            List<? extends ffb<T>> list = this.f8161a;
            ffb<T> ffb = (ffb) k73.a(list, 1);
            if (f >= ffb.b()) {
                return ffb;
            }
            int size = list.size() - 2;
            while (true) {
                boolean z = false;
                if (size < 1) {
                    return (ffb) list.get(0);
                }
                ffb<T> ffb2 = (ffb) list.get(size);
                if (this.b != ffb2) {
                    if (f >= ffb2.b() && f < ffb2.a()) {
                        z = true;
                    }
                    if (z) {
                        return ffb2;
                    }
                }
                size--;
            }
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final boolean isEmpty() {
            return false;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes.dex */
    public static final class e<T> implements c<T> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final ffb<T> f8162a;
        public float b = -1.0f;

        public e(List<? extends ffb<T>> list) {
            this.f8162a = (ffb) list.get(0);
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final ffb<T> a() {
            return this.f8162a;
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final float b() {
            return this.f8162a.b();
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final boolean c(float f) {
            if (this.b == f) {
                return true;
            }
            this.b = f;
            return false;
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final boolean d(float f) {
            return !this.f8162a.c();
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final float e() {
            return this.f8162a.a();
        }

        @Override // com.oplus.aiunit.vision.oq1.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public oq1(List<? extends ffb<K>> list) {
        c<K> cVar;
        c<K> cVar2;
        if (list.isEmpty()) {
            cVar = new b<>();
        } else {
            if (list.size() == 1) {
                cVar2 = new e<>(list);
            } else {
                cVar2 = new d<>(list);
            }
            cVar = cVar2;
        }
        this.c = cVar;
    }

    public final void a(a aVar) {
        this.f8160a.add(aVar);
    }

    public final ffb<K> b() {
        ffb<K> a2 = this.c.a();
        jgb.a();
        return a2;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float c() {
        if (this.h == -1.0f) {
            this.h = this.c.e();
        }
        return this.h;
    }

    public final float d() {
        ffb<K> b2 = b();
        if (b2.c()) {
            return 0.0f;
        }
        return b2.d.getInterpolation(e());
    }

    public final float e() {
        if (this.b) {
            return 0.0f;
        }
        ffb<K> b2 = b();
        if (b2.c()) {
            return 0.0f;
        }
        return (this.d - b2.b()) / (b2.a() - b2.b());
    }

    public A f() {
        A a2;
        Interpolator interpolator;
        float e2 = e();
        if (this.e == null && this.c.c(e2)) {
            return this.f;
        }
        ffb<K> b2 = b();
        Interpolator interpolator2 = b2.e;
        if (interpolator2 == null || (interpolator = b2.f) == null) {
            a2 = g(b2, d());
        } else {
            a2 = h(b2, e2, interpolator2.getInterpolation(e2), interpolator.getInterpolation(e2));
        }
        this.f = a2;
        return a2;
    }

    public abstract A g(ffb<K> ffb, float f);

    public A h(ffb<K> ffb, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f8160a;
            if (i < arrayList.size()) {
                ((a) arrayList.get(i)).d();
                i++;
            } else {
                return;
            }
        }
    }

    public void j(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        c<K> cVar = this.c;
        if (!cVar.isEmpty()) {
            if (this.g == -1.0f) {
                this.g = cVar.b();
            }
            float f2 = this.g;
            if (f < f2) {
                if (f2 == -1.0f) {
                    this.g = cVar.b();
                }
                f = this.g;
            } else if (f > c()) {
                f = c();
            }
            if (f != this.d) {
                this.d = f;
                if (cVar.d(f)) {
                    i();
                }
            }
        }
    }

    public final void k(@Nullable r1c<A> r1c) {
        r1c<A> r1c2 = this.e;
        if (r1c2 != null) {
            r1c2.getClass();
        }
        this.e = r1c;
    }
}
