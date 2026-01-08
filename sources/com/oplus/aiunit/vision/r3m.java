package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLayoutManager.kt */
/* loaded from: classes9.dex */
public final class r3m extends Lambda implements Function1<Integer, Integer> {
    final /* synthetic */ RecyclerView.Recycler $recycler;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r3m(RecyclerView.Recycler recycler) {
        super(1);
        this.$recycler = recycler;
    }

    public final Integer invoke(int i) {
        return Integer.valueOf(this.$recycler.convertPreLayoutPositionToPostLayout(i));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
        return invoke(num.intValue());
    }
}
