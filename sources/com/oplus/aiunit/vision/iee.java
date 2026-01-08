package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingStack.kt */
/* loaded from: classes10.dex */
public final class iee extends Lambda implements Function1<yde, Boolean> {
    final /* synthetic */ boolean $isSupportParametric;
    final /* synthetic */ yde $record;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iee(boolean z, yde yde) {
        super(1);
        this.$isSupportParametric = z;
        this.$record = yde;
    }

    public final Boolean invoke(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "it");
        return Boolean.valueOf(bee.a(yde, this.$isSupportParametric) < bee.a(this.$record, this.$isSupportParametric));
    }
}
