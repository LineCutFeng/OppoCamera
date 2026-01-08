package com.oplus.faceapi;

import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.aiunit.vision.v61;
import com.oplus.faceapi.model.FaceAction;
import com.oplus.facedetectionapi.FaceDetectionLibrary;
import com.oplus.facedetectionapi.model.CvPixelFormat;
import com.oplus.facedetectionapi.model.FaceConfig;
import com.oplus.facedetectionapi.model.FaceInfo;
import com.oplus.facedetectionapi.model.FaceOrientation;
import com.oplus.facedetectionapi.utils.ColorConvertUtil;

/* loaded from: classes5.dex */
public class FaceTrack extends FaceHandleBase {
    private static final boolean DEBUG = true;
    private static final String TAG = "FaceTrack";

    public FaceTrack() {
        this(null, null, null, null, null);
    }

    private void init(String str, String str2, int i) {
        this.mCvFaceHandle = FaceLibrary.cvFaceCreateTracker(str, str2, i);
        v61.c(new StringBuilder("cvFaceCreateTracker handle:"), this.mCvFaceHandle, "stress test");
    }

    public FaceAction actionDetect(FaceInfo faceInfo, FaceOrientation faceOrientation) {
        FaceAction cvFaceActionDetect = FaceLibrary.cvFaceActionDetect(faceInfo, faceOrientation.getValue());
        checkResultCode();
        return cvFaceActionDetect;
    }

    @Override // com.oplus.faceapi.FaceHandleBase
    public void releaseHandle() {
        v61.c(new StringBuilder("cvFaceDestroyTracker handle:"), this.mCvFaceHandle, "stress test");
        FaceLibrary.cvFaceDestroyTracker(this.mCvFaceHandle);
    }

    public void reset() {
        if (!isHandleInitialized()) {
            Log.e(TAG, "reset Handle not Initialized");
        } else {
            FaceLibrary.cvFaceResetTracker(this.mCvFaceHandle);
        }
    }

    public void setFaceLimit(int i) {
        if (!isHandleInitialized()) {
            Log.e(TAG, "setFaceLimit Handle not Initialized");
            return;
        }
        long j = this.mCvFaceHandle;
        if (i <= 0) {
            i = -1;
        }
        checkResultCode(FaceLibrary.cvFaceTrackSetDetectFaceCntLimit(j, i));
    }

    public void setFaceTrackInterval(int i) {
        FaceLibrary.cvFaceTrackSetDetectInterval(this.mCvFaceHandle, i);
    }

    public void setFaceTrackSetAlignThreshold(int i) {
        if (!isHandleInitialized()) {
            Log.e(TAG, "setFaceLimit Handle not Initialized");
        } else {
            checkResultCode(FaceLibrary.cvFaceTrackSetAlignThreshold(this.mCvFaceHandle, i));
        }
    }

    public void showInsideModelVersion() {
        FaceDetectionLibrary.cvFaceShowInsideModel();
    }

    public FaceInfo[] track(int[] iArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceOrientation faceOrientation) {
        FaceInfo[] cvFaceTrackInts = FaceLibrary.cvFaceTrackInts(this.mCvFaceHandle, iArr, cvPixelFormat.getValue(), i, i2, i3, faceOrientation.getValue(), this.mResultCode);
        checkResultCode();
        return cvFaceTrackInts;
    }

    public FaceTrack(FaceConfig.FaceImageResize faceImageResize, FaceConfig.FaceKeyPointCount faceKeyPointCount, FaceConfig.TrackThreadCount trackThreadCount) {
        this(null, null, faceImageResize, faceKeyPointCount, trackThreadCount);
    }

    public FaceTrack(String str, String str2, FaceConfig.FaceImageResize faceImageResize, FaceConfig.FaceKeyPointCount faceKeyPointCount, FaceConfig.TrackThreadCount trackThreadCount) {
        init(str, str2, (faceImageResize == null ? FaceConfig.FaceImageResize.DEFAULT_CONFIG : faceImageResize).getValue() | (faceKeyPointCount == null ? FaceConfig.FaceKeyPointCount.POINT_COUNT_21 : faceKeyPointCount).getValue() | (trackThreadCount == null ? FaceConfig.TrackThreadCount.DEFAULT_CONFIG : trackThreadCount).getValue());
    }

    public FaceInfo[] track(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceOrientation faceOrientation) {
        FaceInfo[] cvFaceTrackBytes = FaceLibrary.cvFaceTrackBytes(this.mCvFaceHandle, bArr, cvPixelFormat.getValue(), i, i2, i3, faceOrientation.getValue(), this.mResultCode);
        checkResultCode();
        return cvFaceTrackBytes;
    }

    public FaceInfo[] track(Bitmap bitmap) {
        return track(bitmap, FaceOrientation.UP);
    }

    public FaceInfo[] track(Bitmap bitmap, FaceOrientation faceOrientation) {
        return track(bitmap, faceOrientation, null);
    }

    public FaceInfo[] track(Bitmap bitmap, FaceOrientation faceOrientation, byte[] bArr) {
        if (bitmap == null || bitmap.isRecycled()) {
            Log.w(TAG, "track image is null or Recycled");
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            bitmap = bitmap.copy(config2, false);
        }
        if (bArr == null) {
            bArr = createBufferIfNeed(bitmap.getWidth(), bitmap.getHeight());
        }
        ColorConvertUtil.getBGRFromBitmap(bitmap, bArr);
        return track(bArr, CvPixelFormat.BGR888, bitmap.getWidth(), bitmap.getHeight(), bitmap.getWidth() * 3, faceOrientation);
    }

    public FaceInfo[] track(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2) {
        return track(bArr, cvPixelFormat, i, i2, FaceOrientation.UP);
    }

    public FaceInfo[] track(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, FaceOrientation faceOrientation) {
        return track(bArr, cvPixelFormat, i, i2, i, faceOrientation);
    }

    public FaceInfo[] track(int[] iArr, int i, int i2, FaceOrientation faceOrientation) {
        return track(iArr, CvPixelFormat.BGR888, i, i2, faceOrientation);
    }

    public FaceInfo[] track(int[] iArr, CvPixelFormat cvPixelFormat, int i, int i2, FaceOrientation faceOrientation) {
        return track(iArr, cvPixelFormat, i, i2, i * 4, faceOrientation);
    }
}
