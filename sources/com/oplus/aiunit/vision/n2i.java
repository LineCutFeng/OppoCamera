package com.oplus.aiunit.vision;

import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyStatementContentFragment.kt */
/* loaded from: classes8.dex */
public final class n2i extends Lambda implements Function0<String> {
    final /* synthetic */ int $confirmLineCount;
    final /* synthetic */ int $exitLineCount;
    final /* synthetic */ TextView $higherView;
    final /* synthetic */ TextView $lowerView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n2i(int i, int i2, TextView textView, TextView textView2) {
        super(0);
        this.$confirmLineCount = i;
        this.$exitLineCount = i2;
        this.$higherView = textView;
        this.$lowerView = textView2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "measureHeight confirmLineCount:" + this.$confirmLineCount + " exitLineCount:" + this.$exitLineCount + " higherView:" + this.$higherView + "  lowerView:" + this.$lowerView + " higherView.height:" + this.$higherView.getHeight() + " lowerView.height:" + this.$lowerView.getHeight();
    }
}
