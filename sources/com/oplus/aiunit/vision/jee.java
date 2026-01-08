package com.oplus.aiunit.vision;

import android.text.TextUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingStack.kt */
/* loaded from: classes10.dex */
public final class jee extends Lambda implements Function1<yde, Boolean> {
    final /* synthetic */ String $effectName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jee(String str) {
        super(1);
        this.$effectName = str;
    }

    public final Boolean invoke(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "it");
        return Boolean.valueOf(TextUtils.isEmpty(this.$effectName) ? true : Intrinsics.areEqual(this.$effectName, yde.e()));
    }
}
