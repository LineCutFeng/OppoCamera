package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchTrackHelper.kt */
/* loaded from: classes9.dex */
public final class gmj extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $localCallPackage;
    final /* synthetic */ String $record;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gmj(String str, String str2) {
        super(1);
        this.$record = str;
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
        singleTrack.putProperty("info", this.$record);
        singleTrack.putProperty("is_final_search_word", Boolean.TRUE);
        singleTrack.putProperty("word_type", 2);
        singleTrack.putProperty("search_category", "record");
        singleTrack.putProperty("call_package", this.$localCallPackage);
        singleTrack.save();
    }
}
