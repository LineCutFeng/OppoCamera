package com.oplus.tbluniformeditor.plugins.magiceliminate.engine;

import android.graphics.Bitmap;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.yge;
import java.util.List;

/* loaded from: classes3.dex */
public class MagicEliminateEngine {
    private static final String TAG = e93.d("MagicEliminateEngine");
    private final CvInpaintingClient mCvInpaintingClient = new CvInpaintingClient();
    private boolean mIsInitialized;

    public int doEliminate(@NonNull Bitmap bitmap, @NonNull List<PointF> list, float f) {
        try {
            int doInpainting = this.mCvInpaintingClient.doInpainting(bitmap, list, f);
            if (doInpainting != 0) {
                String str = TAG;
                cj0.f(str, "[doEliminate] error! resCode = " + doInpainting, null);
                return 1;
            }
            String str2 = TAG;
            cj0.c(str2, "[doEliminate] success! resCode = " + doInpainting);
            return 0;
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[doEliminate] failed: error: "), TAG, null);
            return 1;
        }
    }

    public void ifNeedInit() {
        if (!this.mIsInitialized) {
            init();
        }
    }

    public void init() {
        try {
            if (this.mCvInpaintingClient.init() == 0) {
                String str = TAG;
                cj0.c(str, "[init] CVInpainting version: " + this.mCvInpaintingClient.getVersion());
                cj0.c(str, "[init] CVInpainting model version: " + this.mCvInpaintingClient.getModelVersion());
                this.mIsInitialized = true;
            }
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[init] error, "), TAG, null);
        }
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void release() {
        try {
            this.mCvInpaintingClient.release();
            this.mIsInitialized = false;
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[release] error: "), TAG, null);
        }
    }
}
