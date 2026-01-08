package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTrackHelper.kt */
/* loaded from: classes11.dex */
public final class khk extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $enterId;
    final /* synthetic */ boolean $isBlank;
    final /* synthetic */ long $pageStayTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public khk(String str, boolean z, long j) {
        super(1);
        this.$enterId = str;
        this.$isBlank = z;
        this.$pageStayTime = j;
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
        singleTrack.putProperty("page_id", "albums_page");
        singleTrack.putProperty("enter_id", this.$enterId);
        singleTrack.putProperty("is_blank", Boolean.valueOf(this.$isBlank));
        singleTrack.putProperty("page_stay_time", Long.valueOf(this.$pageStayTime));
    }
}
