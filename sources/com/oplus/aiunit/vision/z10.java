package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class z10 extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $removeId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z10(Integer num) {
        super(0);
        this.$removeId = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "upgradeInnerStyle: delete style id->" + this.$removeId;
    }
}
