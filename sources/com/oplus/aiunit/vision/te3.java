package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudConfigUtils.kt */
/* loaded from: classes9.dex */
public final class te3 extends Lambda implements Function0<String> {
    final /* synthetic */ int $availableAmount;
    final /* synthetic */ boolean $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public te3(boolean z, int i) {
        super(0);
        this.$result = z;
        this.$availableAmount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isCloudSpaceSizeNotEnough, result=" + this.$result + ", availableAmount=" + this.$availableAmount;
    }
}
