package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import com.oplus.gallery.business_lib.drag.ItemDragHelper;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class hbb implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5003a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hbb(Object obj, int i) {
        this.f5003a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f5003a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ibb.invoke$lambda$1$lambda$0((ItemDragHelper) obj, valueAnimator);
                return;
            default:
                MemoriesView memoriesView = (MemoriesView) obj;
                PathInterpolator pathInterpolator = MemoriesView.w;
                memoriesView.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    kg8.K("MemoriesView", "getActionBarAnimator.onAnimationUpdate value is null", null);
                    return;
                }
                LinearLayout linearLayout = memoriesView.e;
                if (linearLayout != null) {
                    linearLayout.setAlpha(((Float) animatedValue).floatValue());
                    return;
                }
                return;
        }
    }
}
