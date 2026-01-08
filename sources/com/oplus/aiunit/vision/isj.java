package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.timeline.diff.f;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.g;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class isj implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5622a;
    public final /* synthetic */ Object b;

    public /* synthetic */ isj(Object obj, int i) {
        this.f5622a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f5622a;
        Object obj = this.b;
        switch (i) {
            case 0:
                f fVar = (f) obj;
                Intrinsics.checkNotNullParameter(fVar, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                f.a aVar = fVar.c;
                if (aVar != null) {
                    aVar.b(floatValue);
                }
                fVar.f13634a.invoke();
                return;
            default:
                g gVar = (g) obj;
                Intrinsics.checkNotNullParameter(gVar, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float floatValue2 = ((Float) animatedValue2).floatValue();
                float coerceIn = RangesKt.coerceIn(floatValue2 / 0.6371f, 0.0f, 1.0f);
                a a2 = gVar.a();
                BaseActivity baseActivity = gVar.f14885a;
                Resources resources = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                int c = a2.c(resources);
                a a3 = gVar.a();
                Resources resources2 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                float l = ((float) (c - a3.l(resources2))) * coerceIn;
                a a4 = gVar.a();
                Resources resources3 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
                zln.p(gVar.e, 0, 0, 0, (int) (l + ((float) a4.l(resources3))), 7);
                gVar.e.setAlpha(floatValue2);
                float coerceIn2 = RangesKt.coerceIn(floatValue2 / 0.7053f, 0.0f, 1.0f);
                a a5 = gVar.a();
                Resources resources4 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
                int e = a5.e(resources4);
                a a6 = gVar.a();
                Resources resources5 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources5, "getResources(...)");
                a a7 = gVar.a();
                Resources resources6 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources6, "getResources(...)");
                zln.p(gVar.d, 0, 0, 0, (int) ((((float) (e - a6.k(resources5))) * coerceIn2) + ((float) a7.k(resources6))), 7);
                a a8 = gVar.a();
                Resources resources7 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources7, "getResources(...)");
                int i2 = a8.i(resources7);
                a a9 = gVar.a();
                Resources resources8 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources8, "getResources(...)");
                float d = ((float) (i2 - a9.d(resources8))) * coerceIn2;
                a a10 = gVar.a();
                Resources resources9 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources9, "getResources(...)");
                Lazy lazy = gVar.g;
                han.e(gVar.b, "PreviewVM/DisplayRectChanged", new RectF(new Rect(((View) lazy.getValue()).getLeft(), ((View) lazy.getValue()).getTop(), ((View) lazy.getValue()).getRight(), ((View) lazy.getValue()).getBottom() - ((int) (d + ((float) a10.d(resources9)))))));
                return;
        }
    }
}
