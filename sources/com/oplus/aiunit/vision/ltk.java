package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlideWithRoundCornerTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class ltk extends p58 {
    public static final int i;
    public static final int j;
    public static final int[] k;
    public static final Lazy<Boolean> l = LazyKt.lazy(a.INSTANCE);
    public final Lazy h;

    /* compiled from: SlideWithRoundCornerTransitionAnimation.kt */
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

    /* compiled from: SlideWithRoundCornerTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Animation {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ltk f6916a;

        public b(ltk ltk) {
            this.f6916a = ltk;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            Intrinsics.checkNotNullParameter(transformation, "transformation");
            ltk ltk = this.f6916a;
            if (ltk.b != null) {
                ltk.d(((Number) ltk.h.getValue()).floatValue());
                View view = ltk.b;
                ltk.e(new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    /* compiled from: SlideWithRoundCornerTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Float> {
        final /* synthetic */ BaseFragment $fragment;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseFragment baseFragment) {
            super(0);
            this.$fragment = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(ogj.e(this.$fragment.h2()));
        }
    }

    static {
        int i2 = R$anim.fragment_slide_with_round_corner_anim_open_enter;
        i = i2;
        int i3 = R$anim.fragment_slide_with_round_corner_anim_open_exit;
        int i4 = R$anim.fragment_slide_with_round_corner_anim_close_enter;
        int i5 = R$anim.fragment_slide_with_round_corner_anim_close_exit;
        j = i5;
        k = new int[]{i2, i3, i4, i5};
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ltk(BaseFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.h = LazyKt.lazy(new c(baseFragment));
    }

    @Override // com.oplus.aiunit.vision.p58
    public final void b(AnimationSet animationSet, int i2) {
        Intrinsics.checkNotNullParameter(animationSet, "animationSet");
        if (f()) {
            return;
        }
        if (i2 == i || i2 == j) {
            b bVar = new b(this);
            bVar.setDuration(animationSet.getDuration());
            animationSet.addAnimation(bVar);
        }
    }

    @Override // com.oplus.aiunit.vision.p58
    public final void c() {
        View view = this.b;
        if (view != null) {
            view.setForeground(null);
        }
    }

    public final boolean f() {
        if (PerformanceLevelUtils.b() == PerformanceLevelUtils.PerformanceLevel.LOWER || l.getValue().booleanValue()) {
            return true;
        }
        return false;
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

    @Override // com.oplus.aiunit.vision.p58, com.oplus.aiunit.vision.cae
    public final void t1(Animation animation, int i2) {
        BaseActivity baseActivity;
        boolean z;
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.t1(animation, i2);
        if (!f()) {
            FragmentActivity activity = this.f8347a.getActivity();
            if (activity instanceof BaseActivity) {
                baseActivity = (BaseActivity) activity;
            } else {
                baseActivity = null;
            }
            if (baseActivity != null) {
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                baseActivity.d0(z, animation);
            }
        }
    }
}
