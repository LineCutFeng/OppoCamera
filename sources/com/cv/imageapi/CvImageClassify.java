package com.cv.imageapi;

import android.graphics.Bitmap;
import com.cv.imageapi.model.CvClassifyLabel;
import com.cv.imageapi.model.ModelType;
import com.oplus.aiunit.vision.xdo;

/* loaded from: classes5.dex */
public class CvImageClassify extends CvHandleBase {
    public CvImageClassify(String str, String str2, String str3) {
        this.modelType = ModelType.GALLERY;
        this.TAG = "Gallery";
        this.mCvImageHandle = CvImageLibrary.initClassifyHandle(str, str2, str3, this.mResultCode);
        StringBuilder a2 = xdo.a("init from ", str, " with map ", str2, " & label ");
        a2.append(str3);
        checkResultCode(a2.toString(), this.mResultCode[0]);
    }

    public CvClassifyLabel[] cvClassify(Bitmap bitmap) {
        if (!preCheck(bitmap)) {
            return null;
        }
        CvClassifyLabel[] cvClassifyImageBitmap = CvImageLibrary.cvClassifyImageBitmap(this.mCvImageHandle, bitmap, this.mResultCode);
        checkResultCode("classify bitmap", this.mResultCode[0]);
        return cvClassifyImageBitmap;
    }
}
