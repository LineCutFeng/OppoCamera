package com.oplus.aiunit.vision;

import com.oplus.gallery.explorepage.ExplorerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerViewModel.kt */
/* loaded from: classes8.dex */
public final class vg7 extends Lambda implements Function1<ax1, Unit> {
    final /* synthetic */ ExplorerViewModel $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vg7(ExplorerViewModel explorerViewModel) {
        super(1);
        this.$this_run = explorerViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ax1 ax1) {
        invoke(ax1);
        return Unit.INSTANCE;
    }

    public final void invoke(ax1 ax1) {
        Intrinsics.checkNotNullParameter(ax1, "it");
        this.$this_run.f.a(-1, ax1);
    }
}
