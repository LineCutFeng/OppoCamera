package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.core.view.ViewGroupKt;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* compiled from: SeamlessTransitionAnimation.kt */
@SourceDebugExtension({"SMAP\nSeamlessTransitionAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeamlessTransitionAnimation.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/SeamlessTransitionAnimation$prepareCloseExitAnimation$2\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,381:1\n1313#2,2:382\n*S KotlinDebug\n*F\n+ 1 SeamlessTransitionAnimation.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/SeamlessTransitionAnimation$prepareCloseExitAnimation$2\n*L\n196#1:382,2\n*E\n"})
/* loaded from: classes8.dex */
public final class mhj extends Animation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f7190a;
    public final /* synthetic */ thj b;
    public final /* synthetic */ TriggerViewRectGetter c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ Rect e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float g;

    public mhj(float f, thj thj, TriggerViewRectGetter triggerViewRectGetter, Rect rect, Rect rect2, float f2, float f3) {
        this.f7190a = f;
        this.b = thj;
        this.c = triggerViewRectGetter;
        this.d = rect;
        this.e = rect2;
        this.f = f2;
        this.g = f3;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        ViewGroup viewGroup;
        Sequence<View> children;
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        float a2 = kw5.a(this.f7190a, 1.0f, f, 1.0f);
        thj thj = this.b;
        View view = thj.b;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (!(viewGroup == null || (children = ViewGroupKt.getChildren(viewGroup)) == null)) {
            for (View view2 : children) {
                view2.setPivotX(0.0f);
                view2.setPivotY(0.0f);
                view2.setScaleX(a2);
                view2.setScaleY(a2);
            }
        }
        Rect rect = new Rect();
        this.c.getTriggerViewRect(rect);
        int i = rect.left;
        Rect rect2 = this.d;
        if (i == 0 && rect.top == 0) {
            rect.set(rect2);
        } else {
            rect2.set(rect);
        }
        if (!(rect.left == 0 && rect.right == 0 && rect.top == 0 && rect.bottom == 0)) {
            Rect f2 = thj.f(thj, this.e, rect, f);
            thj.b.setLeftTopRightBottom(f2.left, f2.top, f2.right, f2.bottom);
            float f3 = this.f;
            thj.d(f3 - ((f3 - this.g) * f));
            thj.e(new Rect(0, 0, f2.width(), f2.height()));
        }
    }
}
