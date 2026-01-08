package com.oplus.aiunit.vision;

import android.graphics.PointF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class qf4 extends Lambda implements Function1<PointF, Unit> {
    final /* synthetic */ ku4 $coordinateMappingManager;
    final /* synthetic */ int $layoutSlot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qf4(ku4 ku4, int i) {
        super(1);
        this.$coordinateMappingManager = ku4;
        this.$layoutSlot = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PointF pointF) {
        invoke(pointF);
        return Unit.INSTANCE;
    }

    public final void invoke(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "point");
        this.$coordinateMappingManager.n(this.$layoutSlot, pointF);
    }
}
