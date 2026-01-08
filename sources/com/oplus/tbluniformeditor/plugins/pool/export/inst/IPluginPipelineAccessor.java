package com.oplus.tbluniformeditor.plugins.pool.export.inst;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public interface IPluginPipelineAccessor {
    int allocate(int i, int i2, int i3);

    Bitmap allocate(int i, int i2, @NonNull Bitmap.Config config);

    void reuse(int i);

    void reuse(@NonNull Bitmap bitmap);

    @NonNull
    Bitmap toBitmap(int i);

    int toTexture(@NonNull Bitmap bitmap);
}
