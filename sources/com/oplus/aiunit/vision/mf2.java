package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightnessScaleListenerWrapper.kt */
/* loaded from: classes6.dex */
public final class mf2 implements InvocationHandler {
    public static final b b = new b();
    public static final Lazy<Class<?>> c = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final c f7156a;

    /* compiled from: BrightnessScaleListenerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Class<?>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Class<?> invoke() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Class.forName("com.oplus.view.IBrightnessScaleListener"));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                q8j.f("BrightnessScaleListenerWrapper", "Class DisplayEventReceiver init fail with message " + r0.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (Class) obj;
        }
    }

    /* compiled from: BrightnessScaleListenerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class b {
    }

    /* compiled from: BrightnessScaleListenerWrapper.kt */
    /* loaded from: classes6.dex */
    public interface c {
    }

    public mf2(ht7 ht7) {
        this.f7156a = ht7;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String str;
        Integer num;
        Float f;
        boolean z;
        if (method != null) {
            str = method.getName();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "onBrightnessScale")) {
            if (objArr == null) {
                q8j.f("BrightnessScaleListenerWrapper", "[invoke], method onBrightnessScale args are null.", null);
            } else if (objArr.length >= 5) {
                Object obj2 = objArr[2];
                if (obj2 instanceof Integer) {
                    num = (Integer) obj2;
                } else {
                    num = null;
                }
                Object obj3 = objArr[3];
                if (obj3 instanceof Float) {
                    f = (Float) obj3;
                } else {
                    f = null;
                }
                if (num == null || f == null) {
                    q8j.f("BrightnessScaleListenerWrapper", "[invoke], method onBrightnessScale args is invalid.toggle " + objArr[2] + ",scale " + objArr[3], null);
                } else {
                    c cVar = this.f7156a;
                    int intValue = num.intValue();
                    float floatValue = f.floatValue();
                    ys9 ys9 = (ys9) ((ht7) cVar).f5218a;
                    Lazy<Boolean> lazy = ys9.f;
                    Intrinsics.checkNotNullParameter(ys9, "this$0");
                    q8j.e("DisplayEventReceiverManager", "[onBrightnessScale]receive brighten info , toggle = " + intValue + " scale = " + floatValue + ' ');
                    ys9.f12696a = intValue;
                    ys9.b = floatValue;
                    synchronized (ys9.d) {
                        for (vba vba : CollectionsKt.toList(ys9.d)) {
                            if (intValue == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            vba.a(z, floatValue, 1);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
            } else {
                q8j.f("BrightnessScaleListenerWrapper", "[invoke], method onBrightnessScale, args size is " + objArr.length + ", not valid.", null);
            }
        }
        return null;
    }
}
