package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import com.oplus.gallery.foundation.database.album.entry.b;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class am0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $delCount;
    final /* synthetic */ List<b> $deleteBuckets;
    final /* synthetic */ List<a> $deleteNormalAlbums;
    final /* synthetic */ int $insertACount;
    final /* synthetic */ List<a> $insertAlbums;
    final /* synthetic */ int $insertBCount;
    final /* synthetic */ List<b> $insertBuckets;
    final /* synthetic */ long $startTime;
    final /* synthetic */ int $updateACount;
    final /* synthetic */ List<a> $updateAlbums;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public am0(long j, int i, int i2, int i3, int i4, List<a> list, List<b> list2, List<a> list3, List<a> list4, List<b> list5) {
        super(0);
        this.$startTime = j;
        this.$delCount = i;
        this.$updateACount = i2;
        this.$insertACount = i3;
        this.$insertBCount = i4;
        this.$deleteNormalAlbums = list;
        this.$deleteBuckets = list2;
        this.$updateAlbums = list3;
        this.$insertAlbums = list4;
        this.$insertBuckets = list5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateToTable: full sync end cost=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ",Count[d=");
        sb.append(this.$delCount);
        sb.append(",uA=");
        sb.append(this.$updateACount);
        sb.append(",iA=");
        sb.append(this.$insertACount);
        sb.append(",iB=");
        sb.append(this.$insertBCount);
        sb.append("],entry[dA=");
        nd5.a(this.$deleteNormalAlbums, sb, ",dB=");
        nd5.a(this.$deleteBuckets, sb, ",uA=");
        nd5.a(this.$updateAlbums, sb, ",iA=");
        nd5.a(this.$insertAlbums, sb, ",iB=");
        sb.append(this.$insertBuckets.size());
        sb.append(']');
        return sb.toString();
    }
}
