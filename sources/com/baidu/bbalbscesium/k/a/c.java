package com.baidu.bbalbscesium.k.a;

import java.security.SecureRandom;

/* loaded from: classes.dex */
public class c {
    public static final SecureRandom b = new SecureRandom();

    /* renamed from: a  reason: collision with root package name */
    private e f524a;

    public c() {
        this.f524a = null;
        this.f524a = new e(new b(), 16);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        c cVar = new c();
        cVar.a(1, bArr, bArr2);
        return cVar.a(bArr3);
    }

    public void a(int i, byte[] bArr, byte[] bArr2) {
        this.f524a.a(i, bArr, bArr2, b);
    }

    public final byte[] a(byte[] bArr) {
        if (bArr != null) {
            return this.f524a.a(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("Null input buffer");
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        c cVar = new c();
        cVar.a(2, bArr, bArr2);
        return cVar.a(bArr3);
    }
}
