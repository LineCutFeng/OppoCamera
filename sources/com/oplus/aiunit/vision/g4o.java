package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowLoadingStrategy.kt */
/* loaded from: classes10.dex */
public final class g4o extends Lambda implements Function0<String> {
    final /* synthetic */ c4o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g4o(c4o c4o) {
        super(0);
        this.this$0 = c4o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("doCheckWindowFocusAccurateness change WindowFocus from "), this.this$0.i.b, " to 0");
    }
}
