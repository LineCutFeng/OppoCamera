package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;

/* compiled from: GLMenuItem.java */
/* loaded from: classes10.dex */
public class mf8 extends wf8 {
    public static final int y;

    static {
        float f;
        if (ValueAnimator.areAnimatorsEnabled()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        y = (int) (f * 150.0f);
    }

    @Override // com.oplus.aiunit.vision.wf8, com.oplus.aiunit.vision.hg8
    public void G(uf8 uf8) {
        super.G(uf8);
    }

    @Override // com.oplus.aiunit.vision.wf8
    public void T(CharSequence charSequence) {
        throw null;
    }

    public Drawable X() {
        return null;
    }

    public boolean Y() {
        if (r() == 0) {
            return true;
        }
        return false;
    }
}
