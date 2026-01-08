package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTrackHelper.kt */
/* loaded from: classes11.dex */
public final class qhk extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $albumId;
    final /* synthetic */ int $albumType;
    final /* synthetic */ String $button;
    final /* synthetic */ int $photoCount;
    final /* synthetic */ int $videoCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qhk(String str, int i, String str2, int i2, int i3) {
        super(1);
        this.$albumId = str;
        this.$albumType = i;
        this.$button = str2;
        this.$photoCount = i2;
        this.$videoCount = i3;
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
        singleTrack.putProperty("button", this.$button);
        singleTrack.putProperty("photo_count", Integer.valueOf(this.$photoCount));
        singleTrack.putProperty("video_count", Integer.valueOf(this.$videoCount));
    }
}
