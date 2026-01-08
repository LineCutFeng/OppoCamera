package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.g19;

/* compiled from: GifBitmapProvider.java */
/* loaded from: classes10.dex */
public final class w09 implements g19.a {

    /* renamed from: a  reason: collision with root package name */
    public final t42 f11506a;

    public w09(d2c d2c) {
        this.f11506a = d2c;
    }

    @Override // com.oplus.aiunit.vision.g19.a
    @NonNull
    public final byte[] a(int i) {
        return new byte[i];
    }

    @Override // com.oplus.aiunit.vision.g19.a
    @NonNull
    public final Bitmap c(int i, int i2, @NonNull Bitmap.Config config) {
        return this.f11506a.b(i, i2, config);
    }

    @Override // com.oplus.aiunit.vision.g19.a
    public final void d(@NonNull Bitmap bitmap) {
        this.f11506a.a(bitmap);
    }

    @Override // com.oplus.aiunit.vision.g19.a
    @NonNull
    public final int[] e(int i) {
        return new int[i];
    }

    @Override // com.oplus.aiunit.vision.g19.a
    public final void b() {
    }

    @Override // com.oplus.aiunit.vision.g19.a
    public final void release() {
    }
}
