package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.core.view.ViewGroupKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* compiled from: SeamlessTransitionAnimation.kt */
@SourceDebugExtension({"SMAP\nSeamlessTransitionAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeamlessTransitionAnimation.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/SeamlessTransitionAnimation$prepareOpenEnterAnimation$2\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,381:1\n1313#2,2:382\n*S KotlinDebug\n*F\n+ 1 SeamlessTransitionAnimation.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/SeamlessTransitionAnimation$prepareOpenEnterAnimation$2\n*L\n89#1:382,2\n*E\n"})
/* loaded from: classes8.dex */
public final class phj extends Animation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f8512a;
    public final /* synthetic */ thj b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public phj(float f, thj thj, Rect rect, Rect rect2, float f2, float f3) {
        this.f8512a = f;
        this.b = thj;
        this.c = rect;
        this.d = rect2;
        this.e = f2;
        this.f = f3;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        ViewGroup viewGroup;
        boolean z;
        Sequence<View> children;
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        float f2 = this.f8512a;
        float a2 = kw5.a(1.0f, f2, f, f2);
        thj thj = this.b;
        View view = thj.b;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        float f3 = 0.0f;
        if (!(viewGroup == null || (children = ViewGroupKt.getChildren(viewGroup)) == null)) {
            for (View view2 : children) {
                view2.setPivotX(0.0f);
                view2.setPivotY(0.0f);
                view2.setScaleX(a2);
                view2.setScaleY(a2);
            }
        }
        Rect f4 = thj.f(thj, this.c, this.d, f);
        thj.b.setLeftTopRightBottom(f4.left, f4.top, f4.right, f4.bottom);
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            float f5 = this.f;
            float f6 = this.e;
            f3 = kw5.a(f5, f6, f, f6);
        }
        thj.d(f3);
        thj.e(new Rect(0, 0, f4.width(), f4.height()));
    }
}
