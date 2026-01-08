package com.oplus.aiunit.vision;

import java.math.BigInteger;
import java.util.Objects;

/* compiled from: CborUnsignedInteger.java */
/* loaded from: classes.dex */
public final class g93 extends z83 {
    public final BigInteger c;

    public g93(long j) {
        this(BigInteger.valueOf(j), -1);
    }

    public final Number b() {
        BigInteger valueOf = BigInteger.valueOf(Long.MAX_VALUE);
        BigInteger bigInteger = this.c;
        if (bigInteger.compareTo(valueOf) > 0 || bigInteger.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) < 0) {
            return bigInteger;
        }
        if (bigInteger.compareTo(BigInteger.valueOf(2147483647L)) > 0 || bigInteger.compareTo(BigInteger.valueOf(-2147483648L)) < 0) {
            return Long.valueOf(bigInteger.longValue());
        }
        return Integer.valueOf(bigInteger.intValue());
    }

    @Override // com.oplus.aiunit.vision.z83
    public final boolean equals(Object obj) {
        if (!(obj instanceof g93)) {
            return false;
        }
        g93 g93 = (g93) obj;
        if (!super.equals(obj) || !this.c.equals(g93.c)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.z83
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.c);
    }

    public final String toString() {
        int i = (this.b > -1 ? 1 : (this.b == -1 ? 0 : -1));
        BigInteger bigInteger = this.c;
        if (i == 0) {
            return bigInteger.toString(10);
        }
        return this.b + "(" + bigInteger.toString(10) + ")";
    }

    public g93(BigInteger bigInteger, int i) {
        super(0, (long) i);
        this.c = bigInteger;
    }
}
