package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitRGBPicker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class uqd implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10939a;
    public final /* synthetic */ View b;

    public /* synthetic */ uqd(View view, int i) {
        this.f10939a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f10939a;
        View view = this.b;
        switch (i) {
            case 0:
                OLiveTrimView oLiveTrimView = (OLiveTrimView) view;
                int i2 = OLiveTrimView.n0;
                Intrinsics.checkNotNullParameter(oLiveTrimView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    kg8.l("OLiveTrimView", 3, "createClickMoveAnimator animation.getAnimatedValue() is null", null);
                    return;
                }
                oLiveTrimView.v = ((Integer) animatedValue).intValue();
                oLiveTrimView.invalidate();
                return;
            case 1:
                MemoriesView memoriesView = (MemoriesView) view;
                PathInterpolator pathInterpolator = MemoriesView.w;
                memoriesView.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                if (animatedValue2 == null) {
                    kg8.K("MemoriesView", "getBottomAreaViewAnimator.onAnimationUpdate value is null", null);
                    return;
                }
                View view2 = memoriesView.h;
                if (view2 != null) {
                    view2.setAlpha(((Float) animatedValue2).floatValue());
                    return;
                }
                return;
            default:
                DeToolkitColorPicker deToolkitColorPicker = (DeToolkitColorPicker) view;
                boolean z = DeToolkitColorPicker.E;
                Intrinsics.checkNotNullParameter(deToolkitColorPicker, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue3).floatValue();
                DeToolkitRGBPicker deToolkitRGBPicker = deToolkitColorPicker.h;
                if (deToolkitRGBPicker != null) {
                    deToolkitRGBPicker.setAlpha(floatValue);
                    return;
                }
                return;
        }
    }
}
