package com.oplus.aiunit.vision;

import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SafeBoxAlertDialog.kt */
/* loaded from: classes8.dex */
public final class g9j extends Lambda implements Function0<Unit> {
    final /* synthetic */ TextView $it;
    final /* synthetic */ z8j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g9j(TextView textView, z8j z8j) {
        super(0);
        this.$it = textView;
        this.this$0 = z8j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$it.setText(this.this$0.m());
        z8j z8j = this.this$0;
        TextView textView = this.$it;
        z8j.getClass();
        z8j.l(textView, 0.0f, 1.0f, null).start();
    }
}
