package com.coui.appcompat.searchview;

import android.animation.ValueAnimator;
import com.coui.appcompat.searchview.COUISearchBar;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUISearchBar.AnimatorHelper f1322a;

    public /* synthetic */ b(COUISearchBar.AnimatorHelper animatorHelper) {
        this.f1322a = animatorHelper;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f1322a.lambda$initSearchViewEnterAnimator$0(valueAnimator);
    }
}
