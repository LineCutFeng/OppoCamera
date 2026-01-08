package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;

/* compiled from: ResponseBodyImpl.java */
/* loaded from: classes9.dex */
public final class qyi extends ForwardingSource {

    /* renamed from: a  reason: collision with root package name */
    public long f9215a = 0;
    public final /* synthetic */ ryi b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qyi(ryi ryi, BufferedSource bufferedSource) {
        super(bufferedSource);
        this.b = ryi;
    }

    @Override // okio.ForwardingSource, okio.Source
    public final long read(@NonNull Buffer buffer, long j) {
        long j2;
        boolean z;
        long read = super.read(buffer, j);
        long j3 = this.f9215a;
        int i = (read > -1 ? 1 : (read == -1 ? 0 : -1));
        if (i != 0) {
            j2 = read;
        } else {
            j2 = 0;
        }
        long j4 = j3 + j2;
        this.f9215a = j4;
        ryi ryi = this.b;
        s6i s6i = ryi.f9695a;
        if (s6i != null) {
            long contentLength = ryi.b.contentLength();
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            s6i.a(j4, contentLength, z);
        }
        return read;
    }
}
