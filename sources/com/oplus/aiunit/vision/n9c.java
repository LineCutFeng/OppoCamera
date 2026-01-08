package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;

/* compiled from: MarkEnforcingInputStream.java */
/* loaded from: classes5.dex */
public final class n9c extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public int f7498a = Integer.MIN_VALUE;

    public n9c(@NonNull hd7 hd7) {
        super(hd7);
    }

    public final long a(long j) {
        int i = this.f7498a;
        if (i == 0) {
            return -1;
        }
        if (i == Integer.MIN_VALUE || j <= ((long) i)) {
            return j;
        }
        return (long) i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        int i = this.f7498a;
        if (i == Integer.MIN_VALUE) {
            return super.available();
        }
        return Math.min(i, super.available());
    }

    public final void c(long j) {
        int i = this.f7498a;
        if (i != Integer.MIN_VALUE && j != -1) {
            this.f7498a = (int) (((long) i) - j);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        super.mark(i);
        this.f7498a = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (a(1) == -1) {
            return -1;
        }
        int read = super.read();
        c(1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        super.reset();
        this.f7498a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        long a2 = a(j);
        if (a2 == -1) {
            return 0;
        }
        long skip = super.skip(a2);
        c(skip);
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(@NonNull byte[] bArr, int i, int i2) {
        int a2 = (int) a((long) i2);
        if (a2 == -1) {
            return -1;
        }
        int read = super.read(bArr, i, a2);
        c((long) read);
        return read;
    }
}
