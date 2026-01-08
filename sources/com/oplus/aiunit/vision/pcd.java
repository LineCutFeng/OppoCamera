package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.w2d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: MultiModelLoaderFactory.java */
/* loaded from: classes5.dex */
public final class pcd {
    public static final c e = new c();
    public static final a f = new a();
    public final c b;
    public final Pools.Pool<List<Throwable>> d;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f8431a = new ArrayList();
    public final HashSet c = new HashSet();

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes5.dex */
    public static class a implements w2d<Object, Object> {
        @Override // com.oplus.aiunit.vision.w2d
        @Nullable
        public final w2d.a<Object> a(@NonNull Object obj, int i, int i2, @NonNull uie uie) {
            return null;
        }

        @Override // com.oplus.aiunit.vision.w2d
        public final boolean b(@NonNull Object obj) {
            return false;
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes5.dex */
    public static class b<Model, Data> {

        /* renamed from: a  reason: collision with root package name */
        public final Class<Model> f8432a;
        public final Class<Data> b;
        public final x2d<? extends Model, ? extends Data> c;

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull x2d<? extends Model, ? extends Data> x2d) {
            this.f8432a = cls;
            this.b = cls2;
            this.c = x2d;
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes5.dex */
    public static class c {
    }

    public pcd(@NonNull jp7.c cVar) {
        c cVar2 = e;
        this.d = cVar;
        this.b = cVar2;
    }

    @NonNull
    public final <Model, Data> w2d<Model, Data> a(@NonNull b<?, ?> bVar) {
        w2d<Model, Data> w2d = (w2d<Model, Data>) bVar.c.d(this);
        im5.b(w2d);
        return w2d;
    }

    @NonNull
    public final synchronized <Model, Data> w2d<Model, Data> b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f8431a.iterator();
            boolean z = false;
            while (true) {
                boolean z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                b<?, ?> bVar = (b) it.next();
                if (this.c.contains(bVar)) {
                    z = true;
                } else {
                    if (!bVar.f8432a.isAssignableFrom(cls) || !bVar.b.isAssignableFrom(cls2)) {
                        z2 = false;
                    }
                    if (z2) {
                        this.c.add(bVar);
                        arrayList.add(a(bVar));
                        this.c.remove(bVar);
                    }
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.b;
                Pools.Pool<List<Throwable>> pool = this.d;
                cVar.getClass();
                return new ocd(arrayList, pool);
            } else if (arrayList.size() == 1) {
                return (w2d) arrayList.get(0);
            } else if (z) {
                return f;
            } else {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
        } catch (Throwable th) {
            try {
                this.c.clear();
                throw th;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    public final synchronized ArrayList c(@NonNull Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f8431a.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (!this.c.contains(bVar) && bVar.f8432a.isAssignableFrom(cls)) {
                    this.c.add(bVar);
                    w2d d = bVar.c.d(this);
                    im5.b(d);
                    arrayList.add(d);
                    this.c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
        return arrayList;
    }

    @NonNull
    public final synchronized ArrayList d(@NonNull Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f8431a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (!arrayList.contains(bVar.b) && bVar.f8432a.isAssignableFrom(cls)) {
                arrayList.add(bVar.b);
            }
        }
        return arrayList;
    }
}
