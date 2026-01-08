package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumTrackHelper.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTrackHelper.kt\ncom/oplus/sharealbum/track/SharedAlbumTrackHelper$trackCreateAlbumBtnClick$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n1#2:251\n*E\n"})
/* loaded from: classes11.dex */
public final class lhk extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $pagerId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lhk(String str) {
        super(1);
        this.$pagerId = str;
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
        String str = this.$pagerId;
        if (str != null) {
            singleTrack.putProperty("page_id", str);
        }
        singleTrack.save();
    }
}
