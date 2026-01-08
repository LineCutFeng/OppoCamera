package com.oplus.aiunit.vision;

import java.io.BufferedInputStream;
import java.io.InputStream;

/* compiled from: ExifBufferedInputStream.java */
/* loaded from: classes9.dex */
public final class od7 extends BufferedInputStream {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f7994a = false;

    public od7(InputStream inputStream) {
        super(inputStream, 1048576);
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.Closeable, java.lang.AutoCloseable, java.io.InputStream
    public final void close() {
        if (!this.f7994a) {
            ((BufferedInputStream) this).in = null;
        }
        super.close();
    }

    public od7(InputStream inputStream, int i) {
        super(inputStream);
    }
}
