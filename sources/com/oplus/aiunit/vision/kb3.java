package com.oplus.aiunit.vision;

import okhttp3.internal.http2.Http2Connection;

/* compiled from: Chronoscope.kt */
/* loaded from: classes8.dex */
public final class kb3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ lb3 f6252a;

    public kb3(lb3 lb3) {
        this.f6252a = lb3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = (long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS;
        lb3 lb3 = this.f6252a;
        if (!lb3.f6690a.invoke(Long.valueOf(lb3.f * (j / lb3.c))).booleanValue()) {
            lb3.a();
        } else {
            lb3.f++;
        }
    }
}
