package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.gallery.business_lib.template.editor.widget.AlphaItemAnimator;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageSolutionViewBinder.kt */
/* loaded from: classes8.dex */
public final class dh4 extends AlphaItemAnimator {
    public static final Lazy<COUISpringInterpolator> m = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<COUISpringInterpolator> n = LazyKt.lazy(b.INSTANCE);

    /* compiled from: CollageSolutionViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<COUISpringInterpolator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUISpringInterpolator invoke() {
            return new COUISpringInterpolator(0.33d, 0.0d, 0.67d, 1.0f);
        }
    }

    /* compiled from: CollageSolutionViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<COUISpringInterpolator> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUISpringInterpolator invoke() {
            return new COUISpringInterpolator(0.3d, 0.0d, 0.1d, 1.0f);
        }
    }

    /* compiled from: CollageSolutionViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dh4 f3266a;
        public final /* synthetic */ AlphaItemAnimator.f b;
        public final /* synthetic */ ViewPropertyAnimator c;
        public final /* synthetic */ View d;

        public c(dh4 dh4, AlphaItemAnimator.f fVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3266a = dh4;
            this.b = fVar;
            this.c = viewPropertyAnimator;
            this.d = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.c.setListener(null);
            View view = this.d;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            AlphaItemAnimator.f fVar = this.b;
            RecyclerView.ViewHolder viewHolder = fVar.f13615a;
            dh4 dh4 = this.f3266a;
            dh4.dispatchChangeFinished(viewHolder, true);
            dh4.f13609a.remove(fVar.f13615a);
            dh4.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.f3266a.dispatchChangeStarting(this.b.f13615a, true);
        }
    }

    /* compiled from: CollageSolutionViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dh4 f3267a;
        public final /* synthetic */ AlphaItemAnimator.f b;
        public final /* synthetic */ ViewPropertyAnimator c;
        public final /* synthetic */ View d;

        public d(dh4 dh4, AlphaItemAnimator.f fVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3267a = dh4;
            this.b = fVar;
            this.c = viewPropertyAnimator;
            this.d = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            dh4 dh4 = this.f3267a;
            dh4.setSupportsChangeAnimations(false);
            this.c.setListener(null);
            View view = this.d;
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            AlphaItemAnimator.f fVar = this.b;
            dh4.dispatchChangeFinished(fVar.b, false);
            dh4.f13609a.remove(fVar.b);
            dh4.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.f3267a.dispatchChangeStarting(this.b.b, false);
        }
    }

    private final void c(RecyclerView.ViewHolder viewHolder, boolean z) {
        if (z) {
            viewHolder.itemView.animate().setInterpolator(n.getValue());
        } else {
            viewHolder.itemView.animate().setInterpolator(m.getValue());
        }
        endAnimation(viewHolder);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.AlphaItemAnimator
    public final void a(AlphaItemAnimator.f fVar) {
        View view;
        Intrinsics.checkNotNullParameter(fVar, "changeInfo");
        RecyclerView.ViewHolder viewHolder = fVar.f13615a;
        View view2 = null;
        if (viewHolder == null) {
            view = null;
        } else {
            view = viewHolder.itemView;
        }
        RecyclerView.ViewHolder viewHolder2 = fVar.b;
        if (viewHolder2 != null) {
            view2 = viewHolder2.itemView;
        }
        ArrayList<RecyclerView.ViewHolder> arrayList = this.f13609a;
        if (view != null) {
            ViewPropertyAnimator startDelay = view.animate().setDuration(300).setStartDelay(0);
            Intrinsics.checkNotNullExpressionValue(startDelay, "setStartDelay(...)");
            arrayList.add(fVar.f13615a);
            startDelay.translationX((float) (fVar.e - fVar.c));
            startDelay.translationY((float) (fVar.f - fVar.d));
            startDelay.alpha(0.0f).setListener(new c(this, fVar, startDelay, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            animate.setStartDelay(200);
            animate.setDuration(300);
            arrayList.add(fVar.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(300).alpha(1.0f).setListener(new d(this, fVar, animate, view2)).start();
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.AlphaItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "oldHolder");
        Intrinsics.checkNotNullParameter(viewHolder2, "newHolder");
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        c(viewHolder, true);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        c(viewHolder2, false);
        viewHolder2.itemView.setTranslationX(-((float) ((int) (((float) (i3 - i)) - translationX))));
        viewHolder2.itemView.setTranslationY(-((float) ((int) (((float) (i4 - i2)) - translationY))));
        viewHolder2.itemView.setAlpha(0.0f);
        this.b.add(new AlphaItemAnimator.f(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.AlphaItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        super.endAnimations();
        setSupportsChangeAnimations(false);
    }
}
