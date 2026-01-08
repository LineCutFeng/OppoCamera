package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
/* loaded from: classes10.dex */
public final class cam extends Lambda implements Function0<String> {
    final /* synthetic */ int $currentSyncViewHeight;
    final /* synthetic */ int $newSyncViewHeight;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cam(int i, int i2) {
        super(0);
        this.$currentSyncViewHeight = i;
        this.$newSyncViewHeight = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateSyncViewWithoutAnim]: oldH=" + this.$currentSyncViewHeight + ",newH=" + this.$newSyncViewHeight;
    }
}
