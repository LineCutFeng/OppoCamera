package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CallCameraImpl.kt */
/* loaded from: classes9.dex */
public final class gw2 extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ List<Integer> $mediaIds;
    final /* synthetic */ int $photoStatus;
    final /* synthetic */ int $photoType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gw2(List<Integer> list, int i, int i2) {
        super(1);
        this.$mediaIds = list;
        this.$photoStatus = i;
        this.$photoType = i2;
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
        bundle.putIntArray("media_ids", CollectionsKt.toIntArray(this.$mediaIds));
        bundle.putInt("photo_state", this.$photoStatus);
        bundle.putInt("photo_type", this.$photoType);
    }
}
