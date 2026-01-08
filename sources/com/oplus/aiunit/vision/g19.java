package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: GifDecoder.java */
/* loaded from: classes10.dex */
public interface g19 {

    /* compiled from: GifDecoder.java */
    /* loaded from: classes10.dex */
    public interface a {
        @NonNull
        byte[] a(int i);

        void b();

        @NonNull
        Bitmap c(int i, int i2, @NonNull Bitmap.Config config);

        void d(@NonNull Bitmap bitmap);

        @NonNull
        int[] e(int i);

        void release();
    }

    int a();

    @Nullable
    Bitmap b();

    void clear();

    void d();

    int e();

    int f();
}
