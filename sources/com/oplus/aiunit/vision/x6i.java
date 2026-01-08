package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProgressManager.kt */
/* loaded from: classes8.dex */
public final class x6i extends Lambda implements Function0<String> {
    final /* synthetic */ String $startFlag;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x6i(String str) {
        super(0);
        this.$startFlag = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "resetFlag. invalid flags. startFlag=" + this.$startFlag;
    }
}
