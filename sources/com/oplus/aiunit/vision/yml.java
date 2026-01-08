package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncLinkTrackEntity.kt */
/* loaded from: classes9.dex */
public final class yml extends Lambda implements Function0<String> {
    final /* synthetic */ String $stageKey;
    final /* synthetic */ int $trackResultCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yml(String str, int i) {
        super(0);
        this.$stageKey = str;
        this.$trackResultCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("saveStageResult, stage=");
        Lazy lazy = sml.f9996a;
        sb.append(sml.a(this.$stageKey));
        sb.append(", result=");
        sb.append(this.$trackResultCode);
        return sb.toString();
    }
}
