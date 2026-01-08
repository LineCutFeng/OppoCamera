package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabSyncScrollStrategy.kt */
/* loaded from: classes10.dex */
public final class ifm extends Lambda implements Function0<String> {
    final /* synthetic */ jt1<?> $follower;
    final /* synthetic */ int $followerIndex;
    final /* synthetic */ jt1<?> $trigger;
    final /* synthetic */ int $triggerItemIndex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ifm(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
        super(0);
        this.$trigger = jt1;
        this.$triggerItemIndex = i;
        this.$follower = jt12;
        this.$followerIndex = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "syncScrollPickedDayByDay. trigger[" + this.$trigger.i.f4628a + "]:" + this.$triggerItemIndex + " -> follower[" + this.$follower.i.f4628a + "]:" + this.$followerIndex;
    }
}
