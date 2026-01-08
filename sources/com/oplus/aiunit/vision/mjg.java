package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class mjg extends Lambda implements Function0<String> {
    final /* synthetic */ int $slot;
    final /* synthetic */ int $triggerMediaId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mjg(int i, int i2) {
        super(0);
        this.$slot = i;
        this.$triggerMediaId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyCameraPhotoLoadingCompletedIfNeed] slot = " + this.$slot + ", triggerMediaId = " + this.$triggerMediaId;
    }
}
