package com.baidu.bbalbscesium.k.c;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static byte[] f532a;
    private static byte[] b;

    public static byte[] a() {
        byte[] bArr = b;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(a.c).modPow(new BigInteger(a.d), new BigInteger(a.e)).toByteArray();
        b = byteArray;
        return byteArray;
    }

    public static byte[] b() {
        byte[] bArr = f532a;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(a.f531a).modPow(new BigInteger(a.b), new BigInteger(a.e)).toByteArray();
        f532a = byteArray;
        return byteArray;
    }
}
