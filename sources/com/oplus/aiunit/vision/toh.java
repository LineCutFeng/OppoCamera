package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentViewModel.kt */
/* loaded from: classes8.dex */
public final class toh extends Lambda implements Function0<String> {
    final /* synthetic */ int $curSlot;
    final /* synthetic */ float $offset;
    final /* synthetic */ int $position;
    final /* synthetic */ float $positionOffset;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public toh(int i, int i2, float f, float f2) {
        super(0);
        this.$position = i;
        this.$curSlot = i2;
        this.$positionOffset = f;
        this.$offset = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "scrollPage position=" + this.$position + " curSlot=" + this.$curSlot + " positionOffset=" + this.$positionOffset + " offset=" + this.$offset;
    }
}
