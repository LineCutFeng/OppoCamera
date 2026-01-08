package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FlawDetectAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class l28 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Integer> $labelIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l28(List<Integer> list) {
        super(0);
        this.$labelIds = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkAiFlawDetectType, label id:" + this.$labelIds + " not in blur white list, skip";
    }
}
