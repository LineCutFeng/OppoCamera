package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProgressManager.kt */
/* loaded from: classes8.dex */
public final class w6i extends Lambda implements Function0<ozk> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w6i(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ozk invoke() {
        return new ozk(this.$context);
    }
}
