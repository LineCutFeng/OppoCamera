package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class el0 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<Integer, Pair<Integer, a>> $cacheAlbumMap;
    final /* synthetic */ Cursor $cursor;
    final /* synthetic */ HashSet<Integer> $duplicateAlbumIds;
    final /* synthetic */ List<a> $outAllAlbums;
    final /* synthetic */ List<a> $outBottomVirtualAlbums;
    final /* synthetic */ long $queryCostTime;
    final /* synthetic */ long $queryTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public el0(Cursor cursor, Map<Integer, Pair<Integer, a>> map, List<a> list, List<a> list2, HashSet<Integer> hashSet, long j, long j2) {
        super(0);
        this.$cursor = cursor;
        this.$cacheAlbumMap = map;
        this.$outAllAlbums = list;
        this.$outBottomVirtualAlbums = list2;
        this.$duplicateAlbumIds = hashSet;
        this.$queryCostTime = j;
        this.$queryTime = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("queryOrderedAllAlbumsFromAlbumTable:count=");
        sb.append(this.$cursor.getCount());
        sb.append(",all=");
        sb.append(this.$cacheAlbumMap.size());
        sb.append('=');
        sb.append(this.$outAllAlbums.size());
        sb.append('+');
        nd5.a(this.$outBottomVirtualAlbums, sb, ",duplicate=");
        sb.append(this.$duplicateAlbumIds.size());
        sb.append(",queryCost=");
        sb.append(this.$queryCostTime);
        sb.append(",totalCost=");
        long j = this.$queryTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
