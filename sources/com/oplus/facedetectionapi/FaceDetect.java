package com.oplus.facedetectionapi;

import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.facedetectionapi.model.CvPixelFormat;
import com.oplus.facedetectionapi.model.FaceConfig;
import com.oplus.facedetectionapi.model.FaceInfo;
import com.oplus.facedetectionapi.model.FaceOrientation;
import com.oplus.facedetectionapi.model.ResultCode;
import com.oplus.facedetectionapi.utils.ColorConvertUtil;

/* loaded from: classes5.dex */
public class FaceDetect extends FaceHandleBase {
    private static final boolean DEBUG = true;
    private static final String TAG = "FaceDetect";

    public FaceDetect() {
        this(null, null, null);
    }

    private void init(String str, int i) {
        this.mCvFaceHandle = FaceDetectionLibrary.cvFaceCreateDetector(str, i);
        Log.v(TAG, "FaceDetect Create Handle:" + this.mCvFaceHandle);
    }

    public static void showInsideModel() {
        FaceDetectionLibrary.cvFaceShowInsideModel();
    }

    public FaceInfo[] detect(Bitmap bitmap) {
        return detect(bitmap, FaceOrientation.UP);
    }

    public int getDetectResultCode() {
        if (this.mResultCode[0] != ResultCode.OK.getValue()) {
            return -1;
        }
        return 0;
    }

    public float getFaceThreshold() {
        return FaceDetectionLibrary.getDetectThreshold(this.mCvFaceHandle, this.mResultCode);
    }

    @Override // com.oplus.facedetectionapi.FaceHandleBase
    public void releaseHandle() {
        FaceDetectionLibrary.cvFaceDestroyDetector(this.mCvFaceHandle);
    }

    public void setFaceThreshold(float f) {
        FaceDetectionLibrary.setDetectThreshold(this.mCvFaceHandle, f, this.mResultCode);
        checkResultCode(this.mResultCode[0]);
    }

    public FaceDetect(FaceConfig.FaceImageResize faceImageResize) {
        this(null, faceImageResize, null);
    }

    public FaceInfo[] detect(Bitmap bitmap, FaceOrientation faceOrientation) {
        return detect(bitmap, faceOrientation, null);
    }

    public FaceDetect(FaceConfig.FaceImageResize faceImageResize, FaceConfig.FaceKeyPointCount faceKeyPointCount) {
        this(null, faceImageResize, faceKeyPointCount);
    }

    public FaceInfo[] detect(Bitmap bitmap, FaceOrientation faceOrientation, byte[] bArr) {
        if (bitmap == null || bitmap.isRecycled()) {
            Log.w(TAG, "detect image is null or Recycled");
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
        return detect(bArr, CvPixelFormat.BGR888, bitmap.getWidth(), bitmap.getHeight(), bitmap.getWidth() * 3, faceOrientation);
    }

    public FaceDetect(String str, FaceConfig.FaceImageResize faceImageResize, FaceConfig.FaceKeyPointCount faceKeyPointCount) {
        init(str, (faceImageResize == null ? FaceConfig.FaceImageResize.DEFAULT_CONFIG : faceImageResize).getValue() | (faceKeyPointCount == null ? FaceConfig.FaceKeyPointCount.POINT_COUNT_21 : faceKeyPointCount).getValue());
    }

    public FaceInfo[] detect(int[] iArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceOrientation faceOrientation) {
        FaceInfo[] cvFaceDetectInts = FaceDetectionLibrary.cvFaceDetectInts(this.mCvFaceHandle, iArr, cvPixelFormat.getValue(), i, i2, i3, faceOrientation.getValue(), this.mResultCode);
        checkResultCode();
        return cvFaceDetectInts;
    }

    public FaceInfo[] detect(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceOrientation faceOrientation) {
        FaceInfo[] cvFaceDetectBytes = FaceDetectionLibrary.cvFaceDetectBytes(this.mCvFaceHandle, bArr, cvPixelFormat.getValue(), i, i2, i3, faceOrientation.getValue(), this.mResultCode);
        checkResultCode();
        return cvFaceDetectBytes;
    }
}
