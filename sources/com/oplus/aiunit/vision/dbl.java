package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StickerTrackHelper.kt */
/* loaded from: classes10.dex */
public final class dbl extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ String $mimeType;
    final /* synthetic */ long $resolution;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dbl(String str, String str2, long j) {
        super(1);
        this.$filePath = str;
        this.$mimeType = str2;
        this.$resolution = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "singleTrack");
        singleTrack.putProperty("img_tags", cjj.e(this.$filePath));
        singleTrack.putProperty("img_mime_type", this.$mimeType);
        singleTrack.putProperty("img_resolution", Long.valueOf(this.$resolution));
        singleTrack.save();
    }
}
