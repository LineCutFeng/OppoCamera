package com.oplus.aiunit.vision;

import androidx.annotation.GuardedBy;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* compiled from: ExceptionPassthroughInputStream.java */
/* loaded from: classes5.dex */
public final class hd7 extends InputStream {
    @GuardedBy("POOL")
    public static final ArrayDeque c = new ArrayDeque(0);

    /* renamed from: a  reason: collision with root package name */
    public InputStream f5026a;
    public IOException b;

    static {
        char[] cArr = l9n.f6675a;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f5026a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5026a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.f5026a.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f5026a.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() {
        try {
            return this.f5026a.read();
        } catch (IOException e) {
            this.b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f5026a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        try {
            return this.f5026a.skip(j);
        } catch (IOException e) {
            this.b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        try {
            return this.f5026a.read(bArr);
        } catch (IOException e) {
            this.b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        try {
            return this.f5026a.read(bArr, i, i2);
        } catch (IOException e) {
            this.b = e;
            throw e;
        }
    }
}
