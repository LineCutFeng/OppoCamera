package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncStateInfo.kt */
/* loaded from: classes8.dex */
public final class nnl extends Lambda implements Function0<String> {
    final /* synthetic */ SyncStateInfo $syncStateInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nnl(SyncStateInfo syncStateInfo) {
        super(0);
        this.$syncStateInfo = syncStateInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getIconDrawable, invalid iconDrawableResId, syncStateInfo: " + this.$syncStateInfo;
    }
}
