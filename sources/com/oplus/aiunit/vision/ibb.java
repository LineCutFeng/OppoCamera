package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.gallery.business_lib.drag.ItemDragHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ItemDragHelper.kt */
/* loaded from: classes8.dex */
public final class ibb extends Lambda implements Function0<ValueAnimator> {
    final /* synthetic */ ItemDragHelper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ibb(ItemDragHelper itemDragHelper) {
        super(0);
        this.this$0 = itemDragHelper;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1$lambda$0(ItemDragHelper itemDragHelper, ValueAnimator valueAnimator) {
        boolean z;
        Intrinsics.checkNotNullParameter(itemDragHelper, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        itemDragHelper.s = floatValue;
        if (floatValue == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            itemDragHelper.s = 0.0f;
            itemDragHelper.d();
            return;
        }
        itemDragHelper.h = (1.0f - floatValue) * itemDragHelper.h;
        itemDragHelper.i = (1.0f - floatValue) * itemDragHelper.i;
        RecyclerView recyclerView = itemDragHelper.b;
        if (recyclerView != null) {
            recyclerView.invalidate();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final ValueAnimator invoke() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ItemDragHelper itemDragHelper = this.this$0;
        ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
        ofFloat.setDuration(450L);
        ofFloat.addUpdateListener(new hbb(itemDragHelper, 0));
        return ofFloat;
    }
}
