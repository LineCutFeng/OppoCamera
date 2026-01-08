package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: BitmapPoolAdapter.java */
/* loaded from: classes5.dex */
public class v42 implements u42 {
    @Override // com.oplus.aiunit.vision.u42
    public void a(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.oplus.aiunit.vision.u42
    @NonNull
    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.oplus.aiunit.vision.u42
    @NonNull
    public final Bitmap e(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.oplus.aiunit.vision.u42
    public final void d() {
    }

    @Override // com.oplus.aiunit.vision.u42
    public final void c(int i) {
    }
}
