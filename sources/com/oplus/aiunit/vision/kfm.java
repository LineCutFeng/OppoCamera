package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabSyncScrollStrategy.kt */
/* loaded from: classes10.dex */
public final class kfm extends Lambda implements Function0<String> {
    final /* synthetic */ jt1<?> $follower;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kfm(jt1<?> jt1) {
        super(0);
        this.$follower = jt1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("syncScrollPickedDayByDay. follower["), this.$follower.i.f4628a, "] haven't nearest TimeNode.");
    }
}
