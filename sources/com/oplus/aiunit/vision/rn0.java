package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumsActionTrackHelper.kt */
/* loaded from: classes8.dex */
public final class rn0 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $addType;
    final /* synthetic */ String $cnt;
    final /* synthetic */ String $selfName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rn0(String str, String str2, String str3) {
        super(1);
        this.$cnt = str;
        this.$addType = str2;
        this.$selfName = str3;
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
        singleTrack.putProperty("cnt", this.$cnt);
        singleTrack.putProperty("add_type", this.$addType);
        singleTrack.putProperty("self_name", this.$selfName);
        singleTrack.save();
    }
}
