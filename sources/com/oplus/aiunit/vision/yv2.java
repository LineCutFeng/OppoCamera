package com.oplus.aiunit.vision;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: CallAdapter.java */
/* loaded from: classes3.dex */
public interface yv2<R, T> {

    /* compiled from: CallAdapter.java */
    /* loaded from: classes3.dex */
    public static abstract class a {
        public static Type getParameterUpperBound(int i, ParameterizedType parameterizedType) {
            return x9n.d(i, parameterizedType);
        }

        public static Class<?> getRawType(Type type) {
            return x9n.e(type);
        }

        public abstract yv2<?, ?> get(Type type, Annotation[] annotationArr, u4j u4j);
    }

    T adapt(xv2<R> xv2);

    Type responseType();
}
