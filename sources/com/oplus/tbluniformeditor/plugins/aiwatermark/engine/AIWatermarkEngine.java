package com.oplus.tbluniformeditor.plugins.aiwatermark.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.yge;

/* loaded from: classes2.dex */
public class AIWatermarkEngine {
    private static final String TAG = e93.d("AIWatermarkEngine");
    private final AIWatermarkClient mAIWatermarkClient = new AIWatermarkClient();
    private final Context mContext;
    private boolean mIsInitialized;

    public AIWatermarkEngine(Context context) {
        this.mContext = context;
    }

    public Bitmap generateWatermarkBitmap(Bitmap bitmap, String str) {
        return this.mAIWatermarkClient.generateWatermarkBitmap(bitmap, str);
    }

    public void ifNeedInit() {
        if (!this.mIsInitialized) {
            init();
        }
    }

    public void init() {
        boolean z;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Context context = this.mContext;
            if (cj0.i() >= 40) {
                z = true;
            } else {
                z = false;
            }
            AILog.init(context, z);
            this.mAIWatermarkClient.init(this.mContext);
            this.mIsInitialized = true;
            cj0.c(TAG, "[init] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[init] error, "), TAG, null);
        }
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void release() {
        if (this.mIsInitialized) {
            try {
                this.mAIWatermarkClient.release();
                this.mIsInitialized = false;
            } catch (Exception e) {
                yge.b(e, new StringBuilder("[release] error, "), TAG, null);
            }
        }
    }
}
