package com.oplus.faceapi;

import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.facedetectionapi.model.CvPixelFormat;
import com.oplus.facedetectionapi.model.FaceInfo;
import com.oplus.facedetectionapi.utils.ColorConvertUtil;

/* loaded from: classes5.dex */
public class FaceVerify extends FaceHandleBase {
    private static final boolean DEBUG = true;
    private static final String TAG = "FaceVerify";

    public FaceVerify(String str) {
        init(str);
    }

    public static float[] getDeserializeFeature(byte[] bArr) {
        return FaceLibrary.cvFaceDeserializeFeature(bArr);
    }

    private void init(String str) {
        this.mCvFaceHandle = FaceLibrary.cvFaceCreateVerify(str);
        Log.v(TAG, "FaceVerify Create Handle:" + this.mCvFaceHandle);
    }

    public float compareFeature(byte[] bArr, byte[] bArr2) {
        float cvFaceCompareFeature = FaceLibrary.cvFaceCompareFeature(this.mCvFaceHandle, bArr, bArr2, this.mResultCode);
        checkResultCode(this.mResultCode[0]);
        return cvFaceCompareFeature;
    }

    public byte[] getFeature(Bitmap bitmap, FaceInfo faceInfo) {
        return getFeature(bitmap, faceInfo, null);
    }

    @Override // com.oplus.faceapi.FaceHandleBase
    public void releaseHandle() {
        FaceLibrary.cvFaceDestroyVerify(this.mCvFaceHandle);
    }

    public byte[] getFeature(Bitmap bitmap, FaceInfo faceInfo, byte[] bArr) {
        if (bitmap == null || bitmap.isRecycled()) {
            Log.w(TAG, "image is null or Recycled");
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            bitmap = bitmap.copy(config2, false);
        }
        if (bArr == null) {
            bArr = createBufferIfNeed(bitmap.getWidth(), bitmap.getHeight());
        } else {
            if (bArr.length != bitmap.getHeight() * bitmap.getWidth() * 4) {
                Log.e(TAG, "detect buffer is illegal !");
            }
        }
        ColorConvertUtil.getBGRFromBitmap(bitmap, bArr);
        return getFeature(bArr, CvPixelFormat.BGR888, bitmap.getWidth(), bitmap.getHeight(), bitmap.getWidth() * 3, faceInfo);
    }

    public byte[] getFeature(int[] iArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceInfo faceInfo) {
        byte[] cvFaceGetFeatureInts = FaceLibrary.cvFaceGetFeatureInts(this.mCvFaceHandle, iArr, cvPixelFormat.getValue(), i, i2, i3, faceInfo, this.mResultCode);
        checkResultCode(this.mResultCode[0]);
        return cvFaceGetFeatureInts;
    }

    public byte[] getFeature(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceInfo faceInfo) {
        byte[] cvFaceGetFeatureBytes = FaceLibrary.cvFaceGetFeatureBytes(this.mCvFaceHandle, bArr, cvPixelFormat.getValue(), i, i2, i3, faceInfo, this.mResultCode);
        checkResultCode(this.mResultCode[0]);
        return cvFaceGetFeatureBytes;
    }

    public byte[] getFeature(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, FaceInfo faceInfo) {
        byte[] cvFaceGetFeatureBytes = FaceLibrary.cvFaceGetFeatureBytes(this.mCvFaceHandle, bArr, cvPixelFormat.getValue(), i, i2, i * 4, faceInfo, this.mResultCode);
        checkResultCode(this.mResultCode[0]);
        return cvFaceGetFeatureBytes;
    }
}
