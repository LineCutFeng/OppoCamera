package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: MagicEraserJob.java */
/* loaded from: classes10.dex */
public final class v2c implements f32 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w2c f11075a;

    public v2c(w2c w2c) {
        this.f11075a = w2c;
    }

    @Override // com.oplus.aiunit.vision.f32
    @Nullable
    public final Bitmap a(int i, int i2, @NonNull Bitmap.Config config) {
        w2c w2c = this.f11075a;
        if (i == w2c.c.getWidth() && i2 == w2c.c.getHeight()) {
            return w2c.c;
        }
        return null;
    }
}
