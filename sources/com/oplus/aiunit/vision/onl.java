package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncStateInfo.kt */
/* loaded from: classes8.dex */
public final class onl extends Lambda implements Function0<String> {
    final /* synthetic */ SyncStateInfo $syncStateInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public onl(SyncStateInfo syncStateInfo) {
        super(0);
        this.$syncStateInfo = syncStateInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getIconDrawable: : " + this.$syncStateInfo;
    }
}
