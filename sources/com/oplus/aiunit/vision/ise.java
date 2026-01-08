package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParameterInt.kt */
/* loaded from: classes4.dex */
public final class ise extends go<Integer> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ise(vre<Integer> vre, zoa zoa) {
        super(vre, zoa);
        Intrinsics.checkNotNullParameter(vre, "param");
        Intrinsics.checkNotNullParameter(zoa, IndexProtocol.METHOD_UPDATE);
    }

    @Override // com.oplus.aiunit.vision.zha
    public final Object a() {
        return (Integer) this.c;
    }
}
