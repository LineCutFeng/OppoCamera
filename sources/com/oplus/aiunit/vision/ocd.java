package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: MultiModelLoader.java */
/* loaded from: classes5.dex */
public final class ocd<Model, Data> implements w2d<Model, Data> {

    /* renamed from: a  reason: collision with root package name */
    public final List<w2d<Model, Data>> f7985a;
    public final Pools.Pool<List<Throwable>> b;

    /* compiled from: MultiModelLoader.java */
    /* loaded from: classes5.dex */
    public static class a<Data> implements x35<Data>, x35.a<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final List<x35<Data>> f7986a;
        public final Pools.Pool<List<Throwable>> b;
        public int c;
        public Priority d;
        public x35.a<? super Data> e;
        @Nullable
        public List<Throwable> f;
        public boolean g;

        public a(@NonNull ArrayList arrayList, @NonNull Pools.Pool pool) {
            this.b = pool;
            if (!arrayList.isEmpty()) {
                this.f7986a = arrayList;
                this.c = 0;
                return;
            }
            throw new IllegalArgumentException("Must not be empty.");
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final Class<Data> a() {
            return this.f7986a.get(0).a();
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void b() {
            List<Throwable> list = this.f;
            if (list != null) {
                this.b.release(list);
            }
            this.f = null;
            for (x35<Data> x35 : this.f7986a) {
                x35.b();
            }
        }

        @Override // com.oplus.aiunit.vision.x35.a
        public final void c(@Nullable Data data) {
            if (data != null) {
                this.e.c(data);
            } else {
                f();
            }
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void cancel() {
            this.g = true;
            for (x35<Data> x35 : this.f7986a) {
                x35.cancel();
            }
        }

        @Override // com.oplus.aiunit.vision.x35.a
        public final void d(@NonNull Exception exc) {
            List<Throwable> list = this.f;
            im5.b(list);
            list.add(exc);
            f();
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void e(@NonNull Priority priority, @NonNull x35.a<? super Data> aVar) {
            this.d = priority;
            this.e = aVar;
            this.f = this.b.acquire();
            this.f7986a.get(this.c).e(priority, this);
            if (this.g) {
                cancel();
            }
        }

        public final void f() {
            if (!this.g) {
                if (this.c < this.f7986a.size() - 1) {
                    this.c++;
                    e(this.d, this.e);
                    return;
                }
                im5.b(this.f);
                this.e.d(new GlideException("Fetch failed", new ArrayList(this.f)));
            }
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final DataSource getDataSource() {
            return this.f7986a.get(0).getDataSource();
        }
    }

    public ocd(@NonNull ArrayList arrayList, @NonNull Pools.Pool pool) {
        this.f7985a = arrayList;
        this.b = pool;
    }

    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a<Data> a(@NonNull Model model, int i, int i2, @NonNull uie uie) {
        w2d.a<Data> a2;
        List<w2d<Model, Data>> list = this.f7985a;
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        heb heb = null;
        for (int i3 = 0; i3 < size; i3++) {
            w2d<Model, Data> w2d = list.get(i3);
            if (w2d.b(model) && (a2 = w2d.a(model, i, i2, uie)) != null) {
                arrayList.add(a2.c);
                heb = a2.f11534a;
            }
        }
        if (arrayList.isEmpty() || heb == null) {
            return null;
        }
        return new w2d.a<>(heb, new a(arrayList, this.b));
    }

    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Model model) {
        for (w2d<Model, Data> w2d : this.f7985a) {
            if (w2d.b(model)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f7985a.toArray()) + '}';
    }
}
