package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlideFromBottomTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class jtk extends p58 {
    public static final int h;
    public static final int i;
    public static final int[] j;

    /* compiled from: SlideFromBottomTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Animation {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f6046a;
        public final /* synthetic */ jtk b;

        public a(int i, jtk jtk) {
            this.f6046a = i;
            this.b = jtk;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            Intrinsics.checkNotNullParameter(transformation, "t");
            int i = this.f6046a;
            int i2 = jtk.h;
            Drawable drawable = null;
            jtk jtk = this.b;
            if (i == i2) {
                View view = jtk.b;
                if (view != null) {
                    drawable = view.getForeground();
                }
                if (drawable != null) {
                    drawable.setAlpha((int) (((float) 102) * f));
                    return;
                }
                return;
            }
            View view2 = jtk.b;
            if (view2 != null) {
                drawable = view2.getForeground();
            }
            if (drawable != null) {
                drawable.setAlpha(102 - ((int) (((float) 102) * f)));
            }
        }
    }

    static {
        int i2 = R$anim.oplus_rounded_corners_base_fragment_push_up;
        int i3 = R$anim.base_fragment_exit_empty_anim;
        h = i3;
        int i4 = R$anim.base_fragment_enter_empty_anim;
        i = i4;
        j = new int[]{i2, i3, i4, R$anim.oplus_rounded_corners_base_fragment_push_down};
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jtk(BaseFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
    }

    @Override // com.oplus.aiunit.vision.p58
    public final void b(AnimationSet animationSet, int i2) {
        Intrinsics.checkNotNullParameter(animationSet, "animationSet");
        if (i2 == i || i2 == h) {
            View view = this.b;
            if (view != null) {
                view.setForeground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
            }
            a aVar = new a(i2, this);
            aVar.setDuration(animationSet.getDuration());
            animationSet.addAnimation(aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.p58
    public final void c() {
        View view = this.b;
        if (view != null) {
            view.setForeground(null);
        }
    }

    @Override // com.oplus.aiunit.vision.p58, com.oplus.aiunit.vision.cae
    public final void q0(Animation animation, int i2) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.q0(animation, i2);
        View view = this.b;
        if (view != null) {
            view.setForeground(null);
        }
    }
}
