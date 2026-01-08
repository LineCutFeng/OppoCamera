package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncLinkTrackEntity.kt */
/* loaded from: classes9.dex */
public final class xml extends Lambda implements Function0<String> {
    final /* synthetic */ long $lastSize;
    final /* synthetic */ long $size;
    final /* synthetic */ String $stage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xml(String str, long j, long j2) {
        super(0);
        this.$stage = str;
        this.$size = j;
        this.$lastSize = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("saveFileSizeForStage, stage=");
        Lazy lazy = sml.f9996a;
        sb.append(sml.a(this.$stage));
        sb.append(", size=");
        sb.append(this.$size);
        sb.append(", allSize=");
        sb.append(this.$lastSize + this.$size);
        return sb.toString();
    }
}
