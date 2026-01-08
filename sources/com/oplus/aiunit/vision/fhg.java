package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class fhg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isNewItemNeedAdjust;
    final /* synthetic */ boolean $isOldItemNeedAdjust;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fhg(boolean z, boolean z2) {
        super(0);
        this.$isNewItemNeedAdjust = z;
        this.$isOldItemNeedAdjust = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "adjustEdrRateIfNeed, isNewItemNeedAdjust=" + this.$isNewItemNeedAdjust + ", isOldItemNeedAdjust=" + this.$isOldItemNeedAdjust;
    }
}
