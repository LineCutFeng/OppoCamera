package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class qye implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9214a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qye(Object obj, int i) {
        this.f9214a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f9214a;
        Object obj = this.b;
        switch (i) {
            case 0:
                View view = (View) obj;
                int i2 = PersonPetAlbumSetHeaderView.s;
                Intrinsics.checkNotNullParameter(view, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
                view.setLayoutParams(layoutParams);
                return;
            default:
                ae5 ae5 = (ae5) obj;
                Lazy<Boolean> lazy = ae5.q;
                Intrinsics.checkNotNullParameter(ae5, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                kg8.c("DetailInfoViewWrapper", 3, new he5(ae5, valueAnimator));
                return;
        }
    }
}
