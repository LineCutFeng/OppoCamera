package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;

/* compiled from: LruPoolStrategy.java */
/* loaded from: classes10.dex */
public abstract class g2c {

    /* renamed from: a  reason: collision with root package name */
    public final float f4395a;

    public g2c(float f) {
        this.f4395a = f;
    }

    @Nullable
    public abstract Bitmap a(int i, int i2, Bitmap.Config config);

    public abstract String b(Bitmap bitmap);

    public abstract boolean c(Bitmap bitmap);

    @Nullable
    public abstract Bitmap d();
}
