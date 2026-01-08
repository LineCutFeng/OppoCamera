package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.AnimatedReplacementView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AnimatedReplacementView.kt */
/* loaded from: classes8.dex */
public final class fx0 extends Lambda implements Function0<String> {
    final /* synthetic */ AnimatedReplacementView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fx0(AnimatedReplacementView animatedReplacementView) {
        super(0);
        this.this$0 = animatedReplacementView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addViewStrictCount] oldestIndex is out of bound: " + this.this$0.getOldestIndex() + ", childCount: " + this.this$0.getChildCount();
    }
}
