package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class ttm extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSupportParametric;
    final /* synthetic */ ftm $uiBean;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ttm(boolean z, ftm ftm) {
        super(0);
        this.$isSupportParametric = z;
        this.$uiBean = ftm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyInitData] isSupportParametric: " + this.$isSupportParametric + ", uiBean: " + this.$uiBean;
    }
}
