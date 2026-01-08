package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CallCameraImpl.kt */
/* loaded from: classes9.dex */
public final class hw2 extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ int $mediaCount;
    final /* synthetic */ int $mediaId;
    final /* synthetic */ String $renderingStatusStr;
    final /* synthetic */ long $timeStamp;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hw2(int i, String str, long j, int i2) {
        super(1);
        this.$mediaId = i;
        this.$renderingStatusStr = str;
        this.$timeStamp = j;
        this.$mediaCount = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "$this$callCameraInfoProvider");
        bundle.putInt("mediaId", this.$mediaId);
        bundle.putString("renderingStatus", this.$renderingStatusStr);
        bundle.putLong("galleryTimestamp", this.$timeStamp);
        bundle.putString("galleryMediaCount", String.valueOf(this.$mediaCount));
    }
}
