package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareTrackHelper.kt */
/* loaded from: classes8.dex */
public final class a9k extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $mediaCnt;
    final /* synthetic */ String $resCnt;
    final /* synthetic */ String $shareTo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a9k(String str, String str2, String str3) {
        super(1);
        this.$resCnt = str;
        this.$mediaCnt = str2;
        this.$shareTo = str3;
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
        singleTrack.putProperty("res_cnt", this.$resCnt);
        singleTrack.putProperty("media_cnt", this.$mediaCnt);
        singleTrack.putProperty(TypedValues.TransitionType.S_TO, this.$shareTo);
        singleTrack.save();
    }
}
