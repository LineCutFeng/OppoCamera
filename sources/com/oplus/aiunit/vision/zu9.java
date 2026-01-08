package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 HeaderTipScrollBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/HeaderTipScrollBehavior\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,432:1\n367#2,6:433\n373#2,16:445\n389#2,5:476\n394#2:496\n395#2,9:512\n315#3:439\n329#3,4:440\n316#3:444\n43#4:461\n95#4,14:462\n32#4:481\n95#4,14:482\n54#4:497\n95#4,14:498\n*S KotlinDebug\n*F\n+ 1 HeaderTipScrollBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/HeaderTipScrollBehavior\n*L\n372#1:439\n372#1:440,4\n372#1:444\n388#1:461\n388#1:462,14\n393#1:481\n393#1:482,14\n394#1:497\n394#1:498,14\n*E\n"})
/* loaded from: classes10.dex */
public final class zu9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f13142a;
    public final /* synthetic */ HeaderTipScrollBehavior b;
    public final /* synthetic */ Integer c;
    public final /* synthetic */ View d;
    public final /* synthetic */ View e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Function0 g;

    public zu9(COUIDefaultTopTips cOUIDefaultTopTips, HeaderTipScrollBehavior headerTipScrollBehavior, Integer num, COUIDefaultTopTips cOUIDefaultTopTips2, COUIDefaultTopTips cOUIDefaultTopTips3, ViewGroup viewGroup, vki vki) {
        this.f13142a = cOUIDefaultTopTips;
        this.b = headerTipScrollBehavior;
        this.c = num;
        this.d = cOUIDefaultTopTips2;
        this.e = cOUIDefaultTopTips3;
        this.f = viewGroup;
        this.g = vki;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HeaderTipScrollBehavior headerTipScrollBehavior = this.b;
        Function0<Unit> function0 = headerTipScrollBehavior.p;
        if (function0 != null) {
            function0.invoke();
        }
        Function0 function02 = this.g;
        ViewGroup viewGroup = this.f;
        View view = this.d;
        View view2 = this.e;
        Integer num = this.c;
        if (num != null && num.intValue() == 0) {
            HeaderTipScrollBehavior.c(headerTipScrollBehavior, view, view2);
            headerTipScrollBehavior.j = false;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
                viewGroup.setLayoutParams(layoutParams);
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int height = view2.getHeight();
        int height2 = view.getHeight();
        if (height <= 0) {
            viewGroup.removeView(view2);
        } else if (height == height2) {
            HeaderTipScrollBehavior.c(headerTipScrollBehavior, view, view2);
            if (function02 != null) {
                function02.invoke();
            }
        } else if (height2 > 0) {
            ObjectAnimator b = HeaderTipScrollBehavior.b(this.b, this.d, 1.0f, 0.0f, 133);
            ObjectAnimator b2 = HeaderTipScrollBehavior.b(this.b, this.e, 0.0f, 1.0f, 250);
            kg8.c("HeaderTipScrollBehavior", 3, new vu9(height2, height, view2));
            ValueAnimator ofInt = ValueAnimator.ofInt(height2, height);
            ofInt.setDuration(250L);
            ofInt.setInterpolator(HeaderTipScrollBehavior.u.getValue());
            ofInt.addUpdateListener(new zua(view, view2, headerTipScrollBehavior, 1));
            Intrinsics.checkNotNullExpressionValue(ofInt, "apply(...)");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new cv9(viewGroup));
            yu9 yu9 = new yu9(headerTipScrollBehavior, view, view2, function02);
            animatorSet.addListener(new bv9(yu9));
            animatorSet.addListener(new av9(yu9));
            animatorSet.playTogether(b, b2, ofInt);
            animatorSet.start();
        }
    }
}
