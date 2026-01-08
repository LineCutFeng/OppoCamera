package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StickerTrackHelper.kt */
/* loaded from: classes10.dex */
public final class ebl extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ int $count;
    final /* synthetic */ int $deleteCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ebl(int i, int i2) {
        super(1);
        this.$count = i;
        this.$deleteCount = i2;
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
        singleTrack.putProperty("sticker_count", Integer.valueOf(this.$count));
        ln0.a(this.$deleteCount, singleTrack, "delete_count");
    }
}
