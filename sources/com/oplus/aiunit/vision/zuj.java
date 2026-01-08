package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionTrackHelper.kt */
/* loaded from: classes8.dex */
public final class zuj extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $packageName;
    final /* synthetic */ String $toastType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zuj(Activity activity, String str, String str2) {
        super(1);
        this.$activity = activity;
        this.$packageName = str;
        this.$toastType = str2;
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
        singleTrack.putProperty("name", voe.f(this.$activity, this.$packageName));
        singleTrack.putProperty("toast_type", this.$toastType);
        singleTrack.save();
    }
}
