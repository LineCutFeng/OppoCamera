package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.coui.appcompat.progressbar.COUICircularProgressDrawable;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jk2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5927a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jk2(Object obj, int i) {
        this.f5927a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f5927a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUICircularProgressDrawable) obj).lambda$initRecoverAnimator$7(valueAnimator);
                return;
            case 1:
                View view = (View) obj;
                int i2 = WatermarkPersonalizedEditSection.i1;
                Intrinsics.checkNotNullParameter(view, "$it");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                view.setClipBounds(new Rect(0, 0, view.getWidth(), view.getHeight() - ((Integer) animatedValue).intValue()));
                return;
            default:
                DeToolkitCheckedImageView.a((DeToolkitCheckedImageView) obj, valueAnimator);
                return;
        }
    }
}
