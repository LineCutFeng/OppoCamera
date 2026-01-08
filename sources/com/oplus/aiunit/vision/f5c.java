package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import com.oplus.gallery.basebiz.widget.MainTabToolbar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MainToolBarFadeOutAnimator.kt */
@SourceDebugExtension({"SMAP\nMainToolBarFadeOutAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainToolBarFadeOutAnimator.kt\ncom/oplus/gallery/basebiz/uikit/animation/MainToolBarFadeOutAnimator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1855#2,2:172\n1855#2,2:174\n1855#2,2:176\n1855#2,2:178\n*S KotlinDebug\n*F\n+ 1 MainToolBarFadeOutAnimator.kt\ncom/oplus/gallery/basebiz/uikit/animation/MainToolBarFadeOutAnimator\n*L\n84#1:172,2\n89#1:174,2\n34#1:176,2\n42#1:178,2\n*E\n"})
/* loaded from: classes8.dex */
public final class f5c {

    /* renamed from: a  reason: collision with root package name */
    public final MainTabToolbar f3997a;
    public boolean b;
    public boolean c;
    public Function0<Unit> d;
    public Function0<Unit> e;
    public final ValueAnimator f;
    public final ValueAnimator g;

    public f5c(MainTabToolbar mainTabToolbar) {
        Intrinsics.checkNotNullParameter(mainTabToolbar, "toolbar");
        this.f3997a = mainTabToolbar;
        ValueAnimator g = s3c.g();
        g.addUpdateListener(new b5c(this, 0));
        this.f = g;
        ValueAnimator f = s3c.f();
        f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.c5c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f5c f5c = f5c.this;
                Intrinsics.checkNotNullParameter(f5c, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "anim");
                for (View view : f5c.f3997a.a(f5c.c)) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    f5c.a(((Float) animatedValue).floatValue(), view);
                }
            }
        });
        this.g = f;
    }

    public final void a(float f, View view) {
        if (view instanceof BlurButtonWrapperView) {
            ((BlurButtonWrapperView) view).a(f, this.b);
        } else {
            view.setAlpha(f);
        }
    }

    public final boolean b() {
        boolean z;
        boolean z2;
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator.isStarted() || valueAnimator.isRunning()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ValueAnimator valueAnimator2 = this.g;
            if (valueAnimator2.isStarted() || valueAnimator2.isRunning()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }
}
