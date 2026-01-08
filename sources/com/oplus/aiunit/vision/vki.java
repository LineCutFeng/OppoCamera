package com.oplus.aiunit.vision;

import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleHeadViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class vki extends Lambda implements Function0<Unit> {
    final /* synthetic */ COUIDefaultTopTips $tipView;
    final /* synthetic */ tki this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vki(tki tki, COUIDefaultTopTips cOUIDefaultTopTips) {
        super(0);
        this.this$0 = tki;
        this.$tipView = cOUIDefaultTopTips;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.a(this.$tipView);
    }
}
