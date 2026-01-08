package com.oplus.aiunit.vision;

import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrOliveTransformImpl.kt */
/* loaded from: classes6.dex */
public final class qs9 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f9146a;

    public qs9(ByteBuffer byteBuffer) {
        this.f9146a = byteBuffer;
    }

    @Override // java.io.InputStream
    public final int read() {
        ByteBuffer byteBuffer = this.f9146a;
        if (byteBuffer.position() < byteBuffer.limit()) {
            return byteBuffer.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "b");
        ByteBuffer byteBuffer = this.f9146a;
        int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return -1;
        }
        int min = Math.min(i2, remaining);
        byteBuffer.get(bArr, i, min);
        return min;
    }
}
