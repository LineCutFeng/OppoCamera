package com.oplus.aiunit.vision;

import android.graphics.PointF;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoordinateMappingManager.kt */
/* loaded from: classes8.dex */
public final class my3 extends Lambda implements Function1<g38, Boolean> {
    final /* synthetic */ PointF $point;
    final /* synthetic */ ny3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public my3(ny3 ny3, PointF pointF) {
        super(1);
        this.this$0 = ny3;
        this.$point = pointF;
    }

    public final Boolean invoke(g38 g38) {
        Intrinsics.checkNotNullParameter(g38, "$this$withContentToLayout");
        ny3.V0(this.this$0, g38, this.$point);
        return Boolean.TRUE;
    }
}
