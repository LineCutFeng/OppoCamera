package com.oplus.aiunit.vision;

import android.animation.ArgbEvaluator;
import android.graphics.Rect;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class gvm implements ov0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArgbEvaluator f4809a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ nya d;
    public final /* synthetic */ TransitionSection e;

    public /* synthetic */ gvm(ArgbEvaluator argbEvaluator, int i, int i2, nya nya, TransitionSection transitionSection) {
        this.f4809a = argbEvaluator;
        this.b = i;
        this.c = i2;
        this.d = nya;
        this.e = transitionSection;
    }

    @Override // com.oplus.aiunit.vision.ov0
    public final void a(Rect rect, float f) {
        ClipBoundTransitionView clipBoundTransitionView;
        doj doj = TransitionSection.y;
        ArgbEvaluator argbEvaluator = this.f4809a;
        Intrinsics.checkNotNullParameter(argbEvaluator, "$argbEvaluator");
        TransitionSection transitionSection = this.e;
        Intrinsics.checkNotNullParameter(transitionSection, "this$0");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Object evaluate = argbEvaluator.evaluate(f, Integer.valueOf(this.b), Integer.valueOf(this.c));
        Intrinsics.checkNotNull(evaluate, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) evaluate).intValue();
        nya nya = this.d;
        if (!(nya == null || (clipBoundTransitionView = nya.f7835a) == null)) {
            clipBoundTransitionView.setBackgroundColor(intValue);
        }
        for (voa voa : transitionSection.x.values()) {
            voa.a(rect);
        }
    }
}
