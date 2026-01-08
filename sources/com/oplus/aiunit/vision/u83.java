package com.oplus.aiunit.vision;

import com.allawn.cryptography.util.cbor.CborOtherEnum;
import java.util.Objects;

/* compiled from: CborHalfPrecisionFloat.java */
/* loaded from: classes.dex */
public final class u83 extends a93 {
    public final float d;

    public u83(float f, long j) {
        super(CborOtherEnum.IEEE_754_HALF_PRECISION_FLOAT, j);
        this.d = f;
    }

    @Override // com.oplus.aiunit.vision.a93, com.oplus.aiunit.vision.z83
    public final boolean equals(Object obj) {
        if (!(obj instanceof u83)) {
            return false;
        }
        u83 u83 = (u83) obj;
        if (!super.equals(obj) || this.d != u83.d) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a93, com.oplus.aiunit.vision.z83
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.d));
    }

    @Override // com.oplus.aiunit.vision.a93
    public final String toString() {
        int i = (this.b > -1 ? 1 : (this.b == -1 ? 0 : -1));
        float f = this.d;
        if (i == 0) {
            return String.valueOf(f);
        }
        return this.b + "(" + f + ")";
    }
}
