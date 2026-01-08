package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* compiled from: BufferedOutputStream.java */
/* loaded from: classes5.dex */
public final class ng2 extends OutputStream {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final OutputStream f7585a;
    public byte[] b;
    public final k61 c;
    public int d;

    public ng2(@NonNull FileOutputStream fileOutputStream, @NonNull k61 k61) {
        this.f7585a = fileOutputStream;
        this.c = k61;
        this.b = (byte[]) k61.e(65536, byte[].class);
    }

    /* JADX INFO: finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        OutputStream outputStream = this.f7585a;
        try {
            flush();
            outputStream.close();
            byte[] bArr = this.b;
            if (bArr != null) {
                this.c.put(bArr);
                this.b = null;
            }
        } catch (Throwable th) {
            outputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        int i = this.d;
        OutputStream outputStream = this.f7585a;
        if (i > 0) {
            outputStream.write(this.b, 0, i);
            this.d = 0;
        }
        outputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        byte[] bArr = this.b;
        int i2 = this.d;
        int i3 = i2 + 1;
        this.d = i3;
        bArr[i2] = (byte) i;
        if (i3 == bArr.length && i3 > 0) {
            this.f7585a.write(bArr, 0, i3);
            this.d = 0;
        }
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.d;
            OutputStream outputStream = this.f7585a;
            if (i6 != 0 || i4 < this.b.length) {
                int min = Math.min(i4, this.b.length - i6);
                System.arraycopy(bArr, i5, this.b, this.d, min);
                int i7 = this.d + min;
                this.d = i7;
                i3 += min;
                byte[] bArr2 = this.b;
                if (i7 == bArr2.length && i7 > 0) {
                    outputStream.write(bArr2, 0, i7);
                    this.d = 0;
                    continue;
                }
            } else {
                outputStream.write(bArr, i5, i4);
                return;
            }
        } while (i3 < i2);
    }
}
