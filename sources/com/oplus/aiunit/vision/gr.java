package com.oplus.aiunit.vision;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

/* compiled from: AcGzipRequestInterceptor.java */
/* loaded from: classes6.dex */
public final class gr extends RequestBody {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequestBody f4709a;

    public gr(RequestBody requestBody) {
        this.f4709a = requestBody;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return -1;
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.f4709a.contentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) {
        BufferedSink buffer = Okio.buffer(new GzipSink(bufferedSink));
        this.f4709a.writeTo(buffer);
        buffer.close();
    }
}
