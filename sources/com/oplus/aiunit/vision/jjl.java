package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextSelectionLayout.kt */
/* loaded from: classes8.dex */
public final class jjl extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $touchOnText;
    final /* synthetic */ SuperTextSelectionLayout this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jjl(SuperTextSelectionLayout superTextSelectionLayout, boolean z) {
        super(0);
        this.this$0 = superTextSelectionLayout;
        this.$touchOnText = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processDoubleTap isSelectedText=" + this.this$0.b() + " event.touchOnText()=" + this.$touchOnText;
    }
}
