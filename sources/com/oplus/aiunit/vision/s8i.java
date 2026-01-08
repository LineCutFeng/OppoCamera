package com.oplus.aiunit.vision;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PullDownParentBehavior.kt */
/* loaded from: classes8.dex */
public final class s8i extends Lambda implements Function0<String> {
    final /* synthetic */ CoordinatorLayout $coordinatorLayout;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s8i(CoordinatorLayout coordinatorLayout) {
        super(0);
        this.$coordinatorLayout = coordinatorLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dispatchStartPullDown] view=" + this.$coordinatorLayout;
    }
}
