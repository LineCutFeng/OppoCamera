package com.cv.imageapi;

import android.graphics.Bitmap;
import com.cv.imageapi.model.ModelType;
import com.oplus.aiunit.vision.lda;

/* loaded from: classes5.dex */
public class CvImageFeature extends CvHandleBase {
    public CvImageFeature(String str) {
        ModelType modelType = ModelType.SA;
        this.modelType = modelType;
        this.TAG = "Neardup";
        this.mCvImageHandle = CvImageLibrary.initHandle(modelType.getValue(), str, this.mResultCode);
        checkResultCode(lda.b("init from ", str), this.mResultCode[0]);
    }

    public float[] cvGetFeature(Bitmap bitmap) {
        if (!preCheck(bitmap)) {
            return null;
        }
        float[] saGetFeaturesBitmap = CvImageLibrary.saGetFeaturesBitmap(this.mCvImageHandle, bitmap, this.mResultCode);
        checkResultCode("extract feature", this.mResultCode[0]);
        return saGetFeaturesBitmap;
    }
}
