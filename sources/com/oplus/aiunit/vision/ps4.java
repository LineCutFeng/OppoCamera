package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ContentLengthInputStream.java */
/* loaded from: classes5.dex */
public final class ps4 extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public final long f8663a;
    public int b;

    public ps4(@NonNull InputStream inputStream, long j) {
        super(inputStream);
        this.f8663a = j;
    }

    public final void a(int i) {
        if (i >= 0) {
            this.b += i;
            return;
        }
        long j = this.f8663a;
        if (j - ((long) this.b) > 0) {
            StringBuilder a2 = gq.a("Failed to read all expected data, expected: ", j, ", but read: ");
            a2.append(this.b);
            throw new IOException(a2.toString());
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f8663a - ((long) this.b), (long) ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int read;
        read = super.read();
        a(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int read;
        read = super.read(bArr, i, i2);
        a(read);
        return read;
    }
}
