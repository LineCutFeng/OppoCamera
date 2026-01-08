package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class ee5 extends Lambda implements Function0<String> {
    final /* synthetic */ i68 $frameInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ee5(i68 i68) {
        super(0);
        this.$frameInfo = i68;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "playTransitionAnimation frameInfo error frameInfo: " + this.$frameInfo;
    }
}
