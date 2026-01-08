package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;

/* compiled from: TiledScreenNail.java */
/* loaded from: classes10.dex */
public final class g9m implements egj {

    /* renamed from: a  reason: collision with root package name */
    public long f4483a;

    static {
        ValueAnimator.areAnimatorsEnabled();
    }

    @Override // com.oplus.aiunit.vision.egj
    public final void a(uf8 uf8, int i, int i2, int i3, int i4) {
        if (this.f4483a == -1) {
            this.f4483a = -2;
        }
        uf8.L((float) i, (float) i2, (float) i3, (float) i4, 0);
    }

    @Override // com.oplus.aiunit.vision.egj
    public final void b(uf8 uf8, RectF rectF, RectF rectF2) {
        uf8.L(rectF2.left, rectF2.top, rectF2.width(), rectF2.height(), 0);
    }

    @Override // com.oplus.aiunit.vision.egj
    public final Bitmap getBitmap() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.egj
    public final int getHeight() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.egj
    public final int getWidth() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.egj
    public final void c() {
    }

    @Override // com.oplus.aiunit.vision.egj
    public final void recycle() {
    }
}
