package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncLinkTrackEntity.kt */
/* loaded from: classes9.dex */
public final class vml extends Lambda implements Function0<String> {
    final /* synthetic */ int $count;
    final /* synthetic */ int $lastCount;
    final /* synthetic */ String $stage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vml(String str, int i, int i2) {
        super(0);
        this.$stage = str;
        this.$count = i;
        this.$lastCount = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("saveAbandonThumbnailCount, stage=");
        Lazy lazy = sml.f9996a;
        sb.append(sml.a(this.$stage));
        sb.append(", count=");
        sb.append(this.$count);
        sb.append(", allCount=");
        sb.append(this.$lastCount + this.$count);
        return sb.toString();
    }
}
