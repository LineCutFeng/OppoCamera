package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseListFragment.kt */
/* loaded from: classes8.dex */
public final class dr1 extends Lambda implements Function3<Float, Float, Boolean, Integer> {
    final /* synthetic */ RecyclerView $recyclerView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dr1(RecyclerView recyclerView) {
        super(3);
        this.$recyclerView = recyclerView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Integer invoke(Float f, Float f2, Boolean bool) {
        return invoke(f.floatValue(), f2.floatValue(), bool.booleanValue());
    }

    public final Integer invoke(float f, float f2, boolean z) {
        View findChildViewUnder = this.$recyclerView.findChildViewUnder(f, f2);
        return Integer.valueOf(findChildViewUnder != null ? this.$recyclerView.getChildLayoutPosition(findChildViewUnder) : -1);
    }
}
