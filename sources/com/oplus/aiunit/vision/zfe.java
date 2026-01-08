package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class zfe extends Lambda implements Function1<yde, Boolean> {
    final /* synthetic */ yde $record;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zfe(yde yde) {
        super(1);
        this.$record = yde;
    }

    public final Boolean invoke(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "it");
        return Boolean.valueOf(Intrinsics.areEqual(yde.e(), this.$record.e()) && yde != this.$record);
    }
}
