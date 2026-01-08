package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import com.coui.appcompat.bottomfloatingtoolbar.ItemViewAnimatorImpl;
import com.oplus.cutoutEffect.Sprite;
import com.oplus.cutoutEffect.VFXNative;
import com.oplus.cutoutEffect.VFXTextureView;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class tbb implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10277a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tbb(Object obj, int i) {
        this.f10277a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        VFXNative vfxEngine;
        int i = this.f10277a;
        int i2 = 0;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ItemViewAnimatorImpl) obj).lambda$new$1(valueAnimator);
                return;
            case 1:
                rqb rqb = (rqb) obj;
                Intrinsics.checkNotNullParameter(rqb, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                VFXTextureView vFXTextureView = rqb.f9577a;
                if (!(vFXTextureView == null || (vfxEngine = vFXTextureView.getVfxEngine()) == null)) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    vfxEngine.d(((Float) animatedValue).floatValue());
                }
                ArrayList<Sprite> arrayList = rqb.b;
                if (arrayList != null) {
                    for (Object obj2 : arrayList) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Sprite sprite = (Sprite) obj2;
                        if (!rqb.f.contains(Integer.valueOf(i2))) {
                            Object animatedValue2 = valueAnimator.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                            sprite.c(((float) 1) - ((Float) animatedValue2).floatValue());
                            sprite.e();
                        }
                        i2 = i3;
                    }
                    return;
                }
                return;
            case 2:
                View view = (View) obj;
                int i4 = WatermarkPersonalizedEditSection.i1;
                Intrinsics.checkNotNullParameter(view, "$it");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                view.setClipBounds(new Rect(0, 0, view.getWidth(), view.getHeight() - ((Integer) animatedValue3).intValue()));
                return;
            default:
                DeToolkitColorPicker deToolkitColorPicker = (DeToolkitColorPicker) obj;
                boolean z = DeToolkitColorPicker.E;
                Intrinsics.checkNotNullParameter(deToolkitColorPicker, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                TextView textView = deToolkitColorPicker.o;
                if (textView != null) {
                    Intrinsics.checkNotNull(textView);
                    Object animatedValue4 = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Int");
                    textView.setAlpha(((float) ((Integer) animatedValue4).intValue()) / 255.0f);
                    Object animatedValue5 = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Int");
                    float intValue = ((float) ((Integer) animatedValue5).intValue()) / 255.0f;
                    float f = (0.1f * intValue) + 0.9f;
                    TextView textView2 = deToolkitColorPicker.o;
                    Intrinsics.checkNotNull(textView2);
                    textView2.setScaleX(f);
                    TextView textView3 = deToolkitColorPicker.o;
                    Intrinsics.checkNotNull(textView3);
                    textView3.setScaleY(f);
                    TextView textView4 = deToolkitColorPicker.o;
                    Intrinsics.checkNotNull(textView4);
                    float f2 = deToolkitColorPicker.D;
                    TextView textView5 = deToolkitColorPicker.o;
                    Intrinsics.checkNotNull(textView5);
                    textView4.setTranslationY(f2 - ((((float) textView5.getHeight()) * 0.05f) * intValue));
                    return;
                }
                return;
        }
    }
}
