package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BaseKeyframeAnimation.java */
/* loaded from: classes7.dex */
public abstract class pq1<K, A> {
    public final c<K> c;
    @Nullable
    public a07<A> e;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f8607a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    @Nullable
    public A f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes7.dex */
    public interface a {
        void d();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes7.dex */
    public static final class b<T> implements c<T> {
        @Override // com.oplus.aiunit.vision.pq1.c
        public final efb<T> a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final float b() {
            return 0.0f;
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final boolean c(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final boolean d(float f) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final float e() {
            return 1.0f;
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final boolean isEmpty() {
            return true;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes7.dex */
    public interface c<T> {
        efb<T> a();

        @FloatRange(from = 0.0d, to = 1.0d)
        float b();

        boolean c(float f);

        boolean d(float f);

        @FloatRange(from = 0.0d, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes7.dex */
    public static final class d<T> implements c<T> {

        /* renamed from: a  reason: collision with root package name */
        public final List<? extends efb<T>> f8608a;
        public efb<T> c = null;
        public float d = -1.0f;
        @NonNull
        public efb<T> b = f(0.0f);

        public d(List<? extends efb<T>> list) {
            this.f8608a = list;
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        @NonNull
        public final efb<T> a() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final float b() {
            return ((efb) this.f8608a.get(0)).b();
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final boolean c(float f) {
            efb<T> efb = this.c;
            efb<T> efb2 = this.b;
            if (efb == efb2 && this.d == f) {
                return true;
            }
            this.c = efb2;
            this.d = f;
            return false;
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final boolean d(float f) {
            boolean z;
            efb<T> efb = this.b;
            if (f < efb.b() || f >= efb.a()) {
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

        @Override // com.oplus.aiunit.vision.pq1.c
        public final float e() {
            return ((efb) l73.a(this.f8608a, -1)).a();
        }

        public final efb<T> f(float f) {
            List<? extends efb<T>> list = this.f8608a;
            efb<T> efb = (efb) k73.a(list, 1);
            if (f >= efb.b()) {
                return efb;
            }
            int size = list.size() - 2;
            while (true) {
                boolean z = false;
                if (size < 1) {
                    return (efb) list.get(0);
                }
                efb<T> efb2 = (efb) list.get(size);
                if (this.b != efb2) {
                    if (f >= efb2.b() && f < efb2.a()) {
                        z = true;
                    }
                    if (z) {
                        return efb2;
                    }
                }
                size--;
            }
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final boolean isEmpty() {
            return false;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: classes7.dex */
    public static final class e<T> implements c<T> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final efb<T> f8609a;
        public float b = -1.0f;

        public e(List<? extends efb<T>> list) {
            this.f8609a = (efb) list.get(0);
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final efb<T> a() {
            return this.f8609a;
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final float b() {
            return this.f8609a.b();
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final boolean c(float f) {
            if (this.b == f) {
                return true;
            }
            this.b = f;
            return false;
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final boolean d(float f) {
            return !this.f8609a.c();
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final float e() {
            return this.f8609a.a();
        }

        @Override // com.oplus.aiunit.vision.pq1.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public pq1(List<? extends efb<K>> list) {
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
        this.f8607a.add(aVar);
    }

    public final efb<K> b() {
        efb<K> a2 = this.c.a();
        hgb.a();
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
        efb<K> b2 = b();
        if (b2 == null || b2.c()) {
            return 0.0f;
        }
        return b2.d.getInterpolation(e());
    }

    public final float e() {
        if (this.b) {
            return 0.0f;
        }
        efb<K> b2 = b();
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
        efb<K> b2 = b();
        Interpolator interpolator2 = b2.e;
        if (interpolator2 == null || (interpolator = b2.f) == null) {
            a2 = g(b2, d());
        } else {
            a2 = h(b2, e2, interpolator2.getInterpolation(e2), interpolator.getInterpolation(e2));
        }
        this.f = a2;
        return a2;
    }

    public abstract A g(efb<K> efb, float f);

    public A h(efb<K> efb, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f8607a;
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

    public final void k(@Nullable a07<A> a07) {
        a07<A> a072 = this.e;
        if (a072 != null) {
            a072.getClass();
        }
        this.e = a07;
    }
}
