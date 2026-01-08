package com.oplus.aiunit.vision;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PullDownParentBehavior.kt */
/* loaded from: classes8.dex */
public final class q8i extends Lambda implements Function0<String> {
    final /* synthetic */ CoordinatorLayout $coordinatorLayout;
    final /* synthetic */ boolean $shouldHide;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q8i(boolean z, CoordinatorLayout coordinatorLayout) {
        super(0);
        this.$shouldHide = z;
        this.$coordinatorLayout = coordinatorLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[disPatchFlyingPullDown] shouldHide=" + this.$shouldHide + ", view=" + this.$coordinatorLayout;
    }
}
