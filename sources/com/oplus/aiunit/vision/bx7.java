package com.oplus.aiunit.vision;

import java.io.InputStream;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FileUtils.kt */
/* loaded from: classes10.dex */
public final class bx7 {
    @JvmStatic
    public static final byte[] a(InputStream inputStream, long j, int i) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        long j2 = 0;
        while (j2 < j) {
            try {
                j2 += inputStream.skip(j - j2);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        int i3 = i;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i3);
            if (read == -1) {
                break;
            }
            i2 += read;
            i3 -= read;
        }
        th = null;
        return ArraysKt.copyOfRange(bArr, 0, i2);
    }
}
