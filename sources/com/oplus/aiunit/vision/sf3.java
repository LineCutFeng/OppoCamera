package com.oplus.aiunit.vision;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

/* compiled from: CloudGzipRequestInterceptor.java */
/* loaded from: classes6.dex */
public final class sf3 extends RequestBody {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequestBody f9886a;

    public sf3(RequestBody requestBody) {
        this.f9886a = requestBody;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return -1;
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.f9886a.contentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) {
        BufferedSink buffer = Okio.buffer(new GzipSink(bufferedSink));
        this.f9886a.writeTo(buffer);
        buffer.close();
    }
}
