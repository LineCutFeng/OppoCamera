package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsViewModel.kt */
/* loaded from: classes7.dex */
public final class jrf extends Lambda implements Function0<String> {
    final /* synthetic */ int $slot;
    final /* synthetic */ brf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jrf(int i, brf brf) {
        super(0);
        this.$slot = i;
        this.this$0 = brf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadPhotoItemViewDataByIndex]slot not in data set, slot:" + this.$slot + ", dataLoading:" + this.this$0.c.H();
    }
}
