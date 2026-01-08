package com.oplus.gallery.concisephotopage.ui.section.masktips.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.ap4;
import com.oplus.gallery.concisephotopage.ui.section.masktips.activity.ConciseMaskTipsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConciseMaskTipsActivity.kt */
/* loaded from: classes8.dex */
public final class a extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConciseMaskTipsActivity f13895a;
    public final /* synthetic */ Function0<Unit> b;

    public a(ConciseMaskTipsActivity conciseMaskTipsActivity, ap4 ap4) {
        this.f13895a = conciseMaskTipsActivity;
        this.b = ap4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f13895a.P = ConciseMaskTipsActivity.b.HIDED;
        this.b.invoke();
    }
}
