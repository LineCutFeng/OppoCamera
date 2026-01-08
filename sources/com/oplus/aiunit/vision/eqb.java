package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.o6m;
import com.oplus.cutoutEffect.Sprite;
import com.oplus.gallery.videoeditorpage.memories.ui.MemoriesView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitHsvPicker;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class eqb implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3801a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eqb(Object obj, int i) {
        this.f3801a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable drawable = null;
        int i = this.f3801a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Set<Sprite> set = (Set) obj;
                Intrinsics.checkNotNullParameter(set, "$unselectedSprites");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                for (Sprite sprite : set) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float floatValue = ((Float) animatedValue).floatValue();
                    sprite.getClass();
                    sprite.c = Sprite.a(floatValue);
                    sprite.e();
                }
                return;
            case 1:
                o6m o6m = (o6m) obj;
                int i2 = o6m.o;
                Intrinsics.checkNotNullParameter(o6m, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "value");
                o6m.b bVar = o6m.i;
                if (bVar != null) {
                    drawable = bVar.f7910a;
                }
                if (drawable != null) {
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                    drawable.setAlpha(((Integer) animatedValue2).intValue());
                }
                o6m.invalidateSelf();
                return;
            case 2:
                MemoriesView memoriesView = (MemoriesView) obj;
                PathInterpolator pathInterpolator = MemoriesView.w;
                memoriesView.getClass();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                if (animatedValue3 == null) {
                    kg8.K("MemoriesView", "getVideoViewAnimator.onAnimationUpdate value is null", null);
                    return;
                } else {
                    memoriesView.f(((Float) animatedValue3).floatValue(), true);
                    return;
                }
            default:
                DeToolkitColorPicker deToolkitColorPicker = (DeToolkitColorPicker) obj;
                boolean z = DeToolkitColorPicker.E;
                Intrinsics.checkNotNullParameter(deToolkitColorPicker, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                float floatValue2 = ((Float) animatedValue4).floatValue();
                DeToolkitHsvPicker deToolkitHsvPicker = deToolkitColorPicker.e;
                if (deToolkitHsvPicker != null) {
                    deToolkitHsvPicker.setAlpha(floatValue2);
                    return;
                }
                return;
        }
    }
}
