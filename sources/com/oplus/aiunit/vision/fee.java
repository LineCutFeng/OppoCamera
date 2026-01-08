package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingSection.kt */
/* loaded from: classes10.dex */
public final class fee extends Lambda implements Function0<String> {
    final /* synthetic */ int $restoreChangeWithAnimator;
    final /* synthetic */ boolean $restoreEnable;
    final /* synthetic */ boolean $showRestore;
    final /* synthetic */ boolean $showUndoRedo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fee(boolean z, boolean z2, boolean z3, int i) {
        super(0);
        this.$showUndoRedo = z;
        this.$showRestore = z2;
        this.$restoreEnable = z3;
        this.$restoreChangeWithAnimator = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateOperatingBar] showUndoRedo: " + this.$showUndoRedo + ", restoreBtn: " + this.$showRestore + ", restoreEnable: " + this.$restoreEnable + ", restoreChangeWithAnimator: " + this.$restoreChangeWithAnimator;
    }
}
