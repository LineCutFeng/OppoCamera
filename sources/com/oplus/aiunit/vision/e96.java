package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingLogExt.kt */
/* loaded from: classes9.dex */
public final class e96 extends Lambda implements Function0<String> {
    final /* synthetic */ int $requestCode;
    final /* synthetic */ tkm $traceEntry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e96(tkm tkm, int i) {
        super(0);
        this.$traceEntry = tkm;
        this.$requestCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.$traceEntry.c);
        sb.append(" end!! requestCode:");
        sb.append(this.$requestCode);
        sb.append(", CostTime:");
        tkm tkm = this.$traceEntry;
        return gg8.a(tkm.e, tkm.d, sb);
    }
}
