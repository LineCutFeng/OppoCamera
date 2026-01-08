package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.xs7;

/* compiled from: EditorPressAnimation.kt */
/* loaded from: classes8.dex */
public final class go6 implements zia, xs7.a {

    /* renamed from: a  reason: collision with root package name */
    public View f4676a;
    public xs7 b;
    public ry0 c;

    @Override // com.oplus.aiunit.vision.xs7.a
    public final void b(float f) {
        ry0 ry0 = this.c;
        if (ry0 != null) {
            ry0.a(f);
        }
    }

    @Override // com.oplus.aiunit.vision.zia
    public final void e() {
        xs7 xs7 = this.b;
        if (xs7 != null) {
            xs7.a(true);
        }
    }

    @Override // com.oplus.aiunit.vision.zia
    public final void f(ry0 ry0) {
        this.c = ry0;
    }

    @Override // com.oplus.aiunit.vision.zia
    public final void j(View view) {
        this.f4676a = view;
        if (view != null) {
            xs7 xs7 = new xs7(view, 0);
            xs7.t = this;
            xs7.s = false;
            this.b = xs7;
        }
    }

    @Override // com.oplus.aiunit.vision.zia
    public final void l() {
        xs7 xs7 = this.b;
        if (xs7 != null) {
            xs7.a(false);
        }
    }

    @Override // com.oplus.aiunit.vision.qz9
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ValueAnimator valueAnimator;
        xs7 xs7 = this.b;
        if (xs7 != null) {
            boolean z = true;
            xs7.u = true;
            ValueAnimator valueAnimator2 = xs7.c;
            if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                z = false;
            }
            if (z && (valueAnimator = xs7.c) != null) {
                valueAnimator.cancel();
            }
        }
    }
}
