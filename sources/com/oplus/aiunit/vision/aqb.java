package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.oplus.cutoutEffect.Sprite;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedTextView;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class aqb implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2026a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aqb(Object obj, int i) {
        this.f2026a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        int i2 = this.f2026a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                rqb rqb = (rqb) obj;
                Intrinsics.checkNotNullParameter(rqb, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                ArrayList<Sprite> arrayList = rqb.b;
                if (arrayList != null) {
                    int i3 = 0;
                    for (Object obj2 : arrayList) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Sprite sprite = (Sprite) obj2;
                        if (rqb.f.contains(Integer.valueOf(i3))) {
                            sprite.f13285a = Sprite.a(floatValue);
                            sprite.e();
                        }
                        i3 = i4;
                    }
                    return;
                }
                return;
            default:
                DeToolkitCheckedTextView deToolkitCheckedTextView = (DeToolkitCheckedTextView) obj;
                int i5 = DeToolkitCheckedTextView.g;
                Intrinsics.checkNotNullParameter(deToolkitCheckedTextView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Drawable mutate = deToolkitCheckedTextView.getBackground().mutate();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                mutate.setAlpha(((Integer) animatedValue2).intValue());
                if (deToolkitCheckedTextView.e) {
                    if (deToolkitCheckedTextView.f) {
                        Object animatedValue3 = valueAnimator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                        i = 255 - ((Integer) animatedValue3).intValue();
                    } else {
                        Object animatedValue4 = valueAnimator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Int");
                        i = ((Integer) animatedValue4).intValue();
                    }
                    deToolkitCheckedTextView.setTextColor(((((58624 + i) << 8) + i) << 8) + i);
                    return;
                }
                return;
        }
    }
}
