package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TintTextViewElement.kt */
/* loaded from: classes8.dex */
public final class vhm extends Lambda implements Function0<Integer> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $lightColorRes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vhm(Context context, int i) {
        super(0);
        this.$context = context;
        this.$lightColorRes = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.$context.getColor(this.$lightColorRes));
    }
}
