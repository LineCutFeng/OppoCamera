package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OpenAbilityTrackHelper.kt */
@SourceDebugExtension({"SMAP\nOpenAbilityTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenAbilityTrackHelper.kt\ncom/oplus/gallery/business_lib/track/OpenAbilityTrackHelper$trackEvent$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,151:1\n215#2,2:152\n215#2,2:154\n*S KotlinDebug\n*F\n+ 1 OpenAbilityTrackHelper.kt\ncom/oplus/gallery/business_lib/track/OpenAbilityTrackHelper$trackEvent$1\n*L\n134#1:152,2\n137#1:154,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vce extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Map<String, String> $commonParam;
    final /* synthetic */ Map<String, String> $privateParam;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vce(Map<String, String> map, Map<String, String> map2) {
        super(1);
        this.$commonParam = map;
        this.$privateParam = map2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        for (Map.Entry<String, String> entry : this.$commonParam.entrySet()) {
            singleTrack.putProperty(entry.getKey(), entry.getValue());
        }
        Map<String, String> map = this.$privateParam;
        if (map != null) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                singleTrack.putProperty(entry2.getKey(), entry2.getValue());
            }
        }
        singleTrack.save();
    }
}
