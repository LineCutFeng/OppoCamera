package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseAlertDialog.kt */
/* loaded from: classes9.dex */
public final class on1 extends Lambda implements Function0<Context> {
    final /* synthetic */ pn1<tm1<?>> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public on1(pn1<tm1<?>> pn1) {
        super(0);
        this.this$0 = pn1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Context invoke() {
        return this.this$0.d().getContext();
    }
}
