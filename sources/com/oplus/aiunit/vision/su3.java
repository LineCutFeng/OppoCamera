package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncTrackHelper.kt */
/* loaded from: classes9.dex */
public final class su3 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $result;
    final /* synthetic */ String $traceId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public su3(String str, String str2) {
        super(1);
        this.$traceId = str;
        this.$result = str2;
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
        singleTrack.putProperty("trace_id", this.$traceId);
        singleTrack.putProperty("media_and_album_details", this.$result);
        singleTrack.save();
    }
}
