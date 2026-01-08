package com.oplus.aiunit.vision;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* compiled from: Converter.java */
/* loaded from: classes3.dex */
public interface iu4<F, T> {

    /* compiled from: Converter.java */
    /* loaded from: classes3.dex */
    public static abstract class a {
        public static Type getParameterUpperBound(int i, ParameterizedType parameterizedType) {
            return x9n.d(i, parameterizedType);
        }

        public static Class<?> getRawType(Type type) {
            return x9n.e(type);
        }

        public iu4<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, u4j u4j) {
            return null;
        }

        public iu4<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, u4j u4j) {
            return null;
        }

        public iu4<?, String> stringConverter(Type type, Annotation[] annotationArr, u4j u4j) {
            return null;
        }
    }

    T convert(F f);
}
