package com.baidu.bbalbscesium.k.a;

import javax.crypto.ShortBufferException;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class h implements i {

    /* renamed from: a  reason: collision with root package name */
    private int f528a;

    public h(int i) {
        this.f528a = i;
    }

    @Override // com.baidu.bbalbscesium.k.a.i
    public int a(int i) {
        int i2 = this.f528a;
        return i2 - (i % i2);
    }

    @Override // com.baidu.bbalbscesium.k.a.i
    public void b(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if (i + i2 <= bArr.length) {
                byte b = (byte) (i2 & 255);
                for (int i3 = 0; i3 < i2; i3++) {
                    bArr[i3 + i] = b;
                }
                return;
            }
            throw new ShortBufferException("Buffer too small to hold padding");
        }
    }

    @Override // com.baidu.bbalbscesium.k.a.i
    public int a(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr == null || i2 == 0) {
            return 0;
        }
        int i4 = i2 + i;
        byte b = bArr[i4 - 1];
        int i5 = b & 255;
        if (i5 < 1 || i5 > this.f528a || (i3 = i4 - i5) < i) {
            return -1;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (bArr[i3 + i6] != b) {
                return -1;
            }
        }
        return i3;
    }
}
