package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.searchview.COUISearchBar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.motion.MaterialMainContainerBackHelper;
import com.oplus.cutoutEffect.Sprite;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitRGBPicker;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class il2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5538a;
    public final /* synthetic */ Object b;

    public /* synthetic */ il2(Object obj, int i) {
        this.f5538a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DeToolkitRGBPicker deToolkitRGBPicker;
        int i = this.f5538a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUISearchBar) obj).lambda$showInToolBar$2(valueAnimator);
                return;
            case 1:
                MaterialMainContainerBackHelper.a((ClippableRoundedCornerLayout) obj, valueAnimator);
                return;
            case 2:
                rqb rqb = (rqb) obj;
                Intrinsics.checkNotNullParameter(rqb, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                ArrayList<Sprite> arrayList = rqb.b;
                if (arrayList != null) {
                    for (Sprite sprite : arrayList) {
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float floatValue = ((Float) animatedValue).floatValue();
                        sprite.g = Sprite.a(floatValue);
                        sprite.l = floatValue * 0.7f;
                        sprite.e();
                    }
                    return;
                }
                return;
            case 3:
                MemoriesView memoriesView = (MemoriesView) obj;
                PathInterpolator pathInterpolator = MemoriesView.w;
                memoriesView.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                if (animatedValue2 == null) {
                    kg8.K("MemoriesView", "getTimeSeekBarAnimator.onAnimationUpdate value is null", null);
                    return;
                } else {
                    memoriesView.e(((Float) animatedValue2).floatValue(), true);
                    return;
                }
            default:
                DeToolkitColorPicker deToolkitColorPicker = (DeToolkitColorPicker) obj;
                boolean z = DeToolkitColorPicker.E;
                Intrinsics.checkNotNullParameter(deToolkitColorPicker, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                float floatValue2 = ((Float) animatedValue3).floatValue();
                DeToolkitRGBPicker deToolkitRGBPicker2 = deToolkitColorPicker.h;
                if (deToolkitRGBPicker2 != null) {
                    deToolkitRGBPicker2.setAlpha(floatValue2);
                }
                if (floatValue2 <= 0.001f && (deToolkitRGBPicker = deToolkitColorPicker.h) != null) {
                    deToolkitRGBPicker.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
