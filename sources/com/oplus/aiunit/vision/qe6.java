package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EditorBaseUIController.java */
/* loaded from: classes11.dex */
public final class qe6 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f8942a;
    public final /* synthetic */ List b;
    public final /* synthetic */ List c;
    public final /* synthetic */ te6 d;

    public qe6(ml6 ml6, ViewGroup viewGroup, ArrayList arrayList, ArrayList arrayList2) {
        this.d = ml6;
        this.f8942a = viewGroup;
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.d.getClass();
        te6.q(this.f8942a, 1.0f, this.b, this.c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.getClass();
        te6.q(this.f8942a, 0.0f, this.b, this.c);
    }
}
