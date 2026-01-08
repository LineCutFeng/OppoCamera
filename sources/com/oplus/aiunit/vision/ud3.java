package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.ColorUtils;
import com.heytap.cloudkit.libpay.coui.button.CloudButton;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class ud3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10760a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ud3(Object obj, View view, int i) {
        this.f10760a = i;
        this.c = obj;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f10760a;
        View view = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                CloudButton cloudButton = (CloudButton) obj;
                int i2 = CloudButton.c;
                cloudButton.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i3 = cloudButton.b;
                float[] fArr = {0.0f, 0.0f, 0.0f};
                ColorUtils.colorToHSL(i3, fArr);
                fArr[2] = fArr[2] * floatValue;
                int HSLToColor = ColorUtils.HSLToColor(fArr);
                int argb = Color.argb(Color.alpha(i3), Math.min(255, Color.red(HSLToColor)), Math.min(255, Color.green(HSLToColor)), Math.min(255, Color.blue(HSLToColor)));
                Drawable background = view.getBackground();
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setColor(argb);
                    return;
                }
                return;
            default:
                Ref.IntRef intRef = (Ref.IntRef) obj;
                Intrinsics.checkNotNullParameter(intRef, "$currentAnimatedValue");
                Intrinsics.checkNotNullParameter(view, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                intRef.element = ((Integer) animatedValue).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = intRef.element;
                view.setLayoutParams(layoutParams);
                return;
        }
    }
}
