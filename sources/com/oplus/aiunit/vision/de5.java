package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class de5 extends Lambda implements Function0<String> {
    final /* synthetic */ hy0 $newState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public de5(hy0 hy0) {
        super(0);
        this.$newState = hy0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onStateChanged newState: " + this.$newState;
    }
}
