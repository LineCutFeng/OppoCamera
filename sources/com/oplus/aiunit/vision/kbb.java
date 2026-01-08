package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.drag.ItemDragHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ItemDragHelper.kt */
/* loaded from: classes8.dex */
public final class kbb extends Lambda implements Function0<ValueAnimator> {
    final /* synthetic */ ItemDragHelper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kbb(ItemDragHelper itemDragHelper) {
        super(0);
        this.this$0 = itemDragHelper;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1$lambda$0(ItemDragHelper itemDragHelper, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(itemDragHelper, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        RecyclerView recyclerView = itemDragHelper.b;
        if (recyclerView != null) {
            recyclerView.invalidate();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final ValueAnimator invoke() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.1f);
        ItemDragHelper itemDragHelper = this.this$0;
        ofFloat.setInterpolator(ItemDragHelper.C);
        ofFloat.setDuration(300L);
        ofFloat.addUpdateListener(new jbb(itemDragHelper, 0));
        return ofFloat;
    }
}
