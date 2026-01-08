package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.iu4;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* compiled from: OptionalConverterFactory.java */
@IgnoreJRERequirement
/* loaded from: classes3.dex */
public final class tie extends iu4.a {

    /* renamed from: a  reason: collision with root package name */
    public static final tie f10362a = new tie();

    /* compiled from: OptionalConverterFactory.java */
    @IgnoreJRERequirement
    /* loaded from: classes3.dex */
    public static final class a<T> implements iu4<ResponseBody, Optional<T>> {

        /* renamed from: a  reason: collision with root package name */
        public final iu4<ResponseBody, T> f10363a;

        public a(iu4<ResponseBody, T> iu4) {
            this.f10363a = iu4;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.iu4
        public final Object convert(ResponseBody responseBody) {
            return Optional.ofNullable(this.f10363a.convert(responseBody));
        }
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public final iu4<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, u4j u4j) {
        if (iu4.a.getRawType(type) != Optional.class) {
            return null;
        }
        return new a(u4j.e(iu4.a.getParameterUpperBound(0, (ParameterizedType) type), annotationArr));
    }
}
