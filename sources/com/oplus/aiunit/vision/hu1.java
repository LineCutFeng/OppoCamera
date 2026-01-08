package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseReloadTask.kt */
/* loaded from: classes8.dex */
public final class hu1 extends Lambda implements Function0<String> {
    final /* synthetic */ vei $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(vei vei) {
        super(0);
        this.$this_apply = vei;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "calculateDiff lastRange isInvalid = " + this.$this_apply;
    }
}
