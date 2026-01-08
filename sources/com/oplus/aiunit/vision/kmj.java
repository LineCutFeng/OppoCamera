package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchTrackHelper.kt */
/* loaded from: classes9.dex */
public final class kmj extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $isSencond;
    final /* synthetic */ String $localCallPackage;
    final /* synthetic */ String $result;
    final /* synthetic */ String $word;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kmj(String str, String str2, boolean z, String str3) {
        super(1);
        this.$word = str;
        this.$result = str2;
        this.$isSencond = z;
        this.$localCallPackage = str3;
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
        singleTrack.putProperty("word", this.$word);
        singleTrack.putProperty("result", this.$result);
        if (this.$isSencond) {
            singleTrack.putProperty("search_time", "second");
        }
        singleTrack.putProperty("search_category", "search_btn");
        singleTrack.putProperty("call_package", this.$localCallPackage);
        singleTrack.putProperty("is_final_search_word", Boolean.TRUE);
        singleTrack.putProperty("word_type", 1);
        singleTrack.save();
    }
}
