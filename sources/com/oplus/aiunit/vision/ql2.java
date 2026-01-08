package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.sidenavigation.COUISideNavigationBar;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ql2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9040a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ql2(Object obj, int i) {
        this.f9040a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f9040a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUISideNavigationBar) obj).lambda$startMaskFadeAnimation$0(valueAnimator);
                return;
            default:
                d dVar = (d) obj;
                Intrinsics.checkNotNullParameter(dVar, "$photoSlot");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                dVar.w(((Float) animatedValue).floatValue());
                return;
        }
    }
}
