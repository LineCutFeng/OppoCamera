package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.IBinder;
import android.view.OplusBaseLayoutParams;
import android.view.OplusWindowManager;
import android.view.Window;
import android.view.WindowInsetsController;
import com.oplus.wrapper.os.ServiceManager;
import com.oplus.wrapper.view.IWindowManager;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WindowManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class n4o {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f7437a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(c.INSTANCE);
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: WindowManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Method> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Method invoke() {
            Object obj;
            Lazy lazy = n4o.f7437a;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Class.forName("com.oplus.view.OplusWindowManager").getMethod("setUseInsetsAnimationThread", Context.class, WindowInsetsController.class, Boolean.TYPE));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                q8j.f("WindowManagerWrapper", "naviBarAnimationMethodHandle not found, e:", r0);
            }
            if (Result.m106isSuccessimpl(obj)) {
                Method method = (Method) obj;
                q8j.f("WindowManagerWrapper", "naviBarAnimationMethodHandle found by reflection", null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (Method) obj;
        }
    }

    /* compiled from: WindowManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<OplusWindowManager> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final OplusWindowManager invoke() {
            return new OplusWindowManager();
        }
    }

    /* compiled from: WindowManagerWrapper.kt */
    @SourceDebugExtension({"SMAP\nWindowManagerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowManagerWrapper.kt\ncom/oplus/gallery/addon/view/WindowManagerWrapper$transferTouchMethodHandle$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n1#2:226\n*E\n"})
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<MethodHandle> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final MethodHandle invoke() {
            Object obj;
            Lazy lazy = n4o.f7437a;
            try {
                Result.Companion companion = Result.Companion;
                Method declaredMethod = OplusWindowManager.class.getDeclaredMethod("transferTouch", IBinder.class, Integer.TYPE);
                declaredMethod.setAccessible(true);
                MethodHandles.Lookup lookup = MethodHandles.lookup();
                Intrinsics.checkNotNullExpressionValue(lookup, "lookup(...)");
                obj = Result.m99constructorimpl(lookup.unreflect(declaredMethod));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                q8j.f("WindowManagerWrapper", "transferTouch not found, e:", r0);
            }
            if (Result.m106isSuccessimpl(obj)) {
                MethodHandle methodHandle = (MethodHandle) obj;
                q8j.f("WindowManagerWrapper", "transferTouch found by reflection", null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (MethodHandle) obj;
        }
    }

    @JvmStatic
    public static final int a() {
        Integer num;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(26, 1)) {
                i = IWindowManager.Stub.asInterface(ServiceManager.getService("window")).getInitialDisplayDensity(0);
            } else {
                i = l4o.a();
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            q8j.f("WindowManagerWrapper", "getInitialDisplayDensity, e:", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = -1;
        }
        return ((Number) num).intValue();
    }

    public static OplusWindowManager b() {
        return (OplusWindowManager) f7437a.getValue();
    }

    @JvmStatic
    public static final boolean c(int i) {
        Boolean bool;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(27, 11)) {
                z = IWindowManager.Stub.asInterface(ServiceManager.getService("window")).hasNavigationBar(i);
            } else {
                z = l4o.b(i);
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(bool);
        if (r0 != null) {
            q8j.f("WindowManagerWrapper", "hasNavigationBar, e:", r0);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    @JvmStatic
    public static final void d(Window window, boolean z) {
        Object obj;
        int i;
        Intrinsics.checkNotNullParameter(window, "window");
        try {
            Result.Companion companion = Result.Companion;
            if (window.getAttributes() instanceof OplusBaseLayoutParams) {
                OplusBaseLayoutParams attributes = window.getAttributes();
                Intrinsics.checkNotNull(attributes, "null cannot be cast to non-null type android.view.OplusBaseLayoutParams");
                OplusBaseLayoutParams oplusBaseLayoutParams = attributes;
                if (z) {
                    i = 2048;
                } else {
                    i = 0;
                }
                oplusBaseLayoutParams.oplusFlags = i;
                window.setAttributes(attributes);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("WindowManagerWrapper", "setDropSysAnimation, e:" + r2.getMessage(), null);
        }
    }

    @JvmStatic
    public static final void e(Context context, WindowInsetsController windowInsetsController, boolean z) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.e()) {
                com.oplus.view.OplusWindowManager.setUseInsetsAnimationThread(context, windowInsetsController, z);
                obj2 = Unit.INSTANCE;
            } else {
                Method method = (Method) c.getValue();
                if (method != null) {
                    obj2 = method.invoke(null, context, windowInsetsController, Boolean.valueOf(z));
                } else {
                    obj2 = null;
                }
            }
            obj = Result.m99constructorimpl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            q8j.f("WindowManagerWrapper", "[setNaviBarAnimationType] not found, e:", r5);
        }
        if (Result.m106isSuccessimpl(obj)) {
            q8j.e("WindowManagerWrapper", "[setNaviBarAnimationType] found by reflection");
        }
    }

    @JvmStatic
    public static final void f(Window window, boolean z) {
        Object obj;
        int i;
        Intrinsics.checkNotNullParameter(window, "window");
        try {
            Result.Companion companion = Result.Companion;
            OplusBaseLayoutParams attributes = window.getAttributes();
            if (attributes instanceof OplusBaseLayoutParams) {
                OplusBaseLayoutParams oplusBaseLayoutParams = attributes;
                if (z) {
                    i = attributes.oplusFlags | 4096;
                } else {
                    i = attributes.oplusFlags & -4097;
                }
                oplusBaseLayoutParams.oplusFlags = i;
                window.setAttributes(attributes);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("WindowManagerWrapper", "shouldDisableMisTouch, e:" + r2.getMessage(), null);
        }
    }
}
