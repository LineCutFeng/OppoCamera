package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import android.widget.RelativeLayout;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.oplus.aiunit.vision.kil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class sm2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9985a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sm2(Object obj, int i) {
        this.f9985a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f9985a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIVerticalSeekBar.c((COUIVerticalSeekBar) obj, valueAnimator);
                return;
            case 1:
                e4 e4Var = (e4) obj;
                Intrinsics.checkNotNullParameter(e4Var, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "anim");
                e4Var.b(valueAnimator);
                return;
            case 2:
                dx6 dx6 = (dx6) obj;
                PathInterpolator pathInterpolator = dx6.B0;
                Intrinsics.checkNotNullParameter(dx6, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNullExpressionValue(animatedValue, "getAnimatedValue(...)");
                RelativeLayout relativeLayout = dx6.c0;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInfoMenuLayout");
                    relativeLayout = null;
                }
                relativeLayout.setAlpha(((Float) animatedValue).floatValue());
                return;
            default:
                kil kil = (kil) obj;
                Intrinsics.checkNotNullParameter(kil, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "v");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue2).floatValue();
                kil.b bVar = kil.d;
                kil.c cVar = kil.c;
                bVar.k = (int) (((float) cVar.c) * floatValue);
                bVar.e = (int) (((float) cVar.f6340a) * floatValue);
                kil.b.invalidate();
                return;
        }
    }
}
