package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.COUIRecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class ggd extends Lambda implements Function0<String> {
    final /* synthetic */ xfd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ggd(xfd xfd) {
        super(0);
        this.this$0 = xfd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("removeAllItemDecorations, itemDecorationCount = ");
        COUIRecyclerView cOUIRecyclerView = this.this$0.i;
        sb.append(cOUIRecyclerView != null ? Integer.valueOf(cOUIRecyclerView.getItemDecorationCount()) : null);
        return sb.toString();
    }
}
