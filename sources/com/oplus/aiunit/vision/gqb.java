package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSEffectImpl.kt */
/* loaded from: classes9.dex */
public final class gqb extends Lambda implements Function0<String> {
    final /* synthetic */ int $hitIndex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gqb(int i) {
        super(0);
        this.$hitIndex = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[clickItem] hitIndex=" + this.$hitIndex;
    }
}
