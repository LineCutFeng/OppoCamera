package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.annotation.NonNull;

/* compiled from: MosaicSheet.java */
/* loaded from: classes10.dex */
public final class v6d extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fm6 f11112a;
    public final /* synthetic */ q6d b;

    public v6d(q6d q6d, fm6 fm6) {
        this.b = q6d;
        this.f11112a = fm6;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.b.Z = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        q6d q6d = this.b;
        if (!q6d.h0) {
            fm6 fm6 = q6d.i0;
            if (fm6.R) {
                if (fm6.o0.f != null) {
                    z = true;
                } else {
                    z = false;
                }
                fm6 fm62 = this.f11112a;
                if (z) {
                    q6d.Z = null;
                    q6d.g0(q6d, fm62);
                    return;
                }
                q6d.e.j.e(0);
                fm62.A0();
                q6d.Z = new t6d(this, fm62);
                q6d.v.sendEmptyMessageDelayed(1, 2000);
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NonNull Animator animator) {
        StringBuilder sb = new StringBuilder("onAnimationRepeat hasRunOneTimes=");
        q6d q6d = this.b;
        d3c.a(sb, q6d.d0, "MosaicSheet", null);
        int i = q6d.d0;
        if (i <= 0) {
            q6d.d0 = i + 1;
            boolean z = q6d.a0;
            fm6 fm6 = this.f11112a;
            if (z) {
                q6d.Z = new u6d(this, fm6);
            } else {
                q6d.g0(q6d, fm6);
            }
        }
    }
}
