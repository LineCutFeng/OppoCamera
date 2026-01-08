package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyTrackHelper.kt */
/* loaded from: classes9.dex */
public final class t2i extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $functionType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t2i(String str) {
        super(1);
        this.$functionType = str;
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
        singleTrack.putProperty("type", this.$functionType);
        singleTrack.save();
    }
}
