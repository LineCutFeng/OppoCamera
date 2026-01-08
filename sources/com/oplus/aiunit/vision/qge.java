package com.oplus.aiunit.vision;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: OplusByteBufferInputStream.java */
/* loaded from: classes9.dex */
public final class qge extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f8984a;

    public qge(ByteBuffer byteBuffer) {
        this.f8984a = byteBuffer;
    }

    @Override // java.io.InputStream
    public final int read() {
        ByteBuffer byteBuffer = this.f8984a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        return byteBuffer.get() & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        ByteBuffer byteBuffer = this.f8984a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i2, byteBuffer.remaining());
        byteBuffer.get(bArr, i, min);
        return min;
    }
}
