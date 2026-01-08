package com.oplus.aiunit.vision;

import javolution.context.Context;

/* compiled from: ObjectFactory.java */
/* loaded from: classes4.dex */
public abstract class gsd<T> {
    public static final a d = new a();

    /* renamed from: a  reason: collision with root package name */
    public boolean f4725a = true;
    public bq0<T> b = d;
    public final b c = new b();

    /* compiled from: ObjectFactory.java */
    /* loaded from: classes4.dex */
    public class b extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public final Object initialValue() {
            return gsd.d;
        }
    }

    /* compiled from: ObjectFactory.java */
    /* loaded from: classes4.dex */
    public static class c extends gsd {
        public final Class e;

        public c(Class cls) {
            this.e = cls;
        }

        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            Class cls = this.e;
            try {
                return cls.newInstance();
            } catch (IllegalAccessException unused) {
                throw new Error("Cannot access no-arg constructor for " + cls.getName() + ", the factory should be set explicitly using ObjectFactory.setInstance");
            } catch (InstantiationException unused2) {
                throw new Error("Cannot instantiate no-arg constructor for " + cls.getName() + ", the factory should be set explicitly using ObjectFactory.setInstance");
            }
        }
    }

    public static <T> void f(gsd<T> gsd, Class<T> cls) {
        wmi.f11764a.i(gsd, cls, gsd.class);
    }

    public void a(T t) {
        if (t instanceof b5j) {
            ((b5j) t).reset();
        } else {
            this.f4725a = false;
        }
    }

    public abstract T b();

    public final bq0<T> c() {
        b bVar = this.c;
        bq0<T> bq0 = (bq0) bVar.get();
        if (bq0.f2465a != null) {
            this.b = bq0;
            return bq0;
        }
        bq0<T> allocator = Context.getCurrentContext().getAllocatorContext().getAllocator(this);
        bVar.set(allocator);
        this.b = allocator;
        return allocator;
    }

    public final T d() {
        bq0<T> bq0 = this.b;
        if (bq0.f2465a == Thread.currentThread()) {
            int i = bq0.c;
            if (i <= 0) {
                return bq0.a();
            }
            T[] tArr = bq0.b;
            int i2 = i - 1;
            bq0.c = i2;
            return tArr[i2];
        }
        bq0<T> c2 = c();
        int i3 = c2.c;
        if (i3 <= 0) {
            return c2.a();
        }
        T[] tArr2 = c2.b;
        int i4 = i3 - 1;
        c2.c = i4;
        return tArr2[i4];
    }

    public final void e(T t) {
        bq0<T> bq0 = this.b;
        if (bq0.f2465a != Thread.currentThread()) {
            bq0 = c();
        }
        bq0.b(t);
    }

    /* compiled from: ObjectFactory.java */
    /* loaded from: classes4.dex */
    public static class a extends bq0 {
        @Override // com.oplus.aiunit.vision.bq0
        public final Object a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.bq0
        public final void b(Object obj) {
        }
    }
}
