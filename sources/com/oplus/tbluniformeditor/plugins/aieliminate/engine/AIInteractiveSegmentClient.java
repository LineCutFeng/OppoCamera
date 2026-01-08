package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.oplus.aiunit.eraser.client.ImageInteractiveSegClient;
import com.oplus.aiunit.eraser.data.ImageInteractiveSegmentationResult;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.yge;

/* loaded from: classes12.dex */
public class AIInteractiveSegmentClient {
    private static final String TAG = e93.d("AIInteractiveSegmentClient");
    private final ImageInteractiveSegClient mClient;

    public AIInteractiveSegmentClient(Context context) {
        this.mClient = new ImageInteractiveSegClient(context);
    }

    public Bitmap detect(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmap3;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ImageInteractiveSegmentationResult process = this.mClient.process(bitmap, bitmap2);
            if (process != null) {
                bitmap3 = process.getOutMask();
                cj0.c(TAG, "[detect] resultCode: " + process.getCode());
            } else {
                bitmap3 = null;
            }
            cj0.c(TAG, "[detect] resultMask: " + bitmap3 + ", cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            return bitmap3;
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[detect] error, "), TAG, null);
            return null;
        }
    }

    public void release() {
        this.mClient.destroy();
    }
}
