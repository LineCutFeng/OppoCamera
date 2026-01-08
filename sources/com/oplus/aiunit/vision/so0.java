package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class so0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10012a;
    public final /* synthetic */ Object b;

    public /* synthetic */ so0(Object obj, int i) {
        this.f10012a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f10012a;
        Object obj = this.b;
        switch (i) {
            case 0:
                uo0 uo0 = (uo0) obj;
                Intrinsics.checkNotNullParameter(uo0, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                uo0.i().setScaleX(1.0f);
                uo0.i().setScaleY(1.0f);
                return;
            case 1:
                View view = (View) obj;
                int i2 = vye.A;
                Intrinsics.checkNotNullParameter(view, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
                view.setLayoutParams(layoutParams);
                return;
            case 2:
                EditorMenuItemView editorMenuItemView = (EditorMenuItemView) obj;
                int i3 = EditorMenuItemView.k0;
                Intrinsics.checkNotNullParameter(editorMenuItemView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                editorMenuItemView.setProgress(((Float) animatedValue2).floatValue());
                return;
            default:
                Function1 function1 = (Function1) obj;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                Intrinsics.checkNotNullParameter(valueAnimator, "p0");
                function1.invoke(valueAnimator);
                return;
        }
    }
}
