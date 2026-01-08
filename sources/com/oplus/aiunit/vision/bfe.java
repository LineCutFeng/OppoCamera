package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class bfe extends Lambda implements Function1<yde, Boolean> {
    public static final bfe INSTANCE = new bfe();

    public bfe() {
        super(1);
    }

    public final Boolean invoke(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "it");
        return Boolean.TRUE;
    }
}
