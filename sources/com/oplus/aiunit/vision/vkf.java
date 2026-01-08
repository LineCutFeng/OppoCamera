package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContinuationPageSection.kt */
/* loaded from: classes8.dex */
public final class vkf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isFold;
    final /* synthetic */ boolean $isHostOnDefaultDisplay;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vkf(boolean z, boolean z2) {
        super(0);
        this.$isHostOnDefaultDisplay = z;
        this.$isFold = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryClearContinuationInfo] isHostOnDefaultDisplay=" + this.$isHostOnDefaultDisplay + ", isFold=" + this.$isFold;
    }
}
