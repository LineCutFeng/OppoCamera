package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabSyncScrollStrategy.kt */
/* loaded from: classes10.dex */
public final class ffm extends Lambda implements Function0<String> {
    final /* synthetic */ String $anchorPath;
    final /* synthetic */ int $followerIndex;
    final /* synthetic */ int $triggerItemIndex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ffm(int i, int i2, String str) {
        super(0);
        this.$triggerItemIndex = i;
        this.$followerIndex = i2;
        this.$anchorPath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "syncScrollByPath, index: " + this.$triggerItemIndex + "->" + this.$followerIndex + ", anchorPath=" + this.$anchorPath;
    }
}
