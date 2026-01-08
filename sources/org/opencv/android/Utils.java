package org.opencv.android;

import android.graphics.Bitmap;
import org.opencv.core.Mat;

/* loaded from: classes3.dex */
public class Utils {
    public static void a(Bitmap bitmap, Mat mat) {
        nBitmapToMat2(bitmap, mat.f16381a, false);
    }

    private static native void nBitmapToMat2(Bitmap bitmap, long j, boolean z);

    private static native void nMatToBitmap2(long j, Bitmap bitmap, boolean z);
}
