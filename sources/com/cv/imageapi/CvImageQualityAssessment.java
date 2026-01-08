package com.cv.imageapi;

import android.graphics.Bitmap;
import com.cv.imageapi.model.ModelType;
import com.oplus.aiunit.vision.lda;

/* loaded from: classes5.dex */
public class CvImageQualityAssessment extends CvHandleBase {
    public CvImageQualityAssessment(String str) {
        ModelType modelType = ModelType.IQA;
        this.modelType = modelType;
        this.TAG = "IQA";
        this.mCvImageHandle = CvImageLibrary.initHandle(modelType.getValue(), str, this.mResultCode);
        checkResultCode(lda.b("init from ", str), this.mResultCode[0]);
    }

    public float cvGetScore(Bitmap bitmap) {
        if (!preCheck(bitmap)) {
            return -1.0f;
        }
        float iqaGetScoreBitmap = CvImageLibrary.iqaGetScoreBitmap(this.mCvImageHandle, bitmap, this.mResultCode);
        checkResultCode("get bitmap score", this.mResultCode[0]);
        return iqaGetScoreBitmap;
    }
}
