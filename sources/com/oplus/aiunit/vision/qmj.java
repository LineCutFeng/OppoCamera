package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchTrackHelper.kt */
/* loaded from: classes9.dex */
public final class qmj extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $label;
    final /* synthetic */ int $labelType;
    final /* synthetic */ String $localCallPackage;
    final /* synthetic */ String $query;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qmj(String str, String str2, String str3, int i) {
        super(1);
        this.$query = str;
        this.$localCallPackage = str2;
        this.$label = str3;
        this.$labelType = i;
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
        singleTrack.putProperty("call_package", this.$localCallPackage);
        singleTrack.putProperty("clicked_label", this.$label);
        ln0.a(this.$labelType, singleTrack, "clicked_type");
    }
}
