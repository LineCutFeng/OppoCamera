package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.Log;
import com.cvimage.cvinpainting.CvInpaintingJNILib;
import java.util.List;

/* compiled from: CvInpainting.java */
/* loaded from: classes5.dex */
public final class a25 {
    public final int[] b = {-1};

    /* renamed from: a  reason: collision with root package name */
    public long f1758a = -1;

    public final int a(Bitmap bitmap, List<PointF> list, float f) {
        int i;
        if (this.f1758a < 0) {
            Log.e("CV_INPAINTING", "Inpainting has not been init!");
            i = -2;
        } else {
            if (bitmap.isRecycled()) {
                Log.e("CV_INPAINTING", "Bitmap has been recycled!\n");
            } else if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
                Log.e("CV_INPAINTING", "Invalid pixel format!");
                i = -6;
            } else if (!bitmap.isMutable()) {
                Log.e("CV_INPAINTING", "bitmap not mutable!");
            } else if (bitmap.getWidth() > 4096 || bitmap.getHeight() > 4096) {
                Log.e("CV_INPAINTING", "bitmap resolution beyond 4096!");
            } else if (list.size() < 2) {
                Log.e("CV_INPAINTING", "Empty point list!");
            } else if (f < 1.0f) {
                Log.e("CV_INPAINTING", "Radius must above 1!");
            } else {
                i = 0;
            }
            i = -1;
        }
        if (i != 0) {
            return i;
        }
        int[] iArr = new int[list.size() * 2];
        iArr[0] = (int) list.get(0).x;
        iArr[1] = (int) list.get(0).y;
        int i2 = 1;
        for (int i3 = 1; i3 < list.size(); i3++) {
            int i4 = i2 * 2;
            if (Math.abs(((float) iArr[i4 - 2]) - list.get(i3).x) > 3.0f || Math.abs(((float) iArr[i4 - 1]) - list.get(i3).y) > 3.0f) {
                i2++;
                int i5 = i2 * 2;
                iArr[i5 - 2] = (int) list.get(i3).x;
                iArr[i5 - 1] = (int) list.get(i3).y;
            }
        }
        if (i2 < 2) {
            Log.e("CV_INPAINTING", "Inpainting need more point!");
        }
        if (i2 < 2) {
            return -1;
        }
        int doInpainting = CvInpaintingJNILib.doInpainting(bitmap, iArr, i2, (int) f, this.f1758a);
        if (doInpainting != 0) {
            Log.e("CV_INPAINTING", "Do inpainting fail, error code " + doInpainting);
        }
        return doInpainting;
    }
}
