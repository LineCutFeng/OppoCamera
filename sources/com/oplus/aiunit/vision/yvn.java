package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class yvn extends Lambda implements Function1<l3j, CharSequence> {
    public static final yvn INSTANCE = new yvn();

    public yvn() {
        super(1);
    }

    public final CharSequence invoke(l3j l3j) {
        Intrinsics.checkNotNullParameter(l3j, "it");
        return l3j.j;
    }
}
