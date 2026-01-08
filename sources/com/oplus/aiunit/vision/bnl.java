package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncLinkTrackManager.kt */
/* loaded from: classes9.dex */
public final class bnl extends Lambda implements Function0<String> {
    final /* synthetic */ String $entrance;
    final /* synthetic */ lnl $syncResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bnl(String str, lnl lnl) {
        super(0);
        this.$entrance = str;
        this.$syncResult = lnl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "trackFinish, entrance=" + this.$entrance + ", syncResult=" + this.$syncResult;
    }
}
