package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class li4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $assetSlot;
    final /* synthetic */ boolean $isEnablePopout;
    final /* synthetic */ CollageViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public li4(CollageViewModel collageViewModel, int i, boolean z) {
        super(0);
        this.this$0 = collageViewModel;
        this.$assetSlot = i;
        this.$isEnablePopout = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.V(this.$assetSlot, this.$isEnablePopout);
        this.this$0.U();
    }
}
