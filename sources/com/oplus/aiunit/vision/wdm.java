package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabConfig.kt */
/* loaded from: classes10.dex */
public final class wdm extends Lambda implements Function0<String> {
    final /* synthetic */ x8j $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wdm(x8j x8j) {
        super(0);
        this.$this_apply = x8j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "generatePickedMonthSWConfig: " + this.$this_apply.a();
    }
}
