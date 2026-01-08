package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkStyleAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class w3o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11545a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w3o(Object obj, int i) {
        this.f11545a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        h3a h3a;
        int i = this.f11545a;
        Object obj = this.b;
        switch (i) {
            case 0:
                x3o x3o = (x3o) obj;
                Intrinsics.checkNotNullParameter(x3o, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                x3o.d(x3o.b, x3o.getAnimatedFraction());
                return;
            default:
                WatermarkStyleAdapter.a aVar = (WatermarkStyleAdapter.a) obj;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Drawable drawable = aVar.d;
                if (drawable != null) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    drawable.setAlpha(((Integer) animatedValue).intValue());
                }
                if (aVar.g == null) {
                    aVar.g = new LayerDrawable(new Drawable[]{aVar.f, aVar.d});
                }
                Drawable drawable2 = aVar.g;
                if (drawable2 != null && (h3a = aVar.b) != null) {
                    h3a.z(drawable2);
                    return;
                }
                return;
        }
    }
}
