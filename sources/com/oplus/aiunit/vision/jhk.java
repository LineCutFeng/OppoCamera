package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTrackHelper.kt */
/* loaded from: classes11.dex */
public final class jhk extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Integer $accountCount;
    final /* synthetic */ String $button;
    final /* synthetic */ String $operResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jhk(String str, Integer num, String str2) {
        super(1);
        this.$button = str;
        this.$accountCount = num;
        this.$operResult = str2;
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
        singleTrack.putProperty("button", this.$button);
        singleTrack.putProperty("account_count", this.$accountCount);
        singleTrack.putProperty("oper_result", this.$operResult);
    }
}
