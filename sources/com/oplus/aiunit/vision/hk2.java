package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.coui.appcompat.progressbar.COUICircularProgressDrawable;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class hk2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5118a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hk2(Object obj, int i) {
        this.f5118a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f5118a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUICircularProgressDrawable) obj).lambda$initErrorAnimator$5(valueAnimator);
                return;
            default:
                WatermarkMasterTypeAdapter.a aVar = (WatermarkMasterTypeAdapter.a) obj;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Drawable drawable = aVar.d;
                if (drawable != null) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    drawable.setAlpha(((Integer) animatedValue).intValue());
                }
                if (aVar.f == null) {
                    aVar.f = new LayerDrawable(new Drawable[]{aVar.e, aVar.d});
                }
                Drawable drawable2 = aVar.f;
                if (drawable2 != null) {
                    aVar.g(drawable2);
                    return;
                }
                return;
        }
    }
}
