package com.oplus.aiunit.vision;

import android.graphics.PointF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class srm extends Lambda implements Function0<PointF> {
    final /* synthetic */ float $x;
    final /* synthetic */ float $y;
    final /* synthetic */ orm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public srm(orm orm, float f, float f2) {
        super(0);
        this.this$0 = orm;
        this.$x = f;
        this.$y = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final PointF invoke() {
        return this.this$0.u.d(this.$x, this.$y);
    }
}
