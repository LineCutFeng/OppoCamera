package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.DrawerLayoutUtils;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitHsvPicker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class lw5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6942a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ lw5(ViewGroup viewGroup, int i) {
        this.f6942a = i;
        this.b = viewGroup;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DeToolkitHsvPicker deToolkitHsvPicker;
        int i = this.f6942a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                DrawerLayoutUtils.a((DrawerLayout) viewGroup, valueAnimator);
                return;
            case 1:
                MemoriesView memoriesView = (MemoriesView) viewGroup;
                PathInterpolator pathInterpolator = MemoriesView.w;
                memoriesView.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    kg8.K("MemoriesView", "getEditorMenuBarAnimator.onAnimationUpdate value is null", null);
                    return;
                }
                View view = memoriesView.g;
                if (view != null) {
                    view.setAlpha(((Float) animatedValue).floatValue());
                    return;
                }
                return;
            default:
                DeToolkitColorPicker deToolkitColorPicker = (DeToolkitColorPicker) viewGroup;
                boolean z = DeToolkitColorPicker.E;
                Intrinsics.checkNotNullParameter(deToolkitColorPicker, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue2).floatValue();
                DeToolkitHsvPicker deToolkitHsvPicker2 = deToolkitColorPicker.e;
                if (deToolkitHsvPicker2 != null) {
                    deToolkitHsvPicker2.setAlpha(floatValue);
                }
                if (floatValue <= 0.001f && (deToolkitHsvPicker = deToolkitColorPicker.e) != null) {
                    deToolkitHsvPicker.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
