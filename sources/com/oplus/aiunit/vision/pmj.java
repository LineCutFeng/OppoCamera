package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchTrackHelper.kt */
/* loaded from: classes9.dex */
public final class pmj extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $jumpFrom;
    final /* synthetic */ String $localCallPackage;
    final /* synthetic */ String $query;
    final /* synthetic */ String $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pmj(String str, String str2, String str3, String str4) {
        super(1);
        this.$query = str;
        this.$result = str2;
        this.$jumpFrom = str3;
        this.$localCallPackage = str4;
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
        singleTrack.putProperty("word", this.$query);
        singleTrack.putProperty("result", this.$result);
        singleTrack.putProperty("is_final_search_word", Boolean.FALSE);
        singleTrack.putProperty("search_origin", this.$jumpFrom);
        singleTrack.putProperty("call_package", this.$localCallPackage);
        singleTrack.save();
    }
}
