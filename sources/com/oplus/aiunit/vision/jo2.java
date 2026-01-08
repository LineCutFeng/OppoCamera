package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ho2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotIndicatorAdapter.kt */
/* loaded from: classes8.dex */
public final class jo2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ ho2.a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jo2(ho2.a aVar, boolean z) {
        super(0);
        this.this$0 = aVar;
        this.$isSelected = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.h.setSelected(this.$isSelected);
        ho2.a aVar = this.this$0;
        aVar.g.removeAnimatorListener(aVar.e);
    }
}
