package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchTrackHelper.kt */
/* loaded from: classes9.dex */
public final class smj extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $hasResult;
    final /* synthetic */ String $keyWord;
    final /* synthetic */ String $localCallPackage;
    final /* synthetic */ String $resultSet;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public smj(String str, String str2, String str3, String str4) {
        super(1);
        this.$keyWord = str;
        this.$hasResult = str2;
        this.$resultSet = str3;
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
        singleTrack.putProperty("search_word", this.$keyWord);
        singleTrack.putProperty("result", this.$hasResult);
        singleTrack.putProperty("result_set", this.$resultSet);
        singleTrack.putProperty("call_package", this.$localCallPackage);
        singleTrack.save();
    }
}
