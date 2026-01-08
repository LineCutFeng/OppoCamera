package org.tensorflow.contrib.android;

/* loaded from: classes3.dex */
public class RunStats implements AutoCloseable {
    private static byte[] b = {8, 3};

    /* renamed from: a  reason: collision with root package name */
    private long f16395a = allocate();

    private static native void add(long j, byte[] bArr);

    private static native long allocate();

    private static native void delete(long j);

    public synchronized void a(byte[] bArr) {
        add(this.f16395a, bArr);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        long j = this.f16395a;
        if (j != 0) {
            delete(j);
        }
        this.f16395a = 0;
    }

    public static byte[] a() {
        return b;
    }
}
