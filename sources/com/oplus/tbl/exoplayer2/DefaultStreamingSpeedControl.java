package com.oplus.tbl.exoplayer2;

import com.oplus.tbl.exoplayer2.util.Log;

/* loaded from: classes11.dex */
public class DefaultStreamingSpeedControl {
    private static final float DEFAULT_FAST_SPEED = 1.2f;
    private static final int DEFAULT_FAST_THRESHOLD_US = 300000;
    private static final float DEFAULT_NORMAL_SPEED = 1.0f;
    private static final int DEFAULT_NORMAL_THRESHOLD_US = 200000;
    private static final String TAG = "DefaultStreamingSpeedControl";

    private float calculateSpeed(long j, float f) {
        int i = (j > 200000 ? 1 : (j == 200000 ? 0 : -1));
        if (i >= 0) {
            Log.d(TAG, "calculateSpeed: " + j);
        }
        if (i <= 0 && f != 1.0f) {
            return 1.0f;
        }
        if (j < 300000 || f != 1.0f) {
            return f;
        }
        return DEFAULT_FAST_SPEED;
    }

    public float getAdjustedPlaybackSpeed(long j, float f) {
        return calculateSpeed(j, f);
    }
}
