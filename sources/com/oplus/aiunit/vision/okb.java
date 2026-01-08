package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LaunchExitPopupTrackHelper.kt */
@SourceDebugExtension({"SMAP\nLaunchExitPopupTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchExitPopupTrackHelper.kt\ncom/oplus/gallery/foundation/tracing/helper/LaunchExitPopupTrackHelper$trackSendAlbumNavigationClick$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n215#2,2:367\n1#3:369\n*S KotlinDebug\n*F\n+ 1 LaunchExitPopupTrackHelper.kt\ncom/oplus/gallery/foundation/tracing/helper/LaunchExitPopupTrackHelper$trackSendAlbumNavigationClick$1\n*L\n113#1:367,2\n*E\n"})
/* loaded from: classes9.dex */
public final class okb extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Function0<Map<String, String>> $extraMap;
    final /* synthetic */ String $itemId;
    final /* synthetic */ String $pageInfo;
    final /* synthetic */ int $picCount;
    final /* synthetic */ String $soloopToastType;
    final /* synthetic */ int $videoCount;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function0<? extends java.util.Map<java.lang.String, java.lang.String>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public okb(String str, String str2, int i, int i2, Function0<? extends Map<String, String>> function0, String str3) {
        super(1);
        this.$itemId = str;
        this.$pageInfo = str2;
        this.$picCount = i;
        this.$videoCount = i2;
        this.$extraMap = function0;
        this.$soloopToastType = str3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Map<String, String> invoke;
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        singleTrack.putProperty("item_id", this.$itemId);
        singleTrack.putProperty("current_page", this.$pageInfo);
        singleTrack.putProperty("pic_cnt", String.valueOf(this.$picCount));
        singleTrack.putProperty("video_cnt", String.valueOf(this.$videoCount));
        Function0<Map<String, String>> function0 = this.$extraMap;
        if (!(function0 == null || (invoke = function0.invoke()) == null)) {
            for (Map.Entry<String, String> entry : invoke.entrySet()) {
                singleTrack.putProperty(entry.getKey(), entry.getValue());
            }
        }
        String str = this.$soloopToastType;
        if (str != null) {
            singleTrack.putProperty("toast", str);
        }
        singleTrack.save();
    }
}
