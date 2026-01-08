package com.oplus.aiunit.vision;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: CborByteString.java */
/* loaded from: classes.dex */
public final class q83 extends z83 {
    public final byte[] c;

    public q83(byte[] bArr) {
        this(bArr, -1);
    }

    public final byte[] b() {
        byte[] bArr = this.c;
        return Arrays.copyOf(bArr, bArr.length);
    }

    @Override // com.oplus.aiunit.vision.z83
    public final boolean equals(Object obj) {
        if (!(obj instanceof q83)) {
            return false;
        }
        q83 q83 = (q83) obj;
        q83.getClass();
        if (!super.equals(obj) || !Arrays.equals(this.c, q83.c)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.z83
    public final int hashCode() {
        return Arrays.hashCode(this.c) + (Objects.hash(Integer.valueOf(super.hashCode()), Boolean.FALSE) * 31);
    }

    public final String toString() {
        long j = this.b;
        int i = (j > 2 ? 1 : (j == 2 ? 0 : -1));
        byte[] bArr = this.c;
        if (i == 0) {
            return new BigInteger(bArr).toString(10);
        }
        if (j == 3) {
            return BigInteger.valueOf(-1).subtract(new BigInteger(bArr)).toString(10);
        }
        String str = "h'" + yfj.p(bArr) + "'";
        if (this.b == -1) {
            return str;
        }
        return this.b + "(" + str + ")";
    }

    public q83(byte[] bArr, long j) {
        super(2, j);
        this.c = bArr;
    }
}
