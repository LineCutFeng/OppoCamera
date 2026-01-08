package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.InputStream;

/* compiled from: StreamUtil.java */
/* loaded from: classes.dex */
public final class udl {
    public static void a(@NonNull InputStream inputStream, @NonNull byte[] bArr, int i) {
        if (i < 0 || i > bArr.length - 0) {
            throw new IndexOutOfBoundsException();
        }
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, 0 + i2, i - i2);
            if (read >= 0) {
                i2 += read;
            } else {
                return;
            }
        }
    }
}
