package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.sidepane.ForegroundViewsVisibilityAdjuster;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ISidePaneWithViewStateAdjust.kt */
/* loaded from: classes8.dex */
public final class u48 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ ForegroundViewsVisibilityAdjuster this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u48(ForegroundViewsVisibilityAdjuster foregroundViewsVisibilityAdjuster) {
        super(0);
        this.this$0 = foregroundViewsVisibilityAdjuster;
    }

    public static final void invoke$lambda$0(ForegroundViewsVisibilityAdjuster foregroundViewsVisibilityAdjuster) {
        Intrinsics.checkNotNullParameter(foregroundViewsVisibilityAdjuster, "this$0");
        foregroundViewsVisibilityAdjuster.b();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Runnable invoke() {
        return new tji(this.this$0, 1);
    }
}
