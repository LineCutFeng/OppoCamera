package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RVDragSortAnimationHelper.kt */
/* loaded from: classes8.dex */
public final class iei extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $iconView;
    final /* synthetic */ boolean $isSelectMode;
    final /* synthetic */ View $sortView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iei(boolean z, View view, View view2) {
        super(0);
        this.$isSelectMode = z;
        this.$sortView = view;
        this.$iconView = view2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!this.$isSelectMode) {
            this.$sortView.setVisibility(8);
            this.$sortView.setAlpha(1.0f);
            this.$iconView.setTranslationX(0.0f);
        }
    }
}
