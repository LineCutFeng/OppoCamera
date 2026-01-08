package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.gallery.business_lib.drag.ItemDragHelper;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class jbb implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5823a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jbb(Object obj, int i) {
        this.f5823a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f5823a;
        Object obj = this.b;
        switch (i) {
            case 0:
                kbb.invoke$lambda$1$lambda$0((ItemDragHelper) obj, valueAnimator);
                return;
            case 1:
                xj4 xj4 = (xj4) obj;
                Intrinsics.checkNotNullParameter(xj4, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Color");
                xj4.c = (Color) animatedValue;
                xj4.b = valueAnimator.getAnimatedFraction();
                xj4.f12143a.invoke(xj4.c);
                return;
            default:
                MemoriesView memoriesView = (MemoriesView) obj;
                PathInterpolator pathInterpolator = MemoriesView.w;
                memoriesView.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                if (animatedValue2 == null) {
                    kg8.K("MemoriesView", "getEditorButtonBarAnimator.onAnimationUpdate value is null", null);
                    return;
                }
                View view = memoriesView.f;
                if (view != null) {
                    view.setAlpha(((Float) animatedValue2).floatValue());
                    return;
                }
                return;
        }
    }
}
