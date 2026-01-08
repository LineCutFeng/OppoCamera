package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;

/* compiled from: SpeedLimitRequestBody.kt */
/* loaded from: classes6.dex */
public final class t3l extends RequestBody {

    /* renamed from: a  reason: collision with root package name */
    public final RequestBody f10203a;
    public final r3l b;
    public final w3l c;

    public t3l(RequestBody requestBody, r3l r3l, w3l w3l) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(r3l, "speedDetector");
        Intrinsics.checkNotNullParameter(w3l, "speedManager");
        this.f10203a = requestBody;
        this.b = r3l;
        this.c = w3l;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.f10203a.contentLength();
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.f10203a.contentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) {
        Intrinsics.checkNotNullParameter(bufferedSink, "sink");
        BufferedSink buffer = Okio.buffer(new s3l(this, bufferedSink, bufferedSink));
        this.f10203a.writeTo(buffer);
        buffer.flush();
    }
}
