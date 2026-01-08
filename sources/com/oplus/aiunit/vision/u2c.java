package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Locale;

/* compiled from: MagicEraserJob.java */
/* loaded from: classes10.dex */
public final class u2c implements f32 {
    @Override // com.oplus.aiunit.vision.f32
    @Nullable
    public final Bitmap a(int i, int i2, @NonNull Bitmap.Config config) {
        kg8.d("MagicEraserJob", String.format(Locale.ENGLISH, "createAFitTextureEraseBitmap,magic width: %d, height: %d", Integer.valueOf(i), Integer.valueOf(i2)));
        return w42.f(i, i2, config);
    }
}
