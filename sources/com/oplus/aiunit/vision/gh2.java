package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BusUtil.kt */
@SourceDebugExtension({"SMAP\nBusUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusUtil.kt\ncom/oplus/gallery/bus_lib/utils/BusUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,57:1\n13309#2,2:58\n*S KotlinDebug\n*F\n+ 1 BusUtil.kt\ncom/oplus/gallery/bus_lib/utils/BusUtil\n*L\n44#1:58,2\n*E\n"})
/* loaded from: classes8.dex */
public final class gh2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Handler f4583a = new Handler(Looper.getMainLooper());
    public static final Handler b = new Handler(de3.a("pipeline-HT").getLooper());

    @RequiresApi(26)
    public static boolean a(Method method) {
        Intrinsics.checkNotNullParameter(method, "<this>");
        if (!method.isAnnotationPresent(ogl.class)) {
            return false;
        }
        if (method.getParameterCount() == 1) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            for (Class<?> cls : parameterTypes) {
                if (cls.isInterface()) {
                    throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation on param " + cls + " must not be a interface");
                }
            }
            if ((method.getModifiers() & 1) != 0) {
                return true;
            }
            throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation on must be public");
        }
        throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation param size must 1");
    }
}
