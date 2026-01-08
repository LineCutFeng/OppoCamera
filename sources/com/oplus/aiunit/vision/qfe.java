package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class qfe extends Lambda implements Function1<yde, Boolean> {
    public static final qfe INSTANCE = new qfe();

    public qfe() {
        super(1);
    }

    public final Boolean invoke(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "it");
        return Boolean.valueOf(((yde instanceof syn) && ((syn) yde).o()) || (yde instanceof qjh));
    }
}
