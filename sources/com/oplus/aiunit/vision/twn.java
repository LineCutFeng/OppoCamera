package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.oplus.cutoutEffect.Sprite;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class twn implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10562a;
    public final /* synthetic */ Object b;

    public /* synthetic */ twn(Object obj, int i) {
        this.f10562a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f10562a;
        Object obj = this.b;
        switch (i) {
            case 0:
                View view = (View) obj;
                int i2 = WatermarkPersonalizedEditSection.i1;
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                if (valueAnimator.getAnimatedFraction() > 0.0f && view != null) {
                    view.setClipBounds(new Rect(0, intValue, view.getWidth(), view.getHeight()));
                    return;
                }
                return;
            case 1:
                View view2 = (View) obj;
                int i3 = n6k.c;
                Intrinsics.checkNotNullParameter(view2, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue2).floatValue();
                view2.setScaleX(floatValue);
                view2.setScaleY(floatValue);
                return;
            default:
                Set<Sprite> set = (Set) obj;
                Intrinsics.checkNotNullParameter(set, "$sprites");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                for (Sprite sprite : set) {
                    Object animatedValue3 = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                    float floatValue2 = ((Float) animatedValue3).floatValue();
                    sprite.getClass();
                    sprite.b = Sprite.a(floatValue2);
                    sprite.e();
                }
                return;
        }
    }
}
