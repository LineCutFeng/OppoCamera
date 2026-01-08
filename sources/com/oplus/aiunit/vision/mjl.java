package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextSelectionLayout.kt */
/* loaded from: classes8.dex */
public final class mjl extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $textToolShowing;
    final /* synthetic */ SuperTextSelectionLayout this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mjl(boolean z, SuperTextSelectionLayout superTextSelectionLayout) {
        super(0);
        this.$textToolShowing = z;
        this.this$0 = superTextSelectionLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processShowTextToolConditionsBeforeDown textToolShowing=" + this.$textToolShowing + " eventConsumed=" + this.this$0.r;
    }
}
