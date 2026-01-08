package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RVDragSortAnimationHelper.kt */
/* loaded from: classes8.dex */
public final class kei extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $isSelectMode;
    final /* synthetic */ View $titleView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kei(boolean z, View view) {
        super(0);
        this.$isSelectMode = z;
        this.$titleView = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!this.$isSelectMode) {
            this.$titleView.setTranslationX(0.0f);
        }
    }
}
