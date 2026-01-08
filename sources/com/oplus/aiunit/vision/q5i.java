package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProcessingUIController.kt */
/* loaded from: classes10.dex */
public final class q5i extends Lambda implements Function0<String> {
    final /* synthetic */ cz $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q5i(cz czVar) {
        super(0);
        this.$result = czVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[endComposition] error type: " + s58.x(this.$result);
    }
}
