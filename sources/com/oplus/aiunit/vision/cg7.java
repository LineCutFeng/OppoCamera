package com.oplus.aiunit.vision;

import com.oplus.gallery.explorepage.view.ExplorerCardLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerTabFragment.kt */
/* loaded from: classes8.dex */
public final class cg7 extends Lambda implements Function0<Integer> {
    final /* synthetic */ ExplorerCardLayout $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cg7(ExplorerCardLayout explorerCardLayout) {
        super(0);
        this.$this_apply = explorerCardLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.$this_apply.getSlSingleLine().getMaxCount());
    }
}
