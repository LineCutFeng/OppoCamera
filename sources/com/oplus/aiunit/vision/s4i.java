package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProXDRProcessorImpl.kt */
/* loaded from: classes10.dex */
public final class s4i extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s4i(Throwable th) {
        super(0);
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[debugDumpBitmap] err = ");
        this.$it.printStackTrace();
        sb.append(Unit.INSTANCE);
        return sb.toString();
    }
}
