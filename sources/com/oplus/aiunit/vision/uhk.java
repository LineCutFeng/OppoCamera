package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumTrackHelper.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTrackHelper.kt\ncom/oplus/sharealbum/track/SharedAlbumTrackHelper$trackSharedTimelineTopTips$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,250:1\n215#2,2:251\n*S KotlinDebug\n*F\n+ 1 SharedAlbumTrackHelper.kt\ncom/oplus/sharealbum/track/SharedAlbumTrackHelper$trackSharedTimelineTopTips$1\n*L\n236#1:251,2\n*E\n"})
/* loaded from: classes11.dex */
public final class uhk extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $albumId;
    final /* synthetic */ int $albumType;
    final /* synthetic */ Map<String, Object> $trackMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uhk(String str, int i, Map<String, ? extends Object> map) {
        super(1);
        this.$albumId = str;
        this.$albumType = i;
        this.$trackMap = map;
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
        singleTrack.putProperty("album_id", this.$albumId);
        singleTrack.putProperty("album_type", this.$albumType == 2 ? "family" : "others");
        for (Map.Entry<String, Object> entry : this.$trackMap.entrySet()) {
            singleTrack.putProperty(entry.getKey(), entry.getValue());
        }
    }
}
