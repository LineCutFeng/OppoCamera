package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class hgd extends Lambda implements Function0<String> {
    final /* synthetic */ RecyclerView $recyclerView;
    final /* synthetic */ int $scrollPos;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hgd(RecyclerView recyclerView, int i) {
        super(0);
        this.$recyclerView = recyclerView;
        this.$scrollPos = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        RecyclerView.LayoutManager layoutManager;
        StringBuilder sb = new StringBuilder("restorePositionBeforeDiffIfNeed: scroll=");
        RecyclerView recyclerView = this.$recyclerView;
        sb.append((recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? -1 : qmi.a(layoutManager));
        sb.append("->");
        sb.append(this.$scrollPos);
        return sb.toString();
    }
}
