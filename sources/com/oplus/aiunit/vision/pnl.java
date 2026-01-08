package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncStateInfoCreator.kt */
/* loaded from: classes9.dex */
public final class pnl extends Lambda implements Function0<String> {
    final /* synthetic */ int $applyScene;
    final /* synthetic */ SyncStateInfo $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pnl(SyncStateInfo syncStateInfo, int i) {
        super(0);
        this.$this_apply = syncStateInfo;
        this.$applyScene = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createSyncStateInfo, text=" + this.$this_apply.f13551a + ' ' + this.$this_apply + " , scene is " + this.$applyScene;
    }
}
