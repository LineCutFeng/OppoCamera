package com.baidu.bbalbscesium.k.d;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class e implements d {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f536a;
    private BigInteger b;

    public e(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f536a = bigInteger;
        this.b = bigInteger2;
    }

    @Override // com.baidu.bbalbscesium.k.d.d
    public BigInteger a() {
        return this.f536a;
    }

    @Override // com.baidu.bbalbscesium.k.d.d
    public BigInteger b() {
        return this.b;
    }

    public e(byte[] bArr, byte[] bArr2) {
        this.f536a = new BigInteger(bArr);
        this.b = new BigInteger(bArr2);
    }
}
