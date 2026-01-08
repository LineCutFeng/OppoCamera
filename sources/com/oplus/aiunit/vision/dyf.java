package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class dyf extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $isResSupportOlive;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dyf(Boolean bool) {
        super(0);
        this.$isResSupportOlive = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<onLaunchLnsResultSucceed> supportOlive=" + this.$isResSupportOlive;
    }
}
