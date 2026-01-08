package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yv2;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import okhttp3.Request;

/* compiled from: DefaultCallAdapterFactory.java */
/* loaded from: classes3.dex */
public final class p95 extends yv2.a {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f8391a;

    /* compiled from: DefaultCallAdapterFactory.java */
    /* loaded from: classes3.dex */
    public class a implements yv2<Object, xv2<?>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Type f8392a;
        public final /* synthetic */ Executor b;

        public a(Type type, Executor executor) {
            this.f8392a = type;
            this.b = executor;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.xv2] */
        @Override // com.oplus.aiunit.vision.yv2
        public final xv2<?> adapt(xv2<Object> xv2) {
            Executor executor = this.b;
            if (executor == null) {
                return xv2;
            }
            return new b(executor, xv2);
        }

        @Override // com.oplus.aiunit.vision.yv2
        public final Type responseType() {
            return this.f8392a;
        }
    }

    /* compiled from: DefaultCallAdapterFactory.java */
    /* loaded from: classes3.dex */
    public static final class b<T> implements xv2<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Executor f8393a;
        public final xv2<T> b;

        /* compiled from: DefaultCallAdapterFactory.java */
        /* loaded from: classes3.dex */
        public class a implements ax2<T> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ax2 f8394a;

            /* JADX WARN: Incorrect args count in method signature: ()V */
            public a(ax2 ax2) {
                this.f8394a = ax2;
            }

            @Override // com.oplus.aiunit.vision.ax2
            public final void onFailure(xv2<T> xv2, Throwable th) {
                b.this.f8393a.execute(new q95(this, this.f8394a, th));
            }

            @Override // com.oplus.aiunit.vision.ax2
            public final void onResponse(xv2<T> xv2, nyi<T> nyi) {
                b.this.f8393a.execute(new v9(2, this, this.f8394a, nyi));
            }
        }

        public b(Executor executor, xv2<T> xv2) {
            this.f8393a = executor;
            this.b = xv2;
        }

        @Override // com.oplus.aiunit.vision.xv2
        public final void W7(ax2<T> ax2) {
            this.b.W7(new a(ax2));
        }

        @Override // com.oplus.aiunit.vision.xv2
        public final void cancel() {
            this.b.cancel();
        }

        @Override // com.oplus.aiunit.vision.xv2
        public final nyi<T> execute() {
            return this.b.execute();
        }

        @Override // com.oplus.aiunit.vision.xv2
        public final boolean isCanceled() {
            return this.b.isCanceled();
        }

        @Override // com.oplus.aiunit.vision.xv2
        public final Request request() {
            return this.b.request();
        }

        @Override // com.oplus.aiunit.vision.xv2, java.lang.Object
        /* renamed from: clone */
        public final xv2<T> mo54clone() {
            return new b(this.f8393a, this.b.mo54clone());
        }
    }

    public p95(Executor executor) {
        this.f8391a = executor;
    }

    @Override // com.oplus.aiunit.vision.yv2.a
    public final yv2<?, ?> get(Type type, Annotation[] annotationArr, u4j u4j) {
        Executor executor = null;
        if (yv2.a.getRawType(type) != xv2.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type d = x9n.d(0, (ParameterizedType) type);
            if (!x9n.h(gtk.class, annotationArr)) {
                executor = this.f8391a;
            }
            return new a(d, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
