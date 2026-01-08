package com.baidu.sec.privacy.f;

import android.util.Base64;

/* compiled from: AESUtil.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static byte[] f1211a;

    public static String a(byte[] bArr) {
        byte[] b;
        if (bArr != null) {
            try {
                if (!(bArr.length == 0 || (b = b(a(), bArr)) == null || b.length <= 0)) {
                    return Base64.encodeToString(b, 0);
                }
                return null;
            } catch (Throwable th) {
                c.a(th);
            }
        }
        return null;
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            return com.baidu.xclient.gdid.a.a(bArr2, bArr);
        } catch (Throwable th) {
            c.a(th);
            return null;
        }
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new String(a(a(), Base64.decode(str, 0)));
        } catch (Throwable th) {
            c.a(th);
            return null;
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            return com.baidu.xclient.gdid.a.b(bArr2, bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static synchronized byte[] a() {
        byte[] bArr;
        synchronized (a.class) {
            try {
                byte[] bArr2 = f1211a;
                if (bArr2 == null || bArr2.length != 16) {
                    f1211a = Base64.decode(new byte[]{77, 122, 65, 121, 77, 84, 73, 120, 77, 68, 74, 107, 97, 87, 78, 49, 90, 71, 108, 104, 89, 103, kotlin.io.encoding.Base64.padSymbol, kotlin.io.encoding.Base64.padSymbol}, 0);
                }
                bArr = f1211a;
            } catch (Throwable th) {
                try {
                    bArr = new byte[0];
                    c.a(th);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return bArr;
    }
}
