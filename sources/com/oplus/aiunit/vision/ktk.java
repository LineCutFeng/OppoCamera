package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import com.support.appcompat.R$anim;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlideTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class ktk extends p58 {
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int[] k;
    public static final Lazy<Boolean> l = LazyKt.lazy(a.INSTANCE);

    /* compiled from: SlideTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: SlideTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Animation {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f6467a;
        public final /* synthetic */ ktk b;

        public b(int i, ktk ktk) {
            this.f6467a = i;
            this.b = ktk;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            Intrinsics.checkNotNullParameter(transformation, "t");
            int i = this.f6467a;
            int i2 = ktk.i;
            Drawable drawable = null;
            ktk ktk = this.b;
            if (i == i2) {
                View view = ktk.b;
                if (view != null) {
                    drawable = view.getForeground();
                }
                if (drawable != null) {
                    drawable.setAlpha((int) (((float) 80) * f));
                    return;
                }
                return;
            }
            View view2 = ktk.b;
            if (view2 != null) {
                drawable = view2.getForeground();
            }
            if (drawable != null) {
                drawable.setAlpha(80 - ((int) (((float) 80) * f)));
            }
        }
    }

    static {
        int i2 = R$anim.coui_open_slide_enter;
        h = i2;
        int i3 = R$anim.coui_open_slide_exit;
        i = i3;
        int i4 = R$anim.coui_close_slide_enter;
        j = i4;
        k = new int[]{i2, i3, i4, R$anim.coui_close_slide_exit};
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ktk(BaseFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
    }

    @Override // com.oplus.aiunit.vision.p58
    public final void b(AnimationSet animationSet, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(animationSet, "animationSet");
        if (i2 == i || i2 == j) {
            if (PerformanceLevelUtils.b() == PerformanceLevelUtils.PerformanceLevel.LOWER || l.getValue().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                View view = this.b;
                if (view != null) {
                    view.setForeground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
                }
                b bVar = new b(i2, this);
                bVar.setDuration(animationSet.getDuration());
                animationSet.addAnimation(bVar);
            }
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
