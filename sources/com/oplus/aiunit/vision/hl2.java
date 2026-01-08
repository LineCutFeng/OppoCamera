package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.coui.appcompat.searchview.COUISearchBar;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.supertext.core.view.ExtractionIconView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class hl2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5126a;
    public final /* synthetic */ View b;

    public /* synthetic */ hl2(View view, int i) {
        this.f5126a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        int i = this.f5126a;
        int i2 = 0;
        View view = this.b;
        switch (i) {
            case 0:
                ((COUISearchBar) view).lambda$hideInToolBar$3(valueAnimator);
                return;
            case 1:
                int i3 = WatermarkPersonalizedEditSection.i1;
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                if (view != null) {
                    view.setClipBounds(new Rect(intValue, 0, view.getWidth(), view.getHeight()));
                    return;
                }
                return;
            default:
                ExtractionIconView extractionIconView = (ExtractionIconView) view;
                int i4 = ExtractionIconView.Q;
                Intrinsics.checkNotNullParameter(extractionIconView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue2).floatValue();
                extractionIconView.setAlpha(floatValue);
                if (floatValue == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i2 = 8;
                }
                extractionIconView.setVisibility(i2);
                return;
        }
    }
}
