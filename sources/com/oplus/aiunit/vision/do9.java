package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HardwareDisplayImpl.kt */
/* loaded from: classes9.dex */
public final class do9 extends Lambda implements Function1<String, String> {
    final /* synthetic */ xn9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public do9(xn9 xn9) {
        super(1);
        this.this$0 = xn9;
    }

    public final String invoke(String str) {
        String R6;
        Intrinsics.checkNotNullParameter(str, "it");
        h7a h7a = this.this$0.b;
        return (h7a == null || (R6 = h7a.R6(str, null)) == null) ? "" : R6;
    }
}
