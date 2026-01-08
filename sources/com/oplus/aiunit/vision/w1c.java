package com.oplus.aiunit.vision;

import android.util.Log;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: LruArrayPool.java */
/* loaded from: classes5.dex */
public final class w1c implements k61 {

    /* renamed from: a  reason: collision with root package name */
    public final bg9<a, Object> f11521a = new bg9<>();
    public final b b = new b();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final int e;
    public int f;

    /* compiled from: LruArrayPool.java */
    /* loaded from: classes5.dex */
    public static final class a implements nhh {

        /* renamed from: a  reason: collision with root package name */
        public final b f11522a;
        public int b;
        public Class<?> c;

        public a(b bVar) {
            this.f11522a = bVar;
        }

        @Override // com.oplus.aiunit.vision.nhh
        public final void a() {
            this.f11522a.k(this);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = this.b * 31;
            Class<?> cls = this.c;
            if (cls != null) {
                i = cls.hashCode();
            } else {
                i = 0;
            }
            return i2 + i;
        }

        public final String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }
    }

    /* compiled from: LruArrayPool.java */
    /* loaded from: classes5.dex */
    public static final class b extends nq1 {
        public b() {
            super(0);
        }

        @Override // com.oplus.aiunit.vision.nq1
        public final nhh b() {
            return new a(this);
        }
    }

    public w1c(int i) {
        this.e = i;
    }

    public final void a(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> i2 = i(cls);
        Integer num = i2.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        } else if (num.intValue() == 1) {
            i2.remove(Integer.valueOf(i));
        } else {
            i2.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
        }
    }

    public final void b(int i) {
        while (this.f > i) {
            Object c = this.f11521a.c();
            im5.b(c);
            f61 g = g(c.getClass());
            this.f -= g.b() * g.a(c);
            a(g.a(c), c.getClass());
            if (Log.isLoggable(g.getTag(), 2)) {
                Log.v(g.getTag(), "evicted: " + g.a(c));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.k61
    public final synchronized void c(int i) {
        try {
            if (i >= 40) {
                d();
            } else if (i >= 20 || i == 15) {
                b(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.k61
    public final synchronized void d() {
        b(0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: java.lang.Class<T> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.k61
    public final synchronized <T> T e(int i, Class<T> cls) {
        a aVar;
        boolean z;
        Integer ceilingKey = i(cls).ceilingKey(Integer.valueOf(i));
        boolean z2 = false;
        if (ceilingKey != null) {
            int i2 = this.f;
            if (i2 != 0 && this.e / i2 < 2) {
                z = false;
                if (!z || ceilingKey.intValue() <= i * 8) {
                    z2 = true;
                }
            }
            z = true;
            if (!z) {
            }
            z2 = true;
        }
        if (z2) {
            b bVar = this.b;
            int intValue = ceilingKey.intValue();
            aVar = (a) bVar.d();
            aVar.b = intValue;
            aVar.c = cls;
        } else {
            a aVar2 = (a) this.b.d();
            aVar2.b = i;
            aVar2.c = cls;
            aVar = aVar2;
        }
        return (T) h(aVar, cls);
    }

    @Override // com.oplus.aiunit.vision.k61
    public final synchronized Object f() {
        a aVar;
        aVar = (a) this.b.d();
        aVar.b = 8;
        aVar.c = byte[].class;
        return h(aVar, byte[].class);
    }

    public final <T> f61<T> g(Class<T> cls) {
        HashMap hashMap = this.d;
        f61<T> f61 = (f61) hashMap.get(cls);
        if (f61 == null) {
            if (cls.equals(int[].class)) {
                f61 = new o3b();
            } else if (cls.equals(byte[].class)) {
                f61 = new mh2();
            } else {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            hashMap.put(cls, f61);
        }
        return f61;
    }

    public final <T> T h(a aVar, Class<T> cls) {
        f61<T> g = g(cls);
        T t = (T) this.f11521a.a(aVar);
        if (t != null) {
            this.f -= g.b() * g.a(t);
            a(g.a(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(g.getTag(), 2)) {
            Log.v(g.getTag(), "Allocated " + aVar.b + " bytes");
        }
        return g.newArray(aVar.b);
    }

    public final NavigableMap<Integer, Integer> i(Class<?> cls) {
        HashMap hashMap = this.c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) hashMap.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(cls, treeMap);
        return treeMap;
    }

    @Override // com.oplus.aiunit.vision.k61
    public final synchronized <T> void put(T t) {
        boolean z;
        Class<?> cls = t.getClass();
        f61<T> g = g(cls);
        int a2 = g.a(t);
        int b2 = g.b() * a2;
        int i = 1;
        if (b2 <= this.e / 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            a aVar = (a) this.b.d();
            aVar.b = a2;
            aVar.c = cls;
            this.f11521a.b(aVar, t);
            NavigableMap<Integer, Integer> i2 = i(cls);
            Integer num = i2.get(Integer.valueOf(aVar.b));
            Integer valueOf = Integer.valueOf(aVar.b);
            if (num != null) {
                i = 1 + num.intValue();
            }
            i2.put(valueOf, Integer.valueOf(i));
            this.f += b2;
            b(this.e);
        }
    }
}
