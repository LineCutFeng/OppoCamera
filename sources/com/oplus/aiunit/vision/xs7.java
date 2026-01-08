package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.support.appcompat.R$dimen;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FeedbackAnimatorHelper.kt */
@SourceDebugExtension({"SMAP\nFeedbackAnimatorHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackAnimatorHelper.kt\ncom/oplus/gallery/foundation/ui/helper/FeedbackAnimatorHelper\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,419:1\n54#2:420\n95#2,14:421\n*S KotlinDebug\n*F\n+ 1 FeedbackAnimatorHelper.kt\ncom/oplus/gallery/foundation/ui/helper/FeedbackAnimatorHelper\n*L\n148#1:420\n148#1:421,14\n*E\n"})
/* loaded from: classes9.dex */
public final class xs7 {

    /* renamed from: a  reason: collision with root package name */
    public final psl f12246a;
    public final int b;
    public ValueAnimator c;
    public float d;
    public float e;
    public float f;
    public float g;
    public int h;
    public int i;
    public final COUIMoveEaseInterpolator j;
    public final COUIInEaseInterpolator k;
    public float l;
    public float m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public final boolean r;
    public boolean s;
    public a t;
    public boolean u;

    /* compiled from: FeedbackAnimatorHelper.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void b(float f);
    }

    public xs7(psl psl, int i) {
        Intrinsics.checkNotNullParameter(psl, "holder");
        this.f12246a = psl;
        this.b = i;
        this.d = 1.0f;
        this.h = -1;
        this.i = -1;
        this.j = new COUIMoveEaseInterpolator();
        this.k = new COUIInEaseInterpolator();
        this.l = 0.92f;
        this.m = 1.0f;
        this.r = true;
        this.s = true;
        TypedValue typedValue = new TypedValue();
        psl.getContext().getResources().getValue(R$dimen.button_fill_alpha, typedValue, true);
        this.n = typedValue.getFloat();
        psl.getContext().getResources().getValue(R$dimen.coui_button_press_black_alpha, typedValue, true);
        this.o = typedValue.getFloat();
        int dimensionPixelOffset = psl.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_width);
        int dimensionPixelOffset2 = psl.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_height);
        int dimensionPixelOffset3 = psl.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_min_end_value_size);
        this.p = (float) (dimensionPixelOffset * dimensionPixelOffset2);
        this.q = (float) (dimensionPixelOffset3 * dimensionPixelOffset3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x010a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r15) {
        /*
        // Method dump skipped, instructions count: 299
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xs7.a(boolean):void");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public xs7(View view, int i) {
        this(new emn(view), i);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
