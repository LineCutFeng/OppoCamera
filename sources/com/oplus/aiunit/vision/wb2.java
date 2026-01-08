package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BottomNavigationReplaceAnimator.kt */
@SourceDebugExtension({"SMAP\nBottomNavigationReplaceAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigationReplaceAnimator.kt\ncom/oplus/gallery/standard_lib/ui/bottomnavigation/BottomNavigationReplaceAnimator\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,139:1\n43#2:140\n95#2,14:141\n32#2:155\n95#2,14:156\n95#2,14:170\n95#2,14:184\n*S KotlinDebug\n*F\n+ 1 BottomNavigationReplaceAnimator.kt\ncom/oplus/gallery/standard_lib/ui/bottomnavigation/BottomNavigationReplaceAnimator\n*L\n48#1:140\n48#1:141,14\n57#1:155\n57#1:156,14\n99#1:170,14\n114#1:184,14\n*E\n"})
/* loaded from: classes10.dex */
public final class wb2 {
    public static final PathInterpolator l = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final PathInterpolator m = new PathInterpolator(0.33f, 0.0f, 0.83f, 0.83f);
    public static final PathInterpolator n = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final COUINavigationView f11628a;
    public final COUINavigationView b;
    public final float c;
    public final View d;
    public final View e;
    public final ObjectAnimator f;
    public final ObjectAnimator g;
    public final ObjectAnimator h;
    public final ObjectAnimator i;
    public final ObjectAnimator j;
    public final ObjectAnimator k;

    public wb2(BottomNavigationView bottomNavigationView, BottomNavigationView bottomNavigationView2) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "tabNavigationView");
        Intrinsics.checkNotNullParameter(bottomNavigationView2, "toolNavigationView");
        this.f11628a = bottomNavigationView;
        this.b = bottomNavigationView2;
        float dimensionPixelSize = (float) bottomNavigationView.getResources().getDimensionPixelSize(R$dimen.common_tool_navigation_translation);
        this.c = dimensionPixelSize;
        View childAt = bottomNavigationView.getChildAt(0);
        this.d = childAt;
        View childAt2 = bottomNavigationView2.getChildAt(0);
        this.e = childAt2;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
        ofFloat.setDuration(200L);
        ofFloat.setStartDelay(230);
        PathInterpolator pathInterpolator = l;
        ofFloat.setInterpolator(pathInterpolator);
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.addListener(new vb2(this));
        this.f = ofFloat;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, View.ALPHA, 1.0f, 0.0f);
        ofFloat2.setDuration(200L);
        ofFloat2.setInterpolator(pathInterpolator);
        Intrinsics.checkNotNull(ofFloat2);
        ofFloat2.addListener(new ub2(this));
        this.g = ofFloat2;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
        ofFloat3.setDuration(300L);
        PathInterpolator pathInterpolator2 = n;
        ofFloat3.setInterpolator(pathInterpolator2);
        ofFloat3.setStartDelay(100);
        this.h = ofFloat3;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 1.0f, 0.0f);
        ofFloat4.setDuration(230L);
        PathInterpolator pathInterpolator3 = m;
        ofFloat4.setInterpolator(pathInterpolator3);
        this.i = ofFloat4;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt2, View.TRANSLATION_Y, dimensionPixelSize, 0.0f);
        ofFloat5.setDuration(300L);
        ofFloat5.setInterpolator(pathInterpolator2);
        ofFloat5.setStartDelay(100);
        this.j = ofFloat5;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(childAt2, View.TRANSLATION_Y, 0.0f, dimensionPixelSize);
        ofFloat6.setDuration(230L);
        ofFloat6.setInterpolator(pathInterpolator3);
        this.k = ofFloat6;
    }
}
