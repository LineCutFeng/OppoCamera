package com.oplus.aiunit.vision;

import com.allawn.cryptography.util.cbor.CborOtherEnum;
import java.util.Objects;

/* compiled from: CborOther.java */
/* loaded from: classes.dex */
public class a93 extends z83 {
    public final CborOtherEnum c;

    public a93(CborOtherEnum cborOtherEnum) {
        this(cborOtherEnum, -1);
    }

    @Override // com.oplus.aiunit.vision.z83
    public boolean equals(Object obj) {
        if (!(obj instanceof a93)) {
            return false;
        }
        a93 a93 = (a93) obj;
        if (!super.equals(obj) || this.c != a93.c) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.z83
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.c);
    }

    public String toString() {
        return this.c.name();
    }

    public a93(CborOtherEnum cborOtherEnum, long j) {
        super(7, j);
        this.c = cborOtherEnum;
    }
}
