package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import androidx.annotation.WorkerThread;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.client.MaskContOurClient;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.ContourPoints;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public class AIContourClient {
    private static final String TAG = e93.d("AIContourClient");
    private MaskContOurClient mClient;

    private List<List<Point>> parseContourJson(String str) {
        return ((ContourPoints) new Gson().fromJson(str, (Class<Object>) ContourPoints.class)).getMaskContourPointList();
    }

    public List<List<Point>> detectContour(Bitmap bitmap, int i, int i2, int i3) {
        if (this.mClient == null) {
            cj0.f(TAG, "[detectContour] contourDetector is null, check whether init() is called", null);
            return Collections.emptyList();
        }
        try {
            Bitmap.Config config = bitmap.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ALPHA_8;
            if (config != config2) {
                bitmap = bitmap.copy(config2, false);
            }
            String process = this.mClient.process(bitmap, i, i2, i3);
            if (process == null) {
                cj0.f(TAG, "[detectContour] detect error, result is null", null);
                return Collections.emptyList();
            }
            List<List<Point>> parseContourJson = parseContourJson(process);
            if (parseContourJson != null) {
                return parseContourJson;
            }
            cj0.f(TAG, "[detectContour] parse jsonResult error, jsonResult:".concat(process), null);
            return Collections.emptyList();
        } catch (Exception e) {
            String str = TAG;
            cj0.f(str, "[detectContour] error, " + e.getMessage(), null);
            return Collections.emptyList();
        }
    }

    @WorkerThread
    public void init(Context context) {
        this.mClient = new MaskContOurClient(context);
    }

    @WorkerThread
    public void release() {
        MaskContOurClient maskContOurClient = this.mClient;
        if (maskContOurClient != null) {
            maskContOurClient.destroy();
            this.mClient = null;
        }
    }
}
