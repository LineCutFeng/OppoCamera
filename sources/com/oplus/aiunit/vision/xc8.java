package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FuncLayoutManager.kt */
/* loaded from: classes9.dex */
public final class xc8 extends Lambda implements Function0<String> {
    final /* synthetic */ List<RecyclerView.ViewHolder> $childList;
    final /* synthetic */ RecyclerView $recyclerView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xc8(RecyclerView recyclerView, List<RecyclerView.ViewHolder> list) {
        super(0);
        this.$recyclerView = recyclerView;
        this.$childList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("preMeasureChild, height:");
        sb.append(this.$recyclerView.getMeasuredHeight());
        sb.append(", count:");
        return dic.a(this.$childList, sb);
    }
}
