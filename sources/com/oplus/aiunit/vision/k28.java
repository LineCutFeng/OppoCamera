package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FlawDetectAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class k28 extends Lambda implements Function0<String> {
    final /* synthetic */ int $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k28(int i) {
        super(0);
        this.$it = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("checkAiFlawDetectType, label id:"), this.$it, " in reflection black list, skip");
    }
}
