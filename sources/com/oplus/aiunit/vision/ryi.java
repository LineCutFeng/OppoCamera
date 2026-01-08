package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;

/* compiled from: ResponseBodyImpl.java */
/* loaded from: classes9.dex */
public final class ryi extends ResponseBody {

    /* renamed from: a  reason: collision with root package name */
    public final s6i f9695a;
    public final ResponseBody b;
    public BufferedSource c;

    public ryi(ResponseBody responseBody, s6i s6i) {
        this.b = responseBody;
        this.f9695a = s6i;
    }

    @Override // okhttp3.ResponseBody
    public final long contentLength() {
        return this.b.contentLength();
    }

    @Override // okhttp3.ResponseBody
    @Nullable
    public final MediaType contentType() {
        return this.b.contentType();
    }

    @Override // okhttp3.ResponseBody
    public final BufferedSource source() {
        if (this.c == null) {
            this.c = Okio.buffer(new qyi(this, this.b.source()));
        }
        return this.c;
    }
}
