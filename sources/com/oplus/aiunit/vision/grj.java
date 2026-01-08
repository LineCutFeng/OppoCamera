package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectResolutionDialog.kt */
/* loaded from: classes11.dex */
public final class grj extends Lambda implements Function0<String> {
    final /* synthetic */ int $positionFrom;
    final /* synthetic */ int $positionTo;
    final /* synthetic */ float $progress;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public grj(int i, int i2, float f) {
        super(0);
        this.$positionFrom = i;
        this.$positionTo = i2;
        this.$progress = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSelectedSegmentChange] positionFrom: " + this.$positionFrom + ", positionTo: " + this.$positionTo + ", progress: " + this.$progress;
    }
}
