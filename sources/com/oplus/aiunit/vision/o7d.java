package com.oplus.aiunit.vision;

import android.graphics.PointF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicVM.kt */
/* loaded from: classes10.dex */
public final class o7d extends Lambda implements Function0<String> {
    final /* synthetic */ PointF $beginPosition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o7d(PointF pointF) {
        super(0);
        this.$beginPosition = pointF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onManualDrawPositionEventRequested: beginPosition = " + this.$beginPosition;
    }
}
