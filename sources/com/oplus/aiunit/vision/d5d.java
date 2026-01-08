package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitStrokeSeeker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class d5d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3119a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d5d(Object obj, int i) {
        this.f3119a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f3119a;
        Object obj = this.b;
        switch (i) {
            case 0:
                MosaicSection mosaicSection = (MosaicSection) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
                Intrinsics.checkNotNullParameter(mosaicSection, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "anim");
                LinearLayout linearLayout = mosaicSection.W;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llPrivacyMosaicLayout");
                    linearLayout = null;
                }
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                linearLayout.setAlpha(((Float) animatedValue).floatValue());
                return;
            default:
                DeToolkitStrokeSeeker deToolkitStrokeSeeker = (DeToolkitStrokeSeeker) obj;
                int i2 = DeToolkitStrokeSeeker.q;
                Intrinsics.checkNotNullParameter(deToolkitStrokeSeeker, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                TextView textView = deToolkitStrokeSeeker.f;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                textView.setAlpha(((float) ((Integer) animatedValue2).intValue()) / 255.0f);
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                float intValue = ((float) ((Integer) animatedValue3).intValue()) / 255.0f;
                float f = (0.1f * intValue) + 0.9f;
                TextView textView2 = deToolkitStrokeSeeker.f;
                textView2.setScaleX(f);
                textView2.setScaleY(f);
                textView2.setTranslationY(deToolkitStrokeSeeker.n - ((((float) textView2.getHeight()) * 0.05f) * intValue));
                return;
        }
    }
}
