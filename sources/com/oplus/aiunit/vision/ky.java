package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class ky extends Lambda implements Function0<String> {
    final /* synthetic */ sy $record;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ky(sy syVar) {
        super(0);
        this.$record = syVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "resume. record = " + this.$record;
    }
}
