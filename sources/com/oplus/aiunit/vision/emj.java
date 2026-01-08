package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchTrackHelper.kt */
/* loaded from: classes9.dex */
public final class emj extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $isShowAll;
    final /* synthetic */ String $localCallPackage;
    final /* synthetic */ String $path;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public emj(String str, boolean z, String str2) {
        super(1);
        this.$path = str;
        this.$isShowAll = z;
        this.$localCallPackage = str2;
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
        singleTrack.putProperty("info", this.$path);
        singleTrack.putProperty("search_click", this.$isShowAll ? "recent_all" : "recent");
        singleTrack.putProperty("call_package", this.$localCallPackage);
        singleTrack.save();
    }
}
