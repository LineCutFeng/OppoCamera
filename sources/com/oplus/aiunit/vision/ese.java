package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParameterFloatArray.kt */
/* loaded from: classes4.dex */
public final class ese extends go<float[]> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ese(vre vre, uk ukVar) {
        super(vre, ukVar);
        Intrinsics.checkNotNullParameter(vre, "param");
        Intrinsics.checkNotNullParameter(ukVar, IndexProtocol.METHOD_UPDATE);
    }

    @Override // com.oplus.aiunit.vision.zha
    public final Object a() {
        return (float[]) ((float[]) this.c).clone();
    }
}
