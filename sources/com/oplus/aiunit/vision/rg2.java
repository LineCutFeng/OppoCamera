package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.iu4;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;

/* compiled from: BuiltInConverters.java */
/* loaded from: classes3.dex */
public final class rg2 extends iu4.a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f9458a = true;

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes3.dex */
    public static final class a implements iu4<ResponseBody, ResponseBody> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f9459a = new a();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.iu4
        public final ResponseBody convert(ResponseBody responseBody) {
            ResponseBody responseBody2 = responseBody;
            try {
                Buffer buffer = new Buffer();
                responseBody2.source().readAll(buffer);
                return ResponseBody.create(responseBody2.contentType(), responseBody2.contentLength(), buffer);
            } finally {
                responseBody2.close();
            }
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes3.dex */
    public static final class b implements iu4<RequestBody, RequestBody> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f9460a = new b();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.iu4
        public final RequestBody convert(RequestBody requestBody) {
            return requestBody;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes3.dex */
    public static final class c implements iu4<ResponseBody, ResponseBody> {

        /* renamed from: a  reason: collision with root package name */
        public static final c f9461a = new c();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.iu4
        public final ResponseBody convert(ResponseBody responseBody) {
            return responseBody;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes3.dex */
    public static final class d implements iu4<Object, String> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f9462a = new d();

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.iu4
        public final String convert(Object obj) {
            return obj.toString();
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes3.dex */
    public static final class e implements iu4<ResponseBody, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public static final e f9463a = new e();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.iu4
        public final Unit convert(ResponseBody responseBody) {
            responseBody.close();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes3.dex */
    public static final class f implements iu4<ResponseBody, Void> {

        /* renamed from: a  reason: collision with root package name */
        public static final f f9464a = new f();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.iu4
        public final Void convert(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public final iu4<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, u4j u4j) {
        if (RequestBody.class.isAssignableFrom(x9n.e(type))) {
            return b.f9460a;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.iu4.a
    public final iu4<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, u4j u4j) {
        if (type == ResponseBody.class) {
            if (x9n.h(wdl.class, annotationArr)) {
                return c.f9461a;
            }
            return a.f9459a;
        } else if (type == Void.class) {
            return f.f9464a;
        } else {
            if (!this.f9458a || type != Unit.class) {
                return null;
            }
            try {
                return e.f9463a;
            } catch (NoClassDefFoundError unused) {
                this.f9458a = false;
                return null;
            }
        }
    }
}
