package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageInputArgumentViewModel.kt */
/* loaded from: classes8.dex */
public final class xa4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $slot;
    final /* synthetic */ CollageInputArgumentViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xa4(int i, CollageInputArgumentViewModel collageInputArgumentViewModel) {
        super(0);
        this.$slot = i;
        this.this$0 = collageInputArgumentViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[notifyReplaceAssets] wrong slot, slot=");
        sb.append(this.$slot);
        sb.append(", userAssetPathSize=");
        return dic.a(this.this$0.c.getValue(), sb);
    }
}
