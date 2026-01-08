package com.oplus.tbluniformeditor.plugins.magiceliminate.engine;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.Log;
import com.cvimage.cvinpainting.CvInpaintingJNILib;
import com.oplus.aiunit.vision.a25;
import java.util.List;

/* loaded from: classes3.dex */
public class CvInpaintingClient {
    private final a25 mCvInpainting = new a25();

    public int doInpainting(Bitmap bitmap, List<PointF> list, float f) {
        return this.mCvInpainting.a(bitmap, list, f);
    }

    public String getModelVersion() {
        return CvInpaintingJNILib.getSDKVersion();
    }

    public String getVersion() {
        this.mCvInpainting.getClass();
        return "1.6.2";
    }

    public int init() {
        a25 a25 = this.mCvInpainting;
        if (a25.f1758a != -1) {
            Log.w("CV_INPAINTING", "Inpainting has been init!");
            return 0;
        }
        int[] iArr = a25.b;
        a25.f1758a = CvInpaintingJNILib.initCvInpaintingFromBuffer(iArr);
        return iArr[0];
    }

    public void release() {
        a25 a25 = this.mCvInpainting;
        long j = a25.f1758a;
        if (j == -1) {
            Log.w("CV_INPAINTING", "Inpainting has not been init!");
            return;
        }
        CvInpaintingJNILib.release(j);
        a25.f1758a = -1;
    }

    public void setDebug() {
        this.mCvInpainting.getClass();
        CvInpaintingJNILib.setDebug();
    }
}
