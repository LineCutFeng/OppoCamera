package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class kl0 extends Lambda implements Function0<String> {
    final /* synthetic */ String $albumName;
    final /* synthetic */ Ref.IntRef $count;
    final /* synthetic */ long $queryTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kl0(long j, Ref.IntRef intRef, String str) {
        super(0);
        this.$queryTime = j;
        this.$count = intRef;
        this.$albumName = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("queryVirtualAlbumFromLocalMedia cost=");
        long j = this.$queryTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ",count=");
        sb.append(this.$count.element);
        sb.append(" ,album=");
        sb.append(this.$albumName);
        return sb.toString();
    }
}
