package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class zk0 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<a> $allAlbumList;
    final /* synthetic */ List<a> $allNormalAlbums;
    final /* synthetic */ List<a> $finalAlbums;
    final /* synthetic */ int $insertCount;
    final /* synthetic */ Ref.LongRef $maxModifiedTime;
    final /* synthetic */ long $mediaTypeCost;
    final /* synthetic */ long $orderCost;
    final /* synthetic */ long $time;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.gallery.foundation.database.album.entry.a> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends com.oplus.gallery.foundation.database.album.entry.a> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zk0(int i, List<? extends a> list, ArrayList<a> arrayList, List<? extends a> list2, long j, long j2, long j3, Ref.LongRef longRef) {
        super(0);
        this.$insertCount = i;
        this.$finalAlbums = list;
        this.$allAlbumList = arrayList;
        this.$allNormalAlbums = list2;
        this.$orderCost = j;
        this.$time = j2;
        this.$mediaTypeCost = j3;
        this.$maxModifiedTime = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("migrateAlbumSetSync:end size=");
        sb.append(this.$insertCount);
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        nd5.a(this.$finalAlbums, sb, "=(");
        u4c.b(this.$allAlbumList, sb, "->");
        nd5.a(this.$allNormalAlbums, sb, "),orderCost=");
        sb.append(this.$orderCost);
        sb.append(",cost=");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, " mtCost=");
        sb.append(this.$mediaTypeCost);
        sb.append(" genTime=");
        sb.append(this.$maxModifiedTime.element);
        return sb.toString();
    }
}
