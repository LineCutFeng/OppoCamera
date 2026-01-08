package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumsActionTrackHelper.kt */
/* loaded from: classes8.dex */
public final class kn0 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ CharSequence $albumName;
    final /* synthetic */ CharSequence $albumType;
    final /* synthetic */ CharSequence $currentPage;
    final /* synthetic */ CharSequence $path;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kn0(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
        super(1);
        this.$currentPage = charSequence;
        this.$path = charSequence2;
        this.$albumName = charSequence3;
        this.$albumType = charSequence4;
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
        singleTrack.putProperty("current_page", this.$currentPage);
        singleTrack.putProperty("path", this.$path);
        singleTrack.putProperty("album_name", this.$albumName);
        singleTrack.putProperty("album_type", this.$albumType);
        singleTrack.save();
    }
}
