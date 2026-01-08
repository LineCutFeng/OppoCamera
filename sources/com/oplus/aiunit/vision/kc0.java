package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import com.oplus.gallery.foundation.database.album.entry.b;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AlbumCacheDataUpdater.kt */
/* loaded from: classes9.dex */
public final class kc0 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $changCount;
    final /* synthetic */ List<a> $deleteAlbums;
    final /* synthetic */ List<b> $deleteBuckets;
    final /* synthetic */ List<a> $insertAlbums;
    final /* synthetic */ List<b> $insertBuckets;
    final /* synthetic */ StringBuilder $sbLog;
    final /* synthetic */ List<a> $updateAlbums;
    final /* synthetic */ List<b> $updateBuckets;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kc0(StringBuilder sb, Ref.IntRef intRef, List<a> list, List<a> list2, List<a> list3, List<b> list4, List<b> list5, List<b> list6) {
        super(0);
        this.$sbLog = sb;
        this.$changCount = intRef;
        this.$insertAlbums = list;
        this.$updateAlbums = list2;
        this.$deleteAlbums = list3;
        this.$insertBuckets = list4;
        this.$updateBuckets = list5;
        this.$deleteBuckets = list6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = this.$sbLog;
        StringBuilder sb2 = new StringBuilder("Count[total=");
        sb2.append(this.$changCount.element);
        sb2.append(" iA=");
        nd5.a(this.$insertAlbums, sb2, ",uA=");
        nd5.a(this.$updateAlbums, sb2, ",dA=");
        nd5.a(this.$deleteAlbums, sb2, ",iB=");
        nd5.a(this.$insertBuckets, sb2, ",uB=");
        nd5.a(this.$updateBuckets, sb2, ",dB=");
        sb2.append(this.$deleteBuckets.size());
        sb2.append(']');
        sb.append(sb2.toString());
        return "updateToTable: " + ((Object) this.$sbLog);
    }
}
