package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* compiled from: Platform.java */
/* loaded from: classes3.dex */
public class abh {
    public static final abh c;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1852a = true;
    public final Constructor<MethodHandles.Lookup> b;

    /* compiled from: Platform.java */
    /* loaded from: classes3.dex */
    public static final class a extends abh {

        /* compiled from: Platform.java */
        /* renamed from: com.oplus.aiunit.vision.abh$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class ExecutorC0085a implements Executor {

            /* renamed from: a  reason: collision with root package name */
            public final Handler f1853a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f1853a.post(runnable);
            }
        }

        @Override // com.oplus.aiunit.vision.abh
        public final Executor a() {
            return new ExecutorC0085a();
        }

        @Override // com.oplus.aiunit.vision.abh
        public final Object b(Method method, Class<?> cls, Object obj, Object... objArr) {
            return abh.super.b(method, cls, obj, objArr);
        }
    }

    static {
        abh abh;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            abh = new a();
        } else {
            abh = new abh();
        }
        c = abh;
    }

    public abh() {
        Constructor<MethodHandles.Lookup> constructor;
        try {
            constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            try {
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        } catch (NoClassDefFoundError | NoSuchMethodException unused2) {
            constructor = null;
        }
        this.b = constructor;
    }

    public Executor a() {
        return null;
    }

    @IgnoreJRERequirement
    public Object b(Method method, Class<?> cls, Object obj, Object... objArr) {
        MethodHandles.Lookup lookup;
        Constructor<MethodHandles.Lookup> constructor = this.b;
        if (constructor != null) {
            lookup = constructor.newInstance(cls, -1);
        } else {
            lookup = MethodHandles.lookup();
        }
        return lookup.unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }
}
