package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class gqd extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $forceMute;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gqd(boolean z) {
        super(0);
        this.$forceMute = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[adjustPlayerMuteState] forceMute = " + this.$forceMute;
    }
}
