package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class atf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public atf(boolean z) {
        super(0);
        this.$it = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "observer lensEnabledObserver:" + this.$it;
    }
}
