package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class j9f extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $brightnessEnabled;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j9f(boolean z) {
        super(0);
        this.$brightnessEnabled = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[brightnessScaleListener] brightnessEnabled changed, brightnessEnabled=" + this.$brightnessEnabled + "brightnessEnabled=" + this.$brightnessEnabled;
    }
}
