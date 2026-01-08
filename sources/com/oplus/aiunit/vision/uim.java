package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.coui.appcompat.toolbar.COUIToolbar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ToolbarFadeInFadeOutAnimator.kt */
@SourceDebugExtension({"SMAP\nToolbarFadeInFadeOutAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ToolbarFadeInFadeOutAnimator.kt\ncom/oplus/gallery/basebiz/uikit/animation/ToolbarFadeInFadeOutAnimator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1855#2,2:81\n*S KotlinDebug\n*F\n+ 1 ToolbarFadeInFadeOutAnimator.kt\ncom/oplus/gallery/basebiz/uikit/animation/ToolbarFadeInFadeOutAnimator\n*L\n63#1:81,2\n*E\n"})
/* loaded from: classes8.dex */
public final class uim {

    /* renamed from: a  reason: collision with root package name */
    public a f10829a;
    public boolean b = true;
    public final AnimatorSet c;

    /* compiled from: ToolbarFadeInFadeOutAnimator.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void M();
    }

    /* compiled from: ToolbarFadeInFadeOutAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ uim f10830a;

        public b(uim uim) {
            this.f10830a = uim;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            a aVar = this.f10830a.f10829a;
            if (aVar != null) {
                aVar.M();
            }
        }
    }

    public uim(COUIToolbar cOUIToolbar) {
        Intrinsics.checkNotNullParameter(cOUIToolbar, "toolbar");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(160L);
        animatorSet.setInterpolator(new LinearInterpolator());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cOUIToolbar, View.ALPHA, 1.0f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cOUIToolbar, View.ALPHA, 0.0f, 1.0f);
        ofFloat.addListener(new b(this));
        animatorSet.play(ofFloat).before(ofFloat2);
        this.c = animatorSet;
    }

    public final void a() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
    }

    public final void b() {
        this.c.start();
    }
}
