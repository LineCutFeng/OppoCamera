package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EnhanceBusiness.kt */
/* loaded from: classes10.dex */
public final class d97 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isShouldShow;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d97(boolean z) {
        super(0);
        this.$isShouldShow = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[showGuideDialogIfNeed] isShouldShow=" + this.$isShouldShow;
    }
}
