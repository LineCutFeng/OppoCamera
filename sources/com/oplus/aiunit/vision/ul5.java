package com.oplus.aiunit.vision;

import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DisplayEventReceiverWrapper.kt */
/* loaded from: classes6.dex */
public final class ul5 {
    public static final Lazy<Integer> b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<Integer> c = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<Class<?>> d = LazyKt.lazy(c.INSTANCE);
    public static final Lazy<Method> e = LazyKt.lazy(d.INSTANCE);
    public static final Lazy<Method> f = LazyKt.lazy(e.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Object f10848a;

    /* compiled from: DisplayEventReceiverWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Object obj;
            int i;
            Field declaredField;
            try {
                Result.Companion companion = Result.Companion;
                Lazy<Integer> lazy = ul5.b;
                Class a2 = f.a();
                Object obj2 = (a2 == null || (declaredField = a2.getDeclaredField("EVENT_REGISTRATION_BRIGHTNESS_SCALE_FLAG")) == null) ? null : declaredField.get(null);
                obj = Result.m99constructorimpl(obj2 instanceof Integer ? (Integer) obj2 : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("DisplayEventReceiverWrapper", "EVENT_REGISTRATION_BRIGHTNESS_SCALE_FLAG get value failed. with exception " + r1.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                i = num.intValue();
            } else {
                Lazy<Integer> lazy2 = ul5.b;
                q8j.f("DisplayEventReceiverWrapper", "EVENT_REGISTRATION_BRIGHTNESS_SCALE_FLAG get null value, will use default value.", null);
                i = 4;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: DisplayEventReceiverWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Object obj;
            int i;
            Field declaredField;
            try {
                Result.Companion companion = Result.Companion;
                Lazy<Integer> lazy = ul5.b;
                Class a2 = f.a();
                Object obj2 = (a2 == null || (declaredField = a2.getDeclaredField("VSYNC_SOURCE_APP")) == null) ? null : declaredField.get(null);
                obj = Result.m99constructorimpl(obj2 instanceof Integer ? (Integer) obj2 : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("DisplayEventReceiverWrapper", "VSYNC_SOURCE_APP get value failed. with exception " + r1.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                i = num.intValue();
            } else {
                Lazy<Integer> lazy2 = ul5.b;
                q8j.f("DisplayEventReceiverWrapper", "VSYNC_SOURCE_APP get null value, will use default value.", null);
                i = 0;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: DisplayEventReceiverWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<Class<?>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Class<?> invoke() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Class.forName("com.oplus.view.OplusDisplayEventReceiver"));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                q8j.f("DisplayEventReceiverWrapper", "Class DisplayEventReceiver init fail with message " + r0.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (Class) obj;
        }
    }

    /* compiled from: DisplayEventReceiverWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<Method> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Method invoke() {
            Object obj;
            Method method = null;
            try {
                Result.Companion companion = Result.Companion;
                Lazy<Integer> lazy = ul5.b;
                Class a2 = f.a();
                obj = Result.m99constructorimpl(a2 != null ? a2.getMethod("dispose", new Class[0]) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("DisplayEventReceiverWrapper", "create methodDispose fail, with exception " + r1.getMessage(), null);
            }
            if (!Result.m105isFailureimpl(obj)) {
                method = obj;
            }
            return method;
        }
    }

    /* compiled from: DisplayEventReceiverWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<Method> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Method invoke() {
            Object obj;
            Method method;
            Method method2 = null;
            try {
                Result.Companion companion = Result.Companion;
                Lazy<Integer> lazy = ul5.b;
                Class a2 = f.a();
                if (a2 != null) {
                    mf2.b.getClass();
                    method = a2.getMethod("setBrightnessScaleListener", mf2.c.getValue());
                } else {
                    method = null;
                }
                obj = Result.m99constructorimpl(method);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("DisplayEventReceiverWrapper", "create methodSetBrightnessScaleListener fail, with exception " + r1.getMessage(), null);
            }
            if (!Result.m105isFailureimpl(obj)) {
                method2 = obj;
            }
            return method2;
        }
    }

    /* compiled from: DisplayEventReceiverWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class f {
        public static Class a() {
            return ul5.d.getValue();
        }
    }

    public ul5(Looper looper, int i, int i2) {
        Object obj;
        Intrinsics.checkNotNullParameter(looper, "looper");
        Class a2 = f.a();
        Object obj2 = null;
        if (a2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                Class<?> cls = Integer.TYPE;
                obj = Result.m99constructorimpl(a2.getConstructor(Looper.class, cls, cls).newInstance(looper, Integer.valueOf(i), Integer.valueOf(i2)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r10 = Result.m102exceptionOrNullimpl(obj);
            if (r10 != null) {
                q8j.f("DisplayEventReceiverWrapper", "[displayEventReceiverInstance], create instance faile with exception " + r10.getMessage(), null);
            }
            if (!Result.m105isFailureimpl(obj)) {
                obj2 = obj;
            }
        }
        this.f10848a = obj2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: java.lang.reflect.Method */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        Object obj;
        Object obj2 = this.f10848a;
        if (obj2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                Method value = e.getValue();
                if (value != 0) {
                    value.invoke(obj2, new Object[0]);
                    this = value;
                } else {
                    q8j.f("DisplayEventReceiverWrapper", "[dispose] fail clazzDisplayEventReceiver is null.", null);
                }
                obj = Result.m99constructorimpl(this);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                q8j.f("DisplayEventReceiverWrapper", "[dispose] failed, with exception " + r4.getMessage() + ' ', null);
                return;
            }
            return;
        }
        q8j.f("DisplayEventReceiverWrapper", "[dispose] failed, with displayEventReceiverInstance instance is null.", null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: java.lang.reflect.Method */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Object obj) {
        Object obj2;
        Object obj3 = this.f10848a;
        if (obj3 != null) {
            try {
                Result.Companion companion = Result.Companion;
                Method value = f.getValue();
                if (value != 0) {
                    value.invoke(obj3, obj);
                    this = value;
                } else {
                    q8j.f("DisplayEventReceiverWrapper", "[setBrightnessScaleListener] failed, method setBrightnessScaleListener is null.", null);
                }
                obj2 = Result.m99constructorimpl(this);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj2);
            if (r4 != null) {
                q8j.f("DisplayEventReceiverWrapper", "[setBrightnessScaleListener] failed, with exception " + r4.getMessage(), null);
                return;
            }
            return;
        }
        q8j.f("DisplayEventReceiverWrapper", "[setBrightnessScaleListener] failed, with displayEventReceiverInstance is null.", null);
    }
}
