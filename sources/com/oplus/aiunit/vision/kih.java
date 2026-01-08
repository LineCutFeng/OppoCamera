package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class kih extends Lambda implements Function0<String> {
    final /* synthetic */ na4 $menuContext;
    final /* synthetic */ int $popoutLivePhotoAssetSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kih(int i, na4 na4) {
        super(0);
        this.$popoutLivePhotoAssetSize = i;
        this.$menuContext = na4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateItemState] popoutAssetSize(" + this.$popoutLivePhotoAssetSize + ") isMotionCollage:" + this.$menuContext.i + "isMotionPhoto:" + this.$menuContext.h + " popoutLivePhotoAssetSize：" + this.$popoutLivePhotoAssetSize;
    }
}
