package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.progressbar.COUICircularProgressDrawable;
import com.oplus.cutoutEffect.Sprite;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class kk2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6354a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kk2(Object obj, int i) {
        this.f6354a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f6354a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUICircularProgressDrawable) obj).lambda$initRecoverAnimator$8(valueAnimator);
                return;
            case 1:
                rqb rqb = (rqb) obj;
                Intrinsics.checkNotNullParameter(rqb, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "aniValue");
                ArrayList<Sprite> arrayList = rqb.b;
                if (arrayList != null) {
                    for (Sprite sprite : arrayList) {
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float floatValue = ((float) 1) - ((Float) animatedValue).floatValue();
                        sprite.g = Sprite.a(floatValue);
                        sprite.l = floatValue * 0.7f;
                        sprite.e();
                    }
                    return;
                }
                return;
            case 2:
                WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = (WatermarkPersonalizedEditSection) obj;
                int i2 = WatermarkPersonalizedEditSection.i1;
                Intrinsics.checkNotNullParameter(watermarkPersonalizedEditSection, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                watermarkPersonalizedEditSection.T0(((Integer) animatedValue2).intValue());
                return;
            default:
                DeToolkitCheckedImageView.b((DeToolkitCheckedImageView) obj, valueAnimator);
                return;
        }
    }
}
