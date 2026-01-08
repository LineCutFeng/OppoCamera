package com.oplus.aiunit.vision;

import java.io.InterruptedIOException;
import java.io.OutputStream;

/* compiled from: InterruptableOutputStream.java */
/* loaded from: classes10.dex */
public final class o8b extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final OutputStream f7936a;
    public volatile boolean b = false;

    public o8b(OutputStream outputStream) {
        this.f7936a = outputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7936a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        if (!this.b) {
            this.f7936a.flush();
            return;
        }
        throw new InterruptedIOException();
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        if (!this.b) {
            this.f7936a.write(i);
            return;
        }
        throw new InterruptedIOException();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            if (!this.b) {
                int min = Math.min(4096, i3 - i);
                this.f7936a.write(bArr, i, min);
                i += min;
            } else {
                throw new InterruptedIOException();
            }
        }
    }
}
