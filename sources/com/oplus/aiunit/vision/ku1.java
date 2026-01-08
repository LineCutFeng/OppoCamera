package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseReloadTask.kt */
/* loaded from: classes8.dex */
public final class ku1 extends Lambda implements Function0<String> {
    final /* synthetic */ obb<Object> $itemInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ku1(obb<Object> obb) {
        super(0);
        this.$itemInfo = obb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "calculateDiff, RELOAD_DIFF_DEBUG oldItemInfo=" + this.$itemInfo;
    }
}
