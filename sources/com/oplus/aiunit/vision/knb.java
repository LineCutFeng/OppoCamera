package com.oplus.aiunit.vision;

import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LimitedInputStream.kt */
/* loaded from: classes9.dex */
public final class knb extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final InputStream f6391a;
    public long b;

    public knb(InputStream inputStream, long j) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        this.f6391a = inputStream;
        this.b = j;
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) this.b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6391a.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        long j = this.b;
        if (j <= 0) {
            return -1;
        }
        this.b = j - 1;
        return this.f6391a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "b");
        long j = this.b;
        if (j <= 0) {
            return -1;
        }
        int read = this.f6391a.read(bArr, i, Math.min(i2, (int) j));
        if (read > 0) {
            this.b -= (long) read;
        }
        return read;
    }
}
