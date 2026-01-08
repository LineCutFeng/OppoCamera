package com.oplus.faceapi.evaluate;

import com.oplus.facedetectionapi.model.FaceInfo;

/* loaded from: classes5.dex */
public class FaceEvaluation {
    private static final boolean DEBUG = true;
    private static final String TAG = "FaceEvaluation";

    public static float getFaceQuality(FaceInfo faceInfo, int i, int i2, int i3, float f) {
        float max = Math.max(((float) faceInfo.faceRect.width()) / ((float) i), ((float) faceInfo.faceRect.height()) / ((float) i2));
        return (0.15f * f) + (0.2f / ((float) i3)) + ((max > 0.33f ? 1.0f : max < 0.08f ? 0.0f : (max - 0.08f) * 4.0f) * 0.1f) + ((float) (((1.0d - Math.abs(Math.sin((((double) faceInfo.pitch) * 3.141592653589793d) / 180.0d))) * 0.15000000596046448d) + ((1.0d - Math.abs(Math.sin((((double) faceInfo.yaw) * 3.141592653589793d) / 180.0d))) * 0.15000000596046448d) + ((double) (faceInfo.score * 0.25f))));
    }

    public static float getFaceQuality(FaceInfo faceInfo, int i, int i2, int i3, float f, float f2) {
        float max = Math.max(((float) faceInfo.faceRect.width()) / ((float) i), ((float) faceInfo.faceRect.height()) / ((float) i2));
        return ((f2 / 100.0f) * 0.15f) + (f * 0.15f) + (0.2f / ((float) i3)) + ((max > 0.33f ? 1.0f : max < 0.08f ? 0.0f : (max - 0.08f) * 4.0f) * 0.1f) + ((float) (((1.0d - Math.abs(Math.sin((((double) faceInfo.pitch) * 3.141592653589793d) / 180.0d))) * 0.10000000149011612d) + ((1.0d - Math.abs(Math.sin((((double) faceInfo.yaw) * 3.141592653589793d) / 180.0d))) * 0.10000000149011612d) + ((double) (faceInfo.score * 0.2f))));
    }
}
