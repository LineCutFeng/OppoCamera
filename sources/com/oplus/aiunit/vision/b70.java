package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingRequestObserver.kt */
/* loaded from: classes10.dex */
public final class b70 extends Lambda implements Function0<String> {
    final /* synthetic */ int $responseCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b70(int i) {
        super(0);
        this.$responseCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return kj1.a(new StringBuilder("assembleResult, detect no person ,responseCode:"), this.$responseCode, ' ');
    }
}
