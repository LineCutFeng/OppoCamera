package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIUnitFeatureConfigHelper.kt */
/* loaded from: classes8.dex */
public final class nh extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nh(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        mh.a(this.$context);
    }
}
