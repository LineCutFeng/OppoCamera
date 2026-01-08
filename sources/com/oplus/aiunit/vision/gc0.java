package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheDataUpdater.kt */
/* loaded from: classes9.dex */
public final class gc0 extends Lambda implements Function0<String> {
    final /* synthetic */ List<cge> $outPositionAlbums;
    final /* synthetic */ long $queryTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gc0(List<cge> list, long j) {
        super(0);
        this.$outPositionAlbums = list;
        this.$queryTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("queryExistedPositionAlbum:count=");
        nd5.a(this.$outPositionAlbums, sb, ",cost=");
        long j = this.$queryTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
