package com.oplus.aiunit.vision;

import com.google.common.base.Ascii;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import java.util.HashMap;

/* compiled from: TrackAdapter.kt */
/* loaded from: classes9.dex */
public abstract class dlm {
    public static String a(String str, ErrorCode errorCode, String str2, String str3) {
        return str + errorCode + str2 + str3;
    }

    public static int b(int i, byte[] bArr) {
        int i2 = i + 1;
        int i3 = i2 + 1;
        return (bArr[i3 + 1] << Ascii.CAN) | (bArr[i] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16);
    }

    public abstract void c();

    public abstract void d();

    public abstract void e(String str, String str2, HashMap hashMap);
}
