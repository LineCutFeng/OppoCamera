package com.oplus.aiunit.vision;

import com.allawn.cryptography.util.cbor.CborOtherEnum;
import java.util.Objects;

/* compiled from: CborDoublePrecisionFloat.java */
/* loaded from: classes.dex */
public final class s83 extends a93 {
    public final double d;

    public s83(double d) {
        super(CborOtherEnum.IEEE_754_DOUBLE_PRECISION_FLOAT);
        this.d = d;
    }

    @Override // com.oplus.aiunit.vision.a93, com.oplus.aiunit.vision.z83
    public final boolean equals(Object obj) {
        if (!(obj instanceof s83)) {
            return false;
        }
        s83 s83 = (s83) obj;
        if (!super.equals(obj) || this.d != s83.d) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a93, com.oplus.aiunit.vision.z83
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Double.valueOf(this.d));
    }

    @Override // com.oplus.aiunit.vision.a93
    public final String toString() {
        int i = (this.b > -1 ? 1 : (this.b == -1 ? 0 : -1));
        double d = this.d;
        if (i == 0) {
            return String.valueOf(d);
        }
        return this.b + "(" + d + ")";
    }

    public s83(double d, long j) {
        super(CborOtherEnum.IEEE_754_DOUBLE_PRECISION_FLOAT, j);
        this.d = d;
    }
}
