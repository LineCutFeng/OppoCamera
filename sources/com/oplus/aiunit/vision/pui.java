package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;

/* compiled from: RequestBodyImpl.java */
/* loaded from: classes9.dex */
public final class pui extends RequestBody {

    /* renamed from: a  reason: collision with root package name */
    public final RequestBody f8694a;
    public final s6i b;
    public BufferedSink c;

    public pui(RequestBody requestBody, s6i s6i) {
        this.f8694a = requestBody;
        this.b = s6i;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.f8694a.contentLength();
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.f8694a.contentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(@NonNull BufferedSink bufferedSink) {
        if (this.c == null) {
            this.c = Okio.buffer(new oui(this, bufferedSink));
        }
        this.f8694a.writeTo(this.c);
        this.c.flush();
    }
}
