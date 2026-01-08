package com.oplus.aiunit.vision;

import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.rui;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;

/* compiled from: OkHttpCall.java */
/* loaded from: classes3.dex */
public final class pvd<T> implements xv2<T> {

    /* renamed from: a  reason: collision with root package name */
    public final avi f8705a;
    public final Object[] b;
    public final Call.Factory c;
    public final iu4<ResponseBody, T> d;
    public volatile boolean e;
    public Call f;
    public Throwable g;
    public boolean h;

    /* compiled from: OkHttpCall.java */
    /* loaded from: classes3.dex */
    public class a implements Callback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ax2 f8706a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(ax2 ax2) {
            this.f8706a = ax2;
        }

        @Override // okhttp3.Callback
        public final void onFailure(Call call, IOException iOException) {
            try {
                this.f8706a.onFailure(pvd.this, iOException);
            } catch (Throwable th) {
                x9n.m(th);
                th.printStackTrace();
            }
        }

        @Override // okhttp3.Callback
        public final void onResponse(Call call, Response response) {
            ax2 ax2 = this.f8706a;
            pvd pvd = pvd.this;
            try {
                try {
                    ax2.onResponse(pvd, pvd.d(response));
                } catch (Throwable th) {
                    x9n.m(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                x9n.m(th2);
                try {
                    ax2.onFailure(pvd, th2);
                } catch (Throwable th3) {
                    x9n.m(th3);
                    th3.printStackTrace();
                }
            }
        }
    }

    /* compiled from: OkHttpCall.java */
    /* loaded from: classes3.dex */
    public static final class b extends ResponseBody {

        /* renamed from: a  reason: collision with root package name */
        public final ResponseBody f8707a;
        public final BufferedSource b;
        public IOException c;

        /* compiled from: OkHttpCall.java */
        /* loaded from: classes3.dex */
        public class a extends ForwardingSource {
            public a(BufferedSource bufferedSource) {
                super(bufferedSource);
            }

            @Override // okio.ForwardingSource, okio.Source
            public final long read(Buffer buffer, long j) {
                try {
                    return super.read(buffer, j);
                } catch (IOException e) {
                    b.this.c = e;
                    throw e;
                }
            }
        }

        public b(ResponseBody responseBody) {
            this.f8707a = responseBody;
            this.b = Okio.buffer(new a(responseBody.source()));
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f8707a.close();
        }

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            return this.f8707a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            return this.f8707a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public final BufferedSource source() {
            return this.b;
        }
    }

    /* compiled from: OkHttpCall.java */
    /* loaded from: classes3.dex */
    public static final class c extends ResponseBody {

        /* renamed from: a  reason: collision with root package name */
        public final MediaType f8709a;
        public final long b;

        public c(MediaType mediaType, long j) {
            this.f8709a = mediaType;
            this.b = j;
        }

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            return this.b;
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            return this.f8709a;
        }

        @Override // okhttp3.ResponseBody
        public final BufferedSource source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public pvd(avi avi, Object[] objArr, Call.Factory factory, iu4<ResponseBody, T> iu4) {
        this.f8705a = avi;
        this.b = objArr;
        this.c = factory;
        this.d = iu4;
    }

    @Override // com.oplus.aiunit.vision.xv2
    public final void W7(ax2<T> ax2) {
        Call call;
        Throwable th;
        synchronized (this) {
            if (!this.h) {
                this.h = true;
                call = this.f;
                th = this.g;
                if (call == null && th == null) {
                    Call a2 = a();
                    this.f = a2;
                    call = a2;
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th != null) {
            ax2.onFailure(this, th);
            return;
        }
        if (this.e) {
            call.cancel();
        }
        call.enqueue(new a(ax2));
    }

    public final Call a() {
        HttpUrl httpUrl;
        avi avi = this.f8705a;
        avi.getClass();
        Object[] objArr = this.b;
        int length = objArr.length;
        hse<?>[] hseArr = avi.j;
        if (length == hseArr.length) {
            rui rui = new rui(avi.c, avi.b, avi.d, avi.e, avi.f, avi.g, avi.h, avi.i);
            if (avi.k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(objArr[i]);
                hseArr[i].a(rui, objArr[i]);
            }
            HttpUrl.Builder builder = rui.d;
            if (builder != null) {
                httpUrl = builder.build();
            } else {
                String str = rui.c;
                HttpUrl httpUrl2 = rui.b;
                httpUrl = httpUrl2.resolve(str);
                if (httpUrl == null) {
                    throw new IllegalArgumentException("Malformed URL. Base: " + httpUrl2 + ", Relative: " + rui.c);
                }
            }
            rui.a aVar = rui.k;
            if (aVar == null) {
                FormBody.Builder builder2 = rui.j;
                if (builder2 != null) {
                    aVar = builder2.build();
                } else {
                    MultipartBody.Builder builder3 = rui.i;
                    if (builder3 != null) {
                        aVar = builder3.build();
                    } else if (rui.h) {
                        aVar = RequestBody.create((MediaType) null, new byte[0]);
                    }
                }
            }
            MediaType mediaType = rui.g;
            Headers.Builder builder4 = rui.f;
            if (mediaType != null) {
                if (aVar != null) {
                    aVar = new rui.a(aVar, mediaType);
                } else {
                    builder4.add(HttpHeaders.CONTENT_TYPE, mediaType.toString());
                }
            }
            Call newCall = this.c.newCall(rui.e.url(httpUrl).headers(builder4.build()).method(rui.f9638a, aVar).tag(g9b.class, new g9b(avi.f2113a, arrayList)).build());
            if (newCall != null) {
                return newCall;
            }
            throw new NullPointerException("Call.Factory returned null.");
        }
        throw new IllegalArgumentException(cic.a(be8.a("Argument count (", length, ") doesn't match expected count ("), hseArr.length, ")"));
    }

    public final Call b() {
        Call call = this.f;
        if (call != null) {
            return call;
        }
        Throwable th = this.g;
        if (th == null) {
            try {
                Call a2 = a();
                this.f = a2;
                return a2;
            } catch (IOException | Error | RuntimeException e) {
                x9n.m(e);
                this.g = e;
                throw e;
            }
        } else if (th instanceof IOException) {
            throw ((IOException) th);
        } else if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        } else {
            throw ((Error) th);
        }
    }

    @Override // com.oplus.aiunit.vision.xv2
    public final void cancel() {
        Call call;
        this.e = true;
        synchronized (this) {
            call = this.f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.xv2, java.lang.Object
    /* renamed from: clone */
    public final xv2 mo54clone() {
        return new pvd(this.f8705a, this.b, this.c, this.d);
    }

    /* JADX INFO: finally extract failed */
    public final nyi<T> d(Response response) {
        ResponseBody body = response.body();
        Response build = response.newBuilder().body(new c(body.contentType(), body.contentLength())).build();
        int code = build.code();
        if (code < 200 || code >= 300) {
            try {
                Buffer buffer = new Buffer();
                body.source().readAll(buffer);
                ResponseBody create = ResponseBody.create(body.contentType(), body.contentLength(), buffer);
                Objects.requireNonNull(create, "body == null");
                if (!build.isSuccessful()) {
                    nyi<T> nyi = new nyi<>(build, null, create);
                    body.close();
                    return nyi;
                }
                throw new IllegalArgumentException("rawResponse should not be successful response");
            } catch (Throwable th) {
                body.close();
                throw th;
            }
        } else if (code == 204 || code == 205) {
            body.close();
            if (build.isSuccessful()) {
                return new nyi<>(build, null, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } else {
            b bVar = new b(body);
            try {
                T convert = this.d.convert(bVar);
                if (build.isSuccessful()) {
                    return new nyi<>(build, convert, null);
                }
                throw new IllegalArgumentException("rawResponse must be successful response");
            } catch (RuntimeException e) {
                IOException iOException = bVar.c;
                if (iOException == null) {
                    throw e;
                }
                throw iOException;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xv2
    public final nyi<T> execute() {
        Call b2;
        synchronized (this) {
            if (!this.h) {
                this.h = true;
                b2 = b();
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.e) {
            b2.cancel();
        }
        return d(b2.execute());
    }

    @Override // com.oplus.aiunit.vision.xv2
    public final boolean isCanceled() {
        boolean z = true;
        if (this.e) {
            return true;
        }
        synchronized (this) {
            Call call = this.f;
            if (call == null || !call.isCanceled()) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.xv2
    public final synchronized Request request() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return b().request();
    }

    @Override // com.oplus.aiunit.vision.xv2, java.lang.Object
    /* renamed from: clone  reason: collision with other method in class */
    public final Object mo54clone() {
        return new pvd(this.f8705a, this.b, this.c, this.d);
    }
}
