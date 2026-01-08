package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.v7l;

/* compiled from: FactoryPools.java */
/* loaded from: classes5.dex */
public final class jp7 {

    /* renamed from: a  reason: collision with root package name */
    public static final a f5988a = new a();

    /* compiled from: FactoryPools.java */
    /* loaded from: classes5.dex */
    public interface b<T> {
        T create();
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes5.dex */
    public static final class c<T> implements Pools.Pool<T> {

        /* renamed from: a  reason: collision with root package name */
        public final b<T> f5989a;
        public final e<T> b;
        public final Pools.Pool<T> c;

        public c(@NonNull Pools.SynchronizedPool synchronizedPool, @NonNull b bVar, @NonNull e eVar) {
            this.c = synchronizedPool;
            this.f5989a = bVar;
            this.b = eVar;
        }

        @Override // androidx.core.util.Pools.Pool
        public final T acquire() {
            T acquire = this.c.acquire();
            if (acquire == null) {
                acquire = this.f5989a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + acquire.getClass());
                }
            }
            if (acquire instanceof d) {
                ((d) acquire).b().f11128a = false;
            }
            return acquire;
        }

        @Override // androidx.core.util.Pools.Pool
        public final boolean release(@NonNull T t) {
            if (t instanceof d) {
                ((d) t).b().f11128a = true;
            }
            this.b.a(t);
            return this.c.release(t);
        }
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes5.dex */
    public interface d {
        @NonNull
        v7l.a b();
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes5.dex */
    public interface e<T> {
        void a(@NonNull T t);
    }

    @NonNull
    public static c a(int i, @NonNull b bVar) {
        return new c(new Pools.SynchronizedPool(i), bVar, f5988a);
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes5.dex */
    public class a implements e<Object> {
        @Override // com.oplus.aiunit.vision.jp7.e
        public final void a(@NonNull Object obj) {
        }
    }
}
