package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.oplus.gallery.basebiz.R$dimen;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RVDragSortAnimationHelper.kt */
@SourceDebugExtension({"SMAP\nRVDragSortAnimationHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RVDragSortAnimationHelper.kt\ncom/oplus/gallery/business_lib/drag/RVDragSortAnimationHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,310:1\n215#2,2:311\n379#3,2:313\n*S KotlinDebug\n*F\n+ 1 RVDragSortAnimationHelper.kt\ncom/oplus/gallery/business_lib/drag/RVDragSortAnimationHelper\n*L\n134#1:311,2\n217#1:313,2\n*E\n"})
/* loaded from: classes8.dex */
public final class gei {
    public static final Interpolator k;
    public static final Interpolator l;
    public static final Interpolator m;
    public static final Interpolator n;

    /* renamed from: a */
    public AnimatorSet f4553a;
    public ObjectAnimator b;
    public ObjectAnimator c;
    public ObjectAnimator d;
    public AnimatorSet e;
    public ObjectAnimator f;
    public ObjectAnimator g;
    public ObjectAnimator h;
    public final HashMap<View, AnimatorSet> i = new HashMap<>();
    public float j;

    /* compiled from: RVDragSortAnimationHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Animator.AnimatorListener {

        /* renamed from: a */
        public final /* synthetic */ Function0<Unit> f4554a;

        public a(Function0<Unit> function0) {
            this.f4554a = function0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            Function0<Unit> function0 = this.f4554a;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }
    }

    /* compiled from: RVDragSortAnimationHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a */
        public final /* synthetic */ View f4555a;

        public b(View view) {
            this.f4555a = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            View view = this.f4555a;
            view.setVisibility(8);
            view.setAlpha(1.0f);
            view.animate().setListener(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }
    }

    /* compiled from: RVDragSortAnimationHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a */
        public final /* synthetic */ View f4556a;

        public c(View view) {
            this.f4556a = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.f4556a.setAlpha(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }
    }

    static {
        Interpolator create = PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        k = create;
        Interpolator create2 = PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(create2, "create(...)");
        l = create2;
        Interpolator create3 = PathInterpolatorCompat.create(0.17f, 0.17f, 0.83f, 0.83f);
        Intrinsics.checkNotNullExpressionValue(create3, "create(...)");
        m = create3;
        Interpolator create4 = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(create4, "create(...)");
        n = create4;
    }

    public gei() {
        TypedValue typedValue = new TypedValue();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getResources().getValue(R$dimen.view_item_scale, typedValue, true);
        this.j = typedValue.getFloat();
    }

    public static void a(RelativeLayout relativeLayout) {
        if (relativeLayout != null) {
            relativeLayout.animate().alpha(0.3f).setDuration(150).setListener(new eei(relativeLayout));
        }
    }

    public static ObjectAnimator b(View view, String str, float f, float f2, long j, Interpolator interpolator, Function0 function0) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, str, f, f2);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(interpolator);
        ofFloat.addListener(new a(function0));
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    public static void d(View view) {
        if (view != null) {
            view.setAlpha(1.0f);
            view.animate().alpha(0.0f).setDuration(150).setListener(new b(view));
        }
    }

    public static void e(View view) {
        if (view != null) {
            view.setAlpha(0.0f);
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(150).setListener(new c(view));
        }
    }
}
