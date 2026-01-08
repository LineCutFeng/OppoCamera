package com.arc.app.focusshot;

import android.util.Log;

/* loaded from: classes.dex */
public class ArcEngine {
    public static final int ERR_INVALID_PARAM = 2;
    public static final int ERR_NOT_INIT = 1;
    public static final int ERR_UNSUPPORED = 3;
    private static final String TAG = "ArcEngine";
    protected long mNativeEngine;

    private native long Init(ArcBuff arcBuff, ArcBuff arcBuff2, ArcBuff arcBuff3, ArcCameraParam arcCameraParam);

    private native int Process(long j, ArcParam arcParam, ArcBuff arcBuff);

    private native int Release(long j);

    private void loadArcLibs(int i, int i2) {
        try {
            if (i == 0) {
                System.loadLibrary("arcsoft_dualcam_refocus_uw");
            } else if (1 == i) {
                System.loadLibrary("arcsoft_dualcam_refocus_left");
            }
            System.loadLibrary("arcsoft_dualcam_refocus_gallery_jni");
            Log.d(TAG, "Success to load native library: arcsoft_dualcam_refocus_gallery_jni");
        } catch (UnsatisfiedLinkError e) {
            Log.d(TAG, "Failed to load native library: " + e.getMessage());
            try {
                System.loadLibrary("arcsoft_dualcam_refocus_gallery");
                System.loadLibrary("dualcam_refocus_gallery_jni");
            } catch (Exception e2) {
                Log.d(TAG, "Failed to load native library: " + e2.getMessage());
                e2.printStackTrace();
            }
        }
    }

    public int init(ArcBuff arcBuff, ArcBuff arcBuff2, ArcBuff arcBuff3, ArcCameraParam arcCameraParam) {
        if (arcBuff == null || arcBuff2 == null || arcBuff3 == null || arcCameraParam == null) {
            return 2;
        }
        loadArcLibs(arcCameraParam.camera_id, arcCameraParam.device_id);
        long Init = Init(arcBuff, arcBuff2, arcBuff3, arcCameraParam);
        this.mNativeEngine = Init;
        return Init == 0 ? -1 : 0;
    }

    public int process(ArcParam arcParam, ArcBuff arcBuff) {
        long j = this.mNativeEngine;
        if (0 == j) {
            return 1;
        }
        if (arcParam == null || arcBuff == null) {
            return 2;
        }
        return Process(j, arcParam, arcBuff);
    }

    public void release() {
        long j = this.mNativeEngine;
        if (j != 0) {
            Release(j);
            this.mNativeEngine = 0;
        }
    }

    public int init(ArcBuff arcBuff, ArcBuff arcBuff2, ArcCameraParam arcCameraParam) {
        if (arcBuff == null || arcBuff2 == null || arcCameraParam == null) {
            return 2;
        }
        ArcBuff arcBuff3 = new ArcBuff();
        arcBuff3.width = 0;
        arcBuff3.height = 0;
        loadArcLibs(arcCameraParam.camera_id, arcCameraParam.device_id);
        long Init = Init(arcBuff, arcBuff2, arcBuff3, arcCameraParam);
        this.mNativeEngine = Init;
        if (Init == 0) {
            return -1;
        }
        return 0;
    }
}
