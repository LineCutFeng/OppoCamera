package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneLayout.kt */
/* loaded from: classes5.dex */
public final class imk extends Lambda implements Function0<String> {
    final /* synthetic */ SidePaneState $newState;
    final /* synthetic */ SidePaneLayout this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public imk(SidePaneLayout sidePaneLayout, SidePaneState sidePaneState) {
        super(0);
        this.this$0 = sidePaneLayout;
        this.$newState = sidePaneState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateSidePaneOnConfigChanged:state:" + this.this$0.d + "->" + this.$newState;
    }
}
