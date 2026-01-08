package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsStreamingContext;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveTackHelper.kt */
/* loaded from: classes10.dex */
public final class o3e extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ long $duration;
    final /* synthetic */ int $fps;
    final /* synthetic */ int $height;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ String $type;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o3e(qlc qlc, int i, int i2, int i3, long j, String str) {
        super(1);
        this.$mediaItem = qlc;
        this.$width = i;
        this.$height = i2;
        this.$fps = i3;
        this.$duration = j;
        this.$type = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x0015: IGET  (r1v1 int A[REMOVE]) = (r2v0 'this' com.oplus.aiunit.vision.o3e A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.o3e.$width int), ('*' char), (wrap: int : 0x001f: IGET  (r1v3 int A[REMOVE]) = (r2v0 'this' com.oplus.aiunit.vision.o3e A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.o3e.$height int)] */
    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        singleTrack.putProperty("path", this.$mediaItem.w());
        StringBuilder sb = new StringBuilder();
        sb.append(this.$width);
        sb.append('*');
        sb.append(this.$height);
        singleTrack.putProperty("wh", sb.toString());
        singleTrack.putProperty(NvsStreamingContext.COMPILE_FPS, Integer.valueOf(this.$fps));
        singleTrack.putProperty("duration", Long.valueOf(this.$duration));
        singleTrack.putProperty("type", this.$type);
        singleTrack.save();
    }
}
