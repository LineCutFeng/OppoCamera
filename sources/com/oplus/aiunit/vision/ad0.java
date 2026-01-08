package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheOperationTask.kt */
/* loaded from: classes9.dex */
public final class ad0 extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $bucketPaths;
    final /* synthetic */ Map<Integer, cge> $outRealAlbumMap;
    final /* synthetic */ long $queryTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ad0(long j, Map<Integer, cge> map, List<String> list) {
        super(0);
        this.$queryTime = j;
        this.$outRealAlbumMap = map;
        this.$bucketPaths = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("queryExistedAlbums:end cost=");
        long j = this.$queryTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ",ACount=");
        q62.b(this.$outRealAlbumMap, sb, ",BCount=");
        return dic.a(this.$bucketPaths, sb);
    }
}
