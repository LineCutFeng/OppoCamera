package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;

/* compiled from: SpeedLimitResponseBody.kt */
/* loaded from: classes6.dex */
public final class v3l extends ResponseBody {

    /* renamed from: a  reason: collision with root package name */
    public BufferedSource f11089a;
    public final ResponseBody b;
    public final r3l c;
    public final w3l d;

    public v3l(ResponseBody responseBody, r3l r3l, w3l w3l) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(r3l, "speedDetector");
        Intrinsics.checkNotNullParameter(w3l, "speedManager");
        this.b = responseBody;
        this.c = r3l;
        this.d = w3l;
    }

    @Override // okhttp3.ResponseBody
    public final long contentLength() {
        Long valueOf = Long.valueOf(this.b.contentLength());
        if (valueOf != null) {
            return valueOf.longValue();
        }
        return 0;
    }

    @Override // okhttp3.ResponseBody
    public final MediaType contentType() {
        return this.b.contentType();
    }

    @Override // okhttp3.ResponseBody
    public final BufferedSource source() {
        BufferedSource bufferedSource = this.f11089a;
        if (bufferedSource != null) {
            return bufferedSource;
        }
        BufferedSource source = this.b.source();
        BufferedSource buffer = Okio.buffer(new u3l(this, source, source));
        this.f11089a = buffer;
        return buffer;
    }
}
