package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RVDragSortAnimationHelper.kt */
/* loaded from: classes8.dex */
public final class jei extends Lambda implements Function0<Unit> {
    final /* synthetic */ float $endAlpha;
    final /* synthetic */ View $sortView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jei(View view, float f) {
        super(0);
        this.$sortView = view;
        this.$endAlpha = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$sortView.setAlpha(this.$endAlpha);
    }
}
