package com.oplus.faceapi;

import android.util.Log;
import com.oplus.aiunit.vision.bl2;
import com.oplus.facedetectionapi.model.CvPixelFormat;
import com.oplus.facedetectionapi.model.FaceConfig;
import com.oplus.facedetectionapi.model.FaceOrientation;

/* loaded from: classes5.dex */
public class FigureSegment extends FaceHandleBase {
    private static final boolean DEBUG = true;
    private static final String TAG = "FigureSegment";

    public FigureSegment(String str) {
        this(str, FaceConfig.FaceImageResize.RESIZE_320W);
    }

    public int createOutputBuffer(int i, int i2, int i3, int[] iArr) {
        return FaceLibrary.cvFaceFigureSegSetOuputLength(this.mCvFaceHandle, i, i2, i3, iArr);
    }

    @Override // com.oplus.faceapi.FaceHandleBase
    public void releaseHandle() {
        Log.e(TAG, "releaseHandle handle : " + this.mCvFaceHandle);
        FaceLibrary.cvFaceDestroyFigureSeg(this.mCvFaceHandle);
    }

    public int segment(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceOrientation faceOrientation, byte[] bArr2) {
        StringBuilder a2 = bl2.a("segment width: ", i, " height: ", i2, " stride: ");
        a2.append(i3);
        a2.append(" orientation: ");
        a2.append(faceOrientation.getValue());
        Log.e(TAG, a2.toString());
        return FaceLibrary.cvFaceFigureSeg(this.mCvFaceHandle, bArr, cvPixelFormat.getValue(), i, i2, i3, faceOrientation.getValue(), bArr2);
    }

    public FigureSegment(String str, FaceConfig.FaceImageResize faceImageResize) {
        this.mCvFaceHandle = FaceLibrary.cvFaceCreateFigureSeg(str, faceImageResize.getValue());
        Log.e(TAG, "cvFaceCreateFigureSeg handle: " + this.mCvFaceHandle);
    }
}
