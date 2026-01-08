package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageSolutionViewBinder.kt */
/* loaded from: classes8.dex */
public final class ah4 extends Lambda implements Function1<Integer, Integer> {
    final /* synthetic */ int $defaultSize;
    final /* synthetic */ View $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ah4(int i, View view) {
        super(1);
        this.$defaultSize = i;
        this.$this_apply = view;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Integer invoke(int i) {
        return Integer.valueOf(i == 0 ? this.$defaultSize : this.$this_apply.getContext().getResources().getDimensionPixelOffset(i));
    }
}
