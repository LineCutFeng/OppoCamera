package com.oplus.tbluniformeditor.plugins.aiwatermark.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.client.ImplicitWaterMaskClient;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.result.picture.ImplicitWaterMaskItem;
import com.oplus.aiunit.vision.yge;

/* loaded from: classes2.dex */
public class AIWatermarkClient {
    private static final String TAG = e93.d("AIWatermarkClient");
    private static final int WATER_MARK_POSITION_X = 0;
    private static final int WATER_MARK_POSITION_Y = 0;
    private ImplicitWaterMaskClient mDetector;

    public Bitmap generateWatermarkBitmap(Bitmap bitmap, String str) {
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.mDetector == null) {
                cj0.f(TAG, "[generateWatermarkBitmap] waterMaskDetector is null, check whether init() is called", null);
                return null;
            }
            Bitmap process = this.mDetector.process(bitmap, new ImplicitWaterMaskItem(str, String.valueOf(0), String.valueOf(0), String.valueOf(bitmap.getWidth()), String.valueOf(bitmap.getHeight())));
            String str2 = TAG;
            cj0.c(str2, "[generateWatermarkBitmap] end, cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            return process;
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[generateWatermarkBitmap] error, "), TAG, null);
            return null;
        }
    }

    @WorkerThread
    public void init(Context context) {
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.mDetector = new ImplicitWaterMaskClient(context);
            String str = TAG;
            cj0.c(str, "[init] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[init] error, "), TAG, null);
        }
    }

    public void release() {
        ImplicitWaterMaskClient implicitWaterMaskClient = this.mDetector;
        if (implicitWaterMaskClient != null) {
            implicitWaterMaskClient.stop();
            this.mDetector = null;
        }
    }
}
