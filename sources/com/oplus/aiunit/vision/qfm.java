package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimelineTrackHelper.kt */
@SourceDebugExtension({"SMAP\nTimelineTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineTrackHelper.kt\ncom/oplus/gallery/business_lib/helper/TimelineTrackHelper$trackSendConfigClick$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
/* loaded from: classes8.dex */
public final class qfm extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $configClickStr;
    final /* synthetic */ String $configContent;
    final /* synthetic */ Boolean $isFromCloud;
    final /* synthetic */ Boolean $isLogin;
    final /* synthetic */ String $trackId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qfm(String str, Boolean bool, Boolean bool2, String str2, String str3) {
        super(1);
        this.$configClickStr = str;
        this.$isLogin = bool;
        this.$isFromCloud = bool2;
        this.$configContent = str2;
        this.$trackId = str3;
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
        String str = this.$configClickStr;
        if (str != null) {
            singleTrack.putProperty("copywriting_click_content", str);
        }
        Boolean bool = this.$isLogin;
        if (bool != null) {
            singleTrack.putProperty("is_login", Boolean.valueOf(bool.booleanValue()));
        }
        Boolean bool2 = this.$isFromCloud;
        if (bool2 != null) {
            singleTrack.putProperty("is_from_cloud", Boolean.valueOf(bool2.booleanValue()));
        }
        String str2 = this.$configContent;
        if (str2 != null) {
            singleTrack.putProperty("copywriting_config_content", str2);
        }
        String str3 = this.$trackId;
        if (str3 != null) {
            singleTrack.putProperty("trackId", str3);
        }
        singleTrack.save();
    }
}
