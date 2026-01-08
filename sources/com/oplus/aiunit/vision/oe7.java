package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ExpandItemAnimator;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ViewHolderStateOperator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class oe7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8010a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oe7(Object obj, int i) {
        this.f8010a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f8010a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ViewHolderStateOperator viewHolderStateOperator = (ViewHolderStateOperator) obj;
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = ExpandItemAnimator.f;
                Intrinsics.checkNotNullParameter(viewHolderStateOperator, "$vhState");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                viewHolderStateOperator.f13491a.itemView.invalidateOutline();
                return;
            default:
                Function0 function0 = (Function0) obj;
                COUISpringInterpolator cOUISpringInterpolator = r1m.u;
                Intrinsics.checkNotNullParameter(function0, "$updateAnimatedLayoutInfo");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                function0.invoke();
                return;
        }
    }
}
