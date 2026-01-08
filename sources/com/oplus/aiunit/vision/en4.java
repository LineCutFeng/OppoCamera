package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yv2;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.HttpException;

/* compiled from: CompletableFutureCallAdapterFactory.java */
@IgnoreJRERequirement
/* loaded from: classes3.dex */
public final class en4 extends yv2.a {

    /* renamed from: a  reason: collision with root package name */
    public static final en4 f3765a = new en4();

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    /* loaded from: classes3.dex */
    public static final class a<R> implements yv2<R, CompletableFuture<R>> {

        /* renamed from: a  reason: collision with root package name */
        public final Type f3766a;

        /* compiled from: CompletableFutureCallAdapterFactory.java */
        @IgnoreJRERequirement
        /* renamed from: com.oplus.aiunit.vision.en4$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class C0168a implements ax2<R> {

            /* renamed from: a  reason: collision with root package name */
            public final CompletableFuture<R> f3767a;

            public C0168a(b bVar) {
                this.f3767a = bVar;
            }

            @Override // com.oplus.aiunit.vision.ax2
            public final void onFailure(xv2<R> xv2, Throwable th) {
                this.f3767a.completeExceptionally(th);
            }

            @Override // com.oplus.aiunit.vision.ax2
            public final void onResponse(xv2<R> xv2, nyi<R> nyi) {
                boolean b = nyi.b();
                CompletableFuture<R> completableFuture = this.f3767a;
                if (b) {
                    completableFuture.complete(nyi.b);
                } else {
                    completableFuture.completeExceptionally(new HttpException(nyi));
                }
            }
        }

        public a(Type type) {
            this.f3766a = type;
        }

        @Override // com.oplus.aiunit.vision.yv2
        public final Object adapt(xv2 xv2) {
            pvd pvd = (pvd) xv2;
            b bVar = new b(pvd);
            pvd.W7(new C0168a(bVar));
            return bVar;
        }

        @Override // com.oplus.aiunit.vision.yv2
        public final Type responseType() {
            return this.f3766a;
        }
    }

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    /* loaded from: classes3.dex */
    public static final class b<T> extends CompletableFuture<T> {

        /* renamed from: a  reason: collision with root package name */
        public final xv2<?> f3768a;

        public b(pvd pvd) {
            this.f3768a = pvd;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            if (z) {
                this.f3768a.cancel();
            }
            return super.cancel(z);
        }
    }

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    /* loaded from: classes3.dex */
    public static final class c<R> implements yv2<R, CompletableFuture<nyi<R>>> {

        /* renamed from: a  reason: collision with root package name */
        public final Type f3769a;

        /* compiled from: CompletableFutureCallAdapterFactory.java */
        @IgnoreJRERequirement
        /* loaded from: classes3.dex */
        public class a implements ax2<R> {

            /* renamed from: a  reason: collision with root package name */
            public final CompletableFuture<nyi<R>> f3770a;

            public a(b bVar) {
                this.f3770a = bVar;
            }

            @Override // com.oplus.aiunit.vision.ax2
            public final void onFailure(xv2<R> xv2, Throwable th) {
                this.f3770a.completeExceptionally(th);
            }

            @Override // com.oplus.aiunit.vision.ax2
            public final void onResponse(xv2<R> xv2, nyi<R> nyi) {
                this.f3770a.complete(nyi);
            }
        }

        public c(Type type) {
            this.f3769a = type;
        }

        @Override // com.oplus.aiunit.vision.yv2
        public final Object adapt(xv2 xv2) {
            pvd pvd = (pvd) xv2;
            b bVar = new b(pvd);
            pvd.W7(new a(bVar));
            return bVar;
        }

        @Override // com.oplus.aiunit.vision.yv2
        public final Type responseType() {
            return this.f3769a;
        }
    }

    @Override // com.oplus.aiunit.vision.yv2.a
    public final yv2<?, ?> get(Type type, Annotation[] annotationArr, u4j u4j) {
        if (yv2.a.getRawType(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type parameterUpperBound = yv2.a.getParameterUpperBound(0, (ParameterizedType) type);
            if (yv2.a.getRawType(parameterUpperBound) != nyi.class) {
                return new a(parameterUpperBound);
            }
            if (parameterUpperBound instanceof ParameterizedType) {
                return new c(yv2.a.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
