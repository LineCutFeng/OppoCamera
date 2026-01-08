package com.oplus.tbluniformeditor.plugins.beauty.engine;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.arcsoft.livebroadcast.ArcSpotlightBeautyProccess;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.yge;
import com.oplus.dmp.sdk.index.IndexProtocol;

/* loaded from: classes2.dex */
public class BeautyFacePreProcessEngine {
    private static final int A = 3;
    private static final int ASL_NO_ERROR = 0;
    private static final int B = 2;
    private static final int CHANNELS = 4;
    private static final int G = 1;
    private static final int IMG_LIMIT_WIDTH_HEIGHT = 50;
    private static final int R = 0;
    public static final int RESULT_CANCEL = 3;
    public static final int RESULT_FAILED = 1;
    public static final int RESULT_RELEASE = 2;
    public static final int RESULT_SUCCEED = 0;
    private static final int STATE_INIT_FAILED = 1002;
    private static final int STATE_INIT_SUCCEED = 1001;
    private static final int STATE_NONE = 1000;
    private static final int STATE_RELEASE = 1004;
    private static final int STATE_RELEASING = 1003;
    private static final String TAG = e93.d("BeautyFacePreProcessEngine");
    private ArcSpotlightOffscreen mArcScreen;
    private boolean mHasFaces = false;
    private boolean mProcessing = false;
    private int mState = 1000;
    private ArcSpotlightBeautyProccess mProcess = new ArcSpotlightBeautyProccess();

    private byte[] getBytes(Bitmap bitmap) {
        long currentTimeMillis = System.currentTimeMillis();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        byte[] bArr = new byte[i * 4];
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int i4 = (i2 * width) + i3;
                int i5 = i4 * 4;
                int i6 = iArr[i4];
                bArr[i5 + 0] = (byte) Color.red(i6);
                bArr[i5 + 1] = (byte) Color.green(i6);
                bArr[i5 + 2] = (byte) Color.blue(i6);
                bArr[i5 + 3] = (byte) Color.alpha(i6);
            }
        }
        cj0.c(TAG, "[getBytes] time: " + currentTimeMillis);
        return bArr;
    }

    private String getErrorMessage(int i) {
        if (i == 32768) {
            return "Spotlight engine verify package name failed";
        }
        if (i == 32770) {
            return "No face";
        }
        switch (i) {
            case 0:
                return "No error";
            case 1:
                return IndexProtocol.ERROR_MSG_UNKNOWN;
            case 2:
                return "Input invalid parameters";
            case 3:
                return "Unsupported processing";
            case 4:
                return "No enough memory";
            case 5:
                return "Bad state";
            case 6:
                return "Not found necessary file";
            case 7:
                return "Spotlight engine is time expired";
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
    }

    private synchronized void releaseInternal() {
        try {
            this.mProcess.uninitialize();
            this.mState = 1004;
        } catch (Exception e) {
            String str = TAG;
            cj0.f(str, "[releaseInternal] fail: " + e.getMessage(), null);
        }
    }

    public int detectFace(Bitmap bitmap) {
        int i;
        if (bitmap == null || bitmap.isRecycled()) {
            cj0.c(TAG, "[detectFace] fail: param is error!");
            return 1;
        }
        synchronized (this) {
            int i2 = this.mState;
            if (1004 == i2) {
                cj0.c(TAG, "[detectFace] fail: had release");
                return 2;
            } else if (1001 != i2) {
                cj0.c(TAG, "[detectFace] fail: had initialize error");
                return 1;
            } else {
                this.mProcessing = true;
                if (bitmap.getWidth() < 50 || bitmap.getHeight() < 50) {
                    cj0.f(TAG, "[detectFace] fail: bitmap is not meet", null);
                    return 1;
                }
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    ArcSpotlightOffscreen arcSpotlightOffscreen = new ArcSpotlightOffscreen(bitmap.getWidth(), bitmap.getHeight(), ArcSpotlightOffscreen.ASVL_PAF_RGB32_R8G8B8A8, getBytes(bitmap));
                    this.mArcScreen = arcSpotlightOffscreen;
                    i = this.mProcess.process(arcSpotlightOffscreen, true, false);
                } catch (Exception e) {
                    yge.b(e, new StringBuilder("[detectFace] fail: "), TAG, null);
                    i = 0;
                }
                synchronized (this) {
                    this.mProcessing = false;
                    if (1003 == this.mState) {
                        releaseInternal();
                    }
                    String str = TAG;
                    cj0.c(str, "[detectFace] state: " + i + ", time: " + currentTimeMillis);
                    if (i == 0) {
                        setHasFaces(true);
                        return 0;
                    }
                    cj0.m(str, "[detectFace] fail: state: " + getErrorMessage(i), null);
                    setHasFaces(false);
                    return 1;
                }
            }
        }
    }

    public ArcSpotlightBeautyProccess getProcessHandle() {
        return this.mProcess;
    }

    public synchronized boolean hasFaces() {
        return this.mHasFaces;
    }

    public synchronized boolean hasInitialized() {
        boolean z;
        if (1001 == this.mState) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public synchronized boolean initEngine() {
        int i = this.mState;
        boolean z = true;
        if (i != 1000) {
            if (1001 != i) {
                z = false;
            }
            return z;
        }
        this.mState = 1002;
        try {
            if (this.mProcess.initialize() == 0) {
                this.mState = 1001;
            }
        } catch (Exception e) {
            cj0.f(TAG, "[initEngine] fail: " + e.getMessage(), null);
        }
        cj0.c(TAG, "[initEngine] success: state is " + this.mState);
        if (1001 != this.mState) {
            z = false;
        }
        return z;
    }

    public boolean recoverFace() {
        int i;
        synchronized (this) {
            if (!this.mHasFaces) {
                return false;
            }
            int i2 = this.mState;
            if (1004 == i2) {
                cj0.f(TAG, "[recoverFace] fail: had release", null);
                return false;
            } else if (1001 != i2) {
                cj0.f(TAG, "[recoverFace] fail: had initialize error", null);
                return false;
            } else {
                this.mProcessing = true;
                try {
                    i = this.mProcess.process(this.mArcScreen, false, false);
                } catch (Exception e) {
                    yge.b(e, new StringBuilder("[recoverFace] fail: "), TAG, null);
                    i = 0;
                }
                synchronized (this) {
                    this.mProcessing = false;
                    if (1003 == this.mState) {
                        releaseInternal();
                    }
                }
                if (i == 0) {
                    return true;
                }
                cj0.f(TAG, "[recoverFace] fail: state: " + getErrorMessage(i), null);
                return false;
            }
        }
    }

    public synchronized void release() {
        int i = this.mState;
        if (!(1000 == i || 1004 == i)) {
            if (this.mProcessing) {
                this.mState = 1003;
            } else {
                releaseInternal();
            }
            cj0.c(TAG, "[release] success: done");
        }
    }

    public synchronized void setHasFaces(boolean z) {
        this.mHasFaces = z;
    }
}
