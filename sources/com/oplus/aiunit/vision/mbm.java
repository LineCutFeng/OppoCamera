package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineFrameLayout.kt */
/* loaded from: classes10.dex */
public final class mbm extends Lambda implements Function0<String> {
    final /* synthetic */ int $currentCloudSyncViewHeight;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mbm(int i) {
        super(0);
        this.$currentCloudSyncViewHeight = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkCloudSyncViewVisible]: currentCloudSyncViewHeight->" + this.$currentCloudSyncViewHeight;
    }
}
