package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ExpandItemAnimator;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ViewHolderStateOperator;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExpandItemAnimator.kt */
/* loaded from: classes8.dex */
public final class pe7 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f8464a;
    public final /* synthetic */ ExpandItemAnimator b;
    public final /* synthetic */ ViewHolderStateOperator c;

    public pe7(ViewPropertyAnimator viewPropertyAnimator, ExpandItemAnimator expandItemAnimator, ViewHolderStateOperator viewHolderStateOperator) {
        this.f8464a = viewPropertyAnimator;
        this.b = expandItemAnimator;
        this.c = viewHolderStateOperator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "anim");
        ViewPropertyAnimator viewPropertyAnimator = this.f8464a;
        viewPropertyAnimator.setListener(null);
        viewPropertyAnimator.setUpdateListener(null);
        animator.removeAllListeners();
        ExpandItemAnimator expandItemAnimator = this.b;
        ArrayList<ViewHolderStateOperator> arrayList = expandItemAnimator.d;
        ViewHolderStateOperator viewHolderStateOperator = this.c;
        arrayList.remove(viewHolderStateOperator);
        viewHolderStateOperator.c();
        expandItemAnimator.dispatchAnimationFinished(viewHolderStateOperator.f13491a);
        if (!expandItemAnimator.isRunning()) {
            expandItemAnimator.dispatchAnimationsFinished();
            Function0<Unit> function0 = expandItemAnimator.e;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
