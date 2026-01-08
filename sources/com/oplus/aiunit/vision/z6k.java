package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class z6k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f12867a;
    public final /* synthetic */ ValueAnimator b;

    public /* synthetic */ z6k(e eVar, ValueAnimator valueAnimator) {
        this.f12867a = eVar;
        this.b = valueAnimator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = ShareGalleryAdapter.ItemViewHolder.i;
        Function1 function1 = this.f12867a;
        Intrinsics.checkNotNullParameter(function1, "$refreshAlpha");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = this.b.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        function1.invoke((Integer) animatedValue);
    }
}
