package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: GLSplitMenuItem.java */
/* loaded from: classes10.dex */
public final class vf8 extends mf8 {
    public static final a A = new a();
    public pnb z;

    /* compiled from: GLSplitMenuItem.java */
    /* loaded from: classes10.dex */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    @Override // com.oplus.aiunit.vision.wf8, com.oplus.aiunit.vision.hg8
    public final void A(int i, int i2) {
        View.MeasureSpec.getSize(i);
        View.MeasureSpec.getSize(i2);
        throw null;
    }

    @Override // com.oplus.aiunit.vision.mf8, com.oplus.aiunit.vision.wf8, com.oplus.aiunit.vision.hg8
    public final void G(uf8 uf8) {
        uf8.l(-1);
        throw null;
    }

    @Override // com.oplus.aiunit.vision.mf8, com.oplus.aiunit.vision.wf8
    public final void T(CharSequence charSequence) {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.mf8
    public final Drawable X() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.mf8
    public final boolean Y() {
        if (r() == 0) {
            return true;
        }
        return false;
    }

    public final void Z(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        Rect rect = this.f5052a;
        if (z) {
            i2 = rect.bottom;
        } else {
            i2 = rect.top;
        }
        if (z) {
            i3 = rect.top;
        } else {
            i3 = rect.bottom;
        }
        pnb pnb = new pnb(i2, i3, mf8.y);
        int i5 = rect.left;
        long j = pnb.f6952a;
        if (j == -2) {
            i4 = i3;
        } else {
            i4 = pnb.h;
        }
        int i6 = rect.right;
        if (j != -2) {
            i3 = pnb.h;
        }
        rect.set(i5, i4, i6, rect.height() + i3);
        pnb.b = A;
        if (z) {
            pnb.c = (long) i;
        }
        this.z = pnb;
    }

    @Override // com.oplus.aiunit.vision.wf8, com.oplus.aiunit.vision.hg8
    public final void z(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            synchronized (this) {
                throw null;
            }
        }
    }
}
