package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingRequestObserver.kt */
/* loaded from: classes10.dex */
public final class c70 extends Lambda implements Function0<String> {
    final /* synthetic */ int $mode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c70(int i) {
        super(0);
        this.$mode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "assembleResult, bitmap is null,maybe only mode = " + this.$mode;
    }
}
