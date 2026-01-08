package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.xs7;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 FeedbackAnimatorHelper.kt\ncom/oplus/gallery/foundation/ui/helper/FeedbackAnimatorHelper\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n96#3:139\n149#4,2:140\n97#5:142\n*E\n"})
/* loaded from: classes9.dex */
public final class ys7 implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xs7 f12694a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public ys7(xs7 xs7, float f, float f2, float f3) {
        this.f12694a = xs7;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        boolean z;
        xs7 xs7 = this.f12694a;
        if (xs7.u) {
            StringBuilder sb = new StringBuilder("stopAnim:");
            float f = this.b;
            sb.append(f);
            sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            float f2 = this.c;
            sb.append(f2);
            sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            float f3 = this.d;
            sb.append(f3);
            kg8.e("FeedbackAnimatorHelper", sb.toString(), null);
            xs7.m = f;
            xs7.e = f2;
            xs7.d = f3;
            boolean z2 = xs7.r;
            psl psl = xs7.f12246a;
            if (z2) {
                float coerceAtLeast = RangesKt.coerceAtLeast(xs7.l, RangesKt.coerceAtMost(1.0f, f));
                psl.d(coerceAtLeast);
                psl.e(coerceAtLeast);
                psl.invalidate();
            }
            if (xs7.s) {
                float f4 = xs7.e;
                if (f4 == psl.c()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && xs7.b != 1) {
                    psl.b(f4);
                }
            }
            xs7.a aVar = xs7.t;
            if (aVar != null) {
                aVar.b(1.0f);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
