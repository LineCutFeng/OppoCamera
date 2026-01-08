package com.oplus.faceapi;

import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.faceapi.model.FaceAttrInfo;
import com.oplus.facedetectionapi.model.CvPixelFormat;
import com.oplus.facedetectionapi.model.FaceConfig;
import com.oplus.facedetectionapi.model.FaceInfo;
import com.oplus.facedetectionapi.utils.ColorConvertUtil;

/* loaded from: classes5.dex */
public class FaceMatrixAttribute extends FaceHandleBase {
    private static final boolean DEBUG = true;
    private static final String TAG = "FaceAttribute";

    public FaceMatrixAttribute(String str) {
        init(str);
    }

    public static FaceAttrInfo expressionPara(FaceInfo faceInfo) {
        return FaceLibrary.cvFaceExpressionPara(faceInfo);
    }

    private void init(String str) {
        init(str, FaceConfig.FaceImageResize.RESIZE_320W.getValue());
    }

    public FaceAttrInfo attribute(Bitmap bitmap, FaceInfo faceInfo) {
        return attribute(bitmap, faceInfo, null);
    }

    @Override // com.oplus.faceapi.FaceHandleBase
    public void releaseHandle() {
        FaceLibrary.cvFaceDestroyMatrixAttribute(this.mCvFaceHandle);
    }

    private void init(String str, int i) {
        this.mCvFaceHandle = FaceLibrary.cvFaceCreateMatrixAttribute(str, i);
    }

    public FaceAttrInfo attribute(Bitmap bitmap, FaceInfo faceInfo, byte[] bArr) {
        if (bitmap == null || bitmap.isRecycled()) {
            Log.w(TAG, "image is null or Recycled");
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            bitmap.copy(config2, false);
        }
        if (bArr == null) {
            bArr = createBufferIfNeed(bitmap.getWidth(), bitmap.getHeight());
        } else {
            if (bArr.length != bitmap.getHeight() * bitmap.getWidth() * 4) {
                throw new RuntimeException("detect buffer is illegal !");
            }
        }
        ColorConvertUtil.getBGRFromBitmap(bitmap, bArr);
        return attribute(bArr, CvPixelFormat.BGRA8888, bitmap.getWidth(), bitmap.getHeight(), bitmap.getWidth() * 4, faceInfo);
    }

    public FaceMatrixAttribute(String str, FaceConfig.FaceImageResize faceImageResize) {
        init(str, faceImageResize.getValue() | FaceConfig.FaceKeyPointCount.POINT_COUNT_240.getValue());
    }

    public FaceAttrInfo attribute(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceInfo faceInfo) {
        FaceAttrInfo cvFaceMatrixAttributeBytes = FaceLibrary.cvFaceMatrixAttributeBytes(this.mCvFaceHandle, bArr, cvPixelFormat.getValue(), i, i2, i3, faceInfo, this.mResultCode);
        checkResultCode(this.mResultCode[0]);
        return cvFaceMatrixAttributeBytes;
    }
}
