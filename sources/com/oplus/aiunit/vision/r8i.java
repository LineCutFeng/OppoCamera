package com.oplus.aiunit.vision;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PullDownParentBehavior.kt */
/* loaded from: classes8.dex */
public final class r8i extends Lambda implements Function0<String> {
    final /* synthetic */ CoordinatorLayout $coordinatorLayout;
    final /* synthetic */ float $distance;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r8i(float f, CoordinatorLayout coordinatorLayout) {
        super(0);
        this.$distance = f;
        this.$coordinatorLayout = coordinatorLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dispatchPullDown] distance=" + this.$distance + ", view=" + this.$coordinatorLayout;
    }
}
