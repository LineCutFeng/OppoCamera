package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageFloatActionBarViewModel.kt */
/* loaded from: classes8.dex */
public final class ka4 extends Lambda implements Function0<String> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ka4(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[replaceAsset] fm is null no need replaceAsset, context = " + this.$context;
    }
}
