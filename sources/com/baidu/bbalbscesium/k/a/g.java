package com.baidu.bbalbscesium.k.a;

import com.baidu.bbalbscesium.k.c.b;
import com.google.common.base.Ascii;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static volatile byte[] f527a;

    public static byte[] a() {
        if (f527a == null) {
            synchronized (g.class) {
                if (f527a == null) {
                    byte[] bArr = new byte[16];
                    System.arraycopy(b.a(), 0, bArr, 0, 16);
                    c cVar = new c();
                    cVar.a(2, bArr, bArr);
                    f527a = cVar.a(new byte[]{-71, -100, -115, Ascii.SUB, 39, -124, Ascii.SO, Ascii.SO, -31, -46, -56, 1, Ascii.EM, -127, -99, -107, -54, 51, 46, Ascii.SO, 68, -68, -19, Ascii.FS, 66, 19, -113, 5, Ascii.EM, -11, -123, 50});
                }
            }
        }
        return f527a;
    }
}
