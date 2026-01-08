package com.oplus.aiunit.vision;

import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbilityProxyFactory.kt */
/* loaded from: classes7.dex */
public final class hk implements AppAbilityBrokerImpl.c {

    /* compiled from: AbilityProxyFactory.kt */
    /* loaded from: classes7.dex */
    public static final class a<T extends AutoCloseable> implements InvocationHandler {
        @Deprecated
        public static final Object[] e = new Object[0];
        @Deprecated
        public static final Lazy<Method> f = LazyKt.lazy(C0236a.INSTANCE);

        /* renamed from: a  reason: collision with root package name */
        public final Class<? extends T> f5116a;
        public final T b;
        public final AppAbilityBrokerImpl.c.a c;
        public final AtomicBoolean d = new AtomicBoolean(false);

        /* compiled from: AbilityProxyFactory.kt */
        /* renamed from: com.oplus.aiunit.vision.hk$a$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0236a extends Lambda implements Function0<Method> {
            public static final C0236a INSTANCE = new C0236a();

            public C0236a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Method invoke() {
                return AutoCloseable.class.getDeclaredMethod("close", new Class[0]);
            }
        }

        /* compiled from: AbilityProxyFactory.kt */
        /* loaded from: classes7.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Method $method;
            final /* synthetic */ a<T> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(a<T> aVar, Method method) {
                super(0);
                this.this$0 = aVar;
                this.$method = method;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[invoke] proxy(" + this.this$0.f5116a + ") is closed, don't call any method more: (" + this.$method + ')';
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.AutoCloseable */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Class cls, AutoCloseable autoCloseable, AppAbilityBrokerImpl.a aVar) {
            Intrinsics.checkNotNullParameter(cls, "interfaceClass");
            Intrinsics.checkNotNullParameter(autoCloseable, "interfaceInstance");
            Intrinsics.checkNotNullParameter(aVar, "closeWatcher");
            this.f5116a = cls;
            this.b = autoCloseable;
            this.c = aVar;
        }

        @Override // java.lang.Object
        public final void finalize() {
            super.finalize();
            if (this.d.compareAndSet(false, true)) {
                this.c.a(this.f5116a);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            boolean z;
            Intrinsics.checkNotNullParameter(method, "method");
            AtomicBoolean atomicBoolean = this.d;
            if (atomicBoolean.get()) {
                b bVar = new b(this, method);
                Function3<? super String, ? super Throwable, ? super Function0<String>, Unit> function3 = fk.f4172a;
                Intrinsics.checkNotNullParameter("AutoCloseableProxyHandler", TriggerEvent.NOTIFICATION_TAG);
                Intrinsics.checkNotNullParameter(bVar, "msgBlock");
                fk.d.invoke("AutoCloseableProxyHandler", null, bVar);
                return null;
            }
            System.currentTimeMillis();
            if (objArr == null) {
                objArr = e;
            }
            Object invoke = method.invoke(this.b, Arrays.copyOf(objArr, objArr.length));
            System.currentTimeMillis();
            Method value = f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-closeMethod>(...)");
            Method method2 = value;
            if (method2.getDeclaringClass().isAssignableFrom(method.getDeclaringClass()) && Intrinsics.areEqual(method.getName(), method2.getName())) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] parameterTypes2 = method2.getParameterTypes();
                if (parameterTypes.length == parameterTypes2.length) {
                    Intrinsics.checkNotNullExpressionValue(parameterTypes, "parameterTypes");
                    int length = parameterTypes.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        Class<?> cls = parameterTypes[i];
                        i++;
                        int i3 = i2 + 1;
                        if (Intrinsics.areEqual(parameterTypes2[i2], cls)) {
                            i2 = i3;
                        }
                    }
                    z = true;
                    if (z && atomicBoolean.compareAndSet(false, true)) {
                        this.c.a(this.f5116a);
                    }
                    return invoke;
                }
            }
            z = false;
            if (z) {
                this.c.a(this.f5116a);
            }
            return invoke;
        }
    }

    @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.c
    public final AutoCloseable a(Class cls, AutoCloseable autoCloseable, AppAbilityBrokerImpl.a aVar) {
        Intrinsics.checkNotNullParameter(cls, "interfaceClass");
        Intrinsics.checkNotNullParameter(autoCloseable, "interfaceInstance");
        Intrinsics.checkNotNullParameter(aVar, "closeWatcher");
        Object newProxyInstance = Proxy.newProxyInstance(autoCloseable.getClass().getClassLoader(), new Class[]{cls}, new a(cls, autoCloseable, aVar));
        if (newProxyInstance != null) {
            return (AutoCloseable) newProxyInstance;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.AutoCloseable");
    }
}
