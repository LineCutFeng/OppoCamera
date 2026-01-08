package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.io.Closeable;

/* compiled from: IGroupPhotoEngine.kt */
/* loaded from: classes9.dex */
public interface mba extends Closeable {
    byte[] B(byte[] bArr);

    int C7();

    int E6();

    Bitmap G(Bitmap bitmap, byte[] bArr);

    boolean M4();

    boolean cancelProcess();

    long getVersion();

    void i3(Bitmap bitmap, byte[] bArr, p99 p99);

    boolean init();

    boolean q0(String str);

    int releaseMemory();
}
