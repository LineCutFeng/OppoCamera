package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FloatingWindowTrackHelper.kt */
/* loaded from: classes8.dex */
public final class s38 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $dragPage;
    final /* synthetic */ String $dragSource;
    final /* synthetic */ Integer $imgCnt;
    final /* synthetic */ String $shareResult;
    final /* synthetic */ Integer $videoCnt;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s38(Integer num, Integer num2, String str, String str2, String str3) {
        super(1);
        this.$imgCnt = num;
        this.$videoCnt = num2;
        this.$dragPage = str;
        this.$dragSource = str2;
        this.$shareResult = str3;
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
        singleTrack.putProperty("pic_cnt", this.$imgCnt);
        singleTrack.putProperty("video_cnt", this.$videoCnt);
        singleTrack.putProperty("drag_page", this.$dragPage);
        singleTrack.putProperty("drag_source", this.$dragSource);
        singleTrack.putProperty("share_result", this.$shareResult);
        singleTrack.save();
    }
}
