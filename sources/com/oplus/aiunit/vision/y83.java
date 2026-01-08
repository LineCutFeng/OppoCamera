package com.oplus.aiunit.vision;

import java.math.BigInteger;
import java.util.Objects;

/* compiled from: CborNegativeInteger.java */
/* loaded from: classes.dex */
public final class y83 extends z83 {
    public final BigInteger c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y83(BigInteger bigInteger, long j) {
        super(1, j);
        boolean z = true;
        this.c = bigInteger;
        String str = "value " + bigInteger + " is not < 0";
        if (!(bigInteger.signum() >= 0 ? false : z)) {
            throw new IllegalArgumentException(str);
        }
    }

    @Override // com.oplus.aiunit.vision.z83
    public final boolean equals(Object obj) {
        if (!(obj instanceof y83)) {
            return false;
        }
        y83 y83 = (y83) obj;
        if (!super.equals(obj) || !this.c.equals(y83.c)) {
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
}
