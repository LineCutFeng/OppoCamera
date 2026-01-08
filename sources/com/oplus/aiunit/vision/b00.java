package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionVM.kt */
/* loaded from: classes10.dex */
public final class b00 extends Lambda implements Function0<String> {
    final /* synthetic */ int $arg;
    final /* synthetic */ int $filterIndex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b00(int i, int i2) {
        super(0);
        this.$arg = i;
        this.$filterIndex = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "filterOptRep replay. uiIndex:" + this.$arg + ", filterIndex:" + this.$filterIndex;
    }
}
