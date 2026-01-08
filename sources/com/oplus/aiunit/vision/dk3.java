package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudExcludeInterceptors;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import okhttp3.Interceptor;
import okhttp3.Request;

/* compiled from: CloudInterceptorUtils.java */
/* loaded from: classes6.dex */
public final class dk3 {
    public static Annotation a(Request request, Class cls) {
        Method method;
        if (request == null || (method = ((g9b) request.tag(g9b.class)).f4478a) == null) {
            return null;
        }
        Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
        for (Annotation annotation : declaredAnnotations) {
            if (annotation.annotationType().equals(cls)) {
                return annotation;
            }
        }
        return null;
    }

    public static boolean b(Interceptor interceptor, @NonNull Interceptor.Chain chain) {
        Class<?>[] interceptors;
        CloudExcludeInterceptors cloudExcludeInterceptors = (CloudExcludeInterceptors) a(chain.request(), CloudExcludeInterceptors.class);
        if (!(cloudExcludeInterceptors == null || (interceptors = cloudExcludeInterceptors.interceptors()) == null)) {
            for (Class<?> cls : interceptors) {
                if (cls == interceptor.getClass()) {
                    return true;
                }
            }
        }
        return false;
    }
}
