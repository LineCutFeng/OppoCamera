package com.oplus.aiunit.vision;

import com.allawn.cryptography.util.cbor.CborOtherEnum;
import com.allawn.cryptography.util.cbor.CborSimpleValueEnum;

/* compiled from: CborSimpleValue.java */
/* loaded from: classes.dex */
public final class c93 extends a93 {
    public final CborSimpleValueEnum d;
    public final int e;

    public c93(CborSimpleValueEnum cborSimpleValueEnum) {
        super(CborOtherEnum.SIMPLE_VALUE);
        this.e = cborSimpleValueEnum.getValue();
        this.d = cborSimpleValueEnum;
    }

    @Override // com.oplus.aiunit.vision.a93
    public final String toString() {
        CborSimpleValueEnum cborSimpleValueEnum = CborSimpleValueEnum.RESERVED;
        CborSimpleValueEnum cborSimpleValueEnum2 = this.d;
        if (cborSimpleValueEnum2 == cborSimpleValueEnum || cborSimpleValueEnum2 == CborSimpleValueEnum.UNASSIGNED) {
            return cic.a(new StringBuilder("simple("), this.e, ")");
        }
        return cborSimpleValueEnum2.toString();
    }

    public c93(CborSimpleValueEnum cborSimpleValueEnum, long j) {
        this(cborSimpleValueEnum);
        a(j);
    }

    public c93(int i) {
        super(i <= 23 ? CborOtherEnum.SIMPLE_VALUE : CborOtherEnum.SIMPLE_VALUE_FOLLOWING_BYTE);
        this.d = CborSimpleValueEnum.getType(i);
        this.e = i;
    }
}
