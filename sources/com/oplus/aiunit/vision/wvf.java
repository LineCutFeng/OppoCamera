package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class wvf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isEnabled;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wvf(boolean z) {
        super(0);
        this.$isEnabled = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isSupportBrightenUniformity: " + this.$isEnabled;
    }
}
