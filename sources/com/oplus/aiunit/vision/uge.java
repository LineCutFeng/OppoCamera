package com.oplus.aiunit.vision;

import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: OplusCountedDataInputStream.java */
/* loaded from: classes9.dex */
public final class uge extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public int f10797a = 0;
    public final byte[] b;
    public final ByteBuffer c;

    public uge(InputStream inputStream) {
        super(inputStream);
        byte[] bArr = new byte[8];
        this.b = bArr;
        this.c = ByteBuffer.wrap(bArr);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        int read = ((FilterInputStream) this).in.read(bArr);
        this.f10797a += read >= 0 ? read : 0;
        return read;
    }

    public final int readInt() {
        if (read(this.b, 0, 4) == 4) {
            ByteBuffer byteBuffer = this.c;
            byteBuffer.rewind();
            return byteBuffer.getInt();
        }
        throw new EOFException();
    }

    public final short readShort() {
        if (read(this.b, 0, 2) == 2) {
            ByteBuffer byteBuffer = this.c;
            byteBuffer.rewind();
            return byteBuffer.getShort();
        }
        throw new EOFException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        long skip = ((FilterInputStream) this).in.skip(j);
        this.f10797a = (int) (((long) this.f10797a) + skip);
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int read = ((FilterInputStream) this).in.read(bArr, i, i2);
        this.f10797a += read >= 0 ? read : 0;
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = ((FilterInputStream) this).in.read();
        this.f10797a += read >= 0 ? 1 : 0;
        return read;
    }
}
