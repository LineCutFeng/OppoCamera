package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionSection.kt */
/* loaded from: classes10.dex */
public final class hz extends Lambda implements Function0<String> {
    final /* synthetic */ int $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hz(int i) {
        super(0);
        this.$it = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initFilterSelector. onFilterSelectChanged. index=" + this.$it;
    }
}
