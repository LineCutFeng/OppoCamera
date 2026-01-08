package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zua implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13143a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ View c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zua(Object obj, View view, Object obj2, int i) {
        this.f13143a = i;
        this.b = obj;
        this.c = view;
        this.d = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f13143a;
        Object obj = this.d;
        View view = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ImageQualityEnhanceIntroductionDialogBuilder imageQualityEnhanceIntroductionDialogBuilder = (ImageQualityEnhanceIntroductionDialogBuilder) obj2;
                EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) view;
                ConstraintLayout constraintLayout = (ConstraintLayout) obj;
                int i2 = ImageQualityEnhanceIntroductionDialogBuilder.g;
                Intrinsics.checkNotNullParameter(imageQualityEnhanceIntroductionDialogBuilder, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                if (imageQualityEnhanceIntroductionDialogBuilder.d) {
                    imageQualityEnhanceIntroductionDialogBuilder.d = false;
                    if (effectiveAnimationView.getContext() instanceof AppCompatActivity) {
                        Context context = effectiveAnimationView.getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                        imageQualityEnhanceIntroductionDialogBuilder.e = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((AppCompatActivity) context), null, null, new dva(imageQualityEnhanceIntroductionDialogBuilder, constraintLayout, null), 3, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                View view2 = (View) obj2;
                HeaderTipScrollBehavior headerTipScrollBehavior = (HeaderTipScrollBehavior) obj;
                Lazy<LinearInterpolator> lazy = HeaderTipScrollBehavior.t;
                Intrinsics.checkNotNullParameter(headerTipScrollBehavior, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = intValue;
                        view2.setLayoutParams(layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = intValue;
                        view.setLayoutParams(layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                Function0<Unit> function0 = headerTipScrollBehavior.n;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
        }
    }
}
