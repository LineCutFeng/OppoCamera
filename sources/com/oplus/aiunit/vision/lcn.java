package com.oplus.aiunit.vision;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* compiled from: VideoDecoder.java */
/* loaded from: classes5.dex */
public final class lcn extends MediaDataSource {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f6711a;

    public lcn(ByteBuffer byteBuffer) {
        this.f6711a = byteBuffer;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return (long) this.f6711a.limit();
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        ByteBuffer byteBuffer = this.f6711a;
        if (j >= ((long) byteBuffer.limit())) {
            return -1;
        }
        byteBuffer.position((int) j);
        int min = Math.min(i2, byteBuffer.remaining());
        byteBuffer.get(bArr, i, min);
        return min;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
