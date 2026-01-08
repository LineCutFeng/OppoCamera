package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneLayout.kt */
/* loaded from: classes5.dex */
public final class hmk extends Lambda implements Function0<String> {
    final /* synthetic */ SidePaneLayout this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hmk(SidePaneLayout sidePaneLayout) {
        super(0);
        this.this$0 = sidePaneLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onPanelAnimEnd:state=" + this.this$0.d + "->" + this.this$0.h + ",isAnimating=" + this.this$0.e + ",isIntercept=" + this.this$0.g;
    }
}
