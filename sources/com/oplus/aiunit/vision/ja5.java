package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultIH.kt */
/* loaded from: classes10.dex */
public final class ja5 implements InvocationHandler {
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Intrinsics.checkNotNullParameter(method, "method");
        kg8.K("ComponentCenter", "invoke: call method <" + method + "> in DefaultIH. It does not work!!!", null);
        Class<?> returnType = method.getReturnType();
        if (!Integer.TYPE.isAssignableFrom(returnType)) {
            if (Float.TYPE.isAssignableFrom(returnType)) {
                return Float.valueOf(0.0f);
            }
            if (!Byte.TYPE.isAssignableFrom(returnType)) {
                if (Double.TYPE.isAssignableFrom(returnType)) {
                    return Float.valueOf(0.0f);
                }
                if (Long.TYPE.isAssignableFrom(returnType)) {
                    return 0L;
                }
                if (Boolean.TYPE.isAssignableFrom(returnType)) {
                    return Boolean.FALSE;
                }
                return null;
            }
        }
        return 0;
    }
}
