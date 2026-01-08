package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yv2;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: RxJava2CallAdapterFactory.java */
/* loaded from: classes3.dex */
public final class g8j extends yv2.a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4469a = false;

    @Override // com.oplus.aiunit.vision.yv2.a
    public final yv2<?, ?> get(Type type, Annotation[] annotationArr, u4j u4j) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Type type2;
        String str;
        Class<?> rawType = yv2.a.getRawType(type);
        if (rawType == dn4.class) {
            return new f8j(Void.class, this.f4469a, false, true, false, false, false, true);
        }
        if (rawType == v38.class) {
            z = true;
        } else {
            z = false;
        }
        if (rawType == frk.class) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (rawType == ihc.class) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rawType != jsd.class && !z && !z2 && !z3) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            if (z) {
                str = "Flowable";
            } else if (z2) {
                str = "Single";
            } else if (z3) {
                str = "Maybe";
            } else {
                str = "Observable";
            }
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type parameterUpperBound = yv2.a.getParameterUpperBound(0, (ParameterizedType) type);
        Class<?> rawType2 = yv2.a.getRawType(parameterUpperBound);
        if (rawType2 == nyi.class) {
            if (parameterUpperBound instanceof ParameterizedType) {
                type2 = yv2.a.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
                z5 = false;
                z4 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (rawType2 != q3j.class) {
            type2 = parameterUpperBound;
            z4 = true;
            z5 = false;
        } else if (parameterUpperBound instanceof ParameterizedType) {
            type2 = yv2.a.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
            z5 = true;
            z4 = false;
        } else {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        }
        return new f8j(type2, this.f4469a, z5, z4, z, z2, z3, false);
    }
}
