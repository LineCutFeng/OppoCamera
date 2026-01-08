package com.oplus.aiunit.vision;

import com.coui.appcompat.cardview.COUICardView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class p12 extends Lambda implements Function0<String> {
    final /* synthetic */ COUICardView $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p12(COUICardView cOUICardView) {
        super(0);
        this.$this_apply = cOUICardView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "width: " + this.$this_apply.getWidth() + " height: " + this.$this_apply.getHeight();
    }
}
