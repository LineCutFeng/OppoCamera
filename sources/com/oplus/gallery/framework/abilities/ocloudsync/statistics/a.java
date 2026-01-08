package com.oplus.gallery.framework.abilities.ocloudsync.statistics;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncTrackHelper.kt */
@SourceDebugExtension({"SMAP\nCloudSyncTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncTrackHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/CloudSyncTrackHelper$traceSyncAlbumDirConflictError$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1527:1\n1#2:1528\n1855#3,2:1529\n*S KotlinDebug\n*F\n+ 1 CloudSyncTrackHelper.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/CloudSyncTrackHelper$traceSyncAlbumDirConflictError$1\n*L\n472#1:1529,2\n*E\n"})
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ List<CloudSyncTrackHelper.e> $reportEntryList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(List<CloudSyncTrackHelper.e> list) {
        super(1);
        this.$reportEntryList = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "it");
        List<CloudSyncTrackHelper.e> list = this.$reportEntryList;
        StringBuilder sb = new StringBuilder();
        for (CloudSyncTrackHelper.e eVar : list) {
            sb.append(eVar.toString());
        }
        Unit unit = Unit.INSTANCE;
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        singleTrack.putProperty("correct_info", sb2);
        singleTrack.save();
    }
}
