package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabSyncScrollStrategy.kt */
/* loaded from: classes10.dex */
public final class gfm extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $coverIndex;
    final /* synthetic */ jt1<?> $trigger;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gfm(jt1<?> jt1, Integer num) {
        super(0);
        this.$trigger = jt1;
        this.$coverIndex = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "syncScrollByPath. trigger[" + this.$trigger.i.f4628a + "]'s coverIndex[" + this.$coverIndex + "] is invalid.";
    }
}
