package com.coui.appcompat.searchview;

import android.animation.ValueAnimator;
import com.coui.appcompat.searchview.COUISearchBar;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUISearchBar.AnimatorHelper f1329a;

    public /* synthetic */ i(COUISearchBar.AnimatorHelper animatorHelper) {
        this.f1329a = animatorHelper;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f1329a.lambda$initButtonEnterAnimator$2(valueAnimator);
    }
}
