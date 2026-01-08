package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class jf4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $assetSlot;
    final /* synthetic */ int $layoutSlot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jf4(int i, int i2) {
        super(0);
        this.$layoutSlot = i;
        this.$assetSlot = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "popoutForLivePhoto: layoutSlot = " + this.$layoutSlot + " , assetSlot = " + this.$assetSlot;
    }
}
