package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class fvn extends Lambda implements Function1<l3j, CharSequence> {
    public static final fvn INSTANCE = new fvn();

    public fvn() {
        super(1);
    }

    public final CharSequence invoke(l3j l3j) {
        Intrinsics.checkNotNullParameter(l3j, "it");
        return l3j.j;
    }
}
