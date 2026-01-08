package com.cv.imageapi;

import android.graphics.Bitmap;
import android.util.Log;
import com.cv.imageapi.model.CvFeatureInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* loaded from: classes5.dex */
public class CvNearDup {
    private final String TAG = "CvNearDup";
    private float clusterThreshold = 0.35f;
    private CvImageFeature mCvImageFeature;

    public CvNearDup(String str) {
        this.mCvImageFeature = null;
        this.mCvImageFeature = new CvImageFeature(str);
    }

    private float cacuDist(float[] fArr, float[] fArr2) {
        float f = 0.0f;
        for (int i = 0; i < fArr.length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return 1.0f - f;
    }

    public List<float[]> cvFeatureExtractor(List<Bitmap> list) {
        ArrayList arrayList = new ArrayList();
        for (Bitmap bitmap : list) {
            arrayList.add(this.mCvImageFeature.cvGetFeature(bitmap));
        }
        return arrayList;
    }

    public List<List<String>> cvNearDup(CvFeatureInfo cvFeatureInfo) {
        int i;
        String str;
        int i2;
        int i3;
        boolean z;
        String str2;
        int i4;
        int i5;
        boolean z2;
        String str3 = "CvNearDup";
        if (cvFeatureInfo.featureList.size() == 0) {
            Log.e(str3, "Empty info!!!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = cvFeatureInfo.featureList.size();
        boolean[] zArr = new boolean[size];
        boolean[] zArr2 = new boolean[size];
        Stack stack = new Stack();
        boolean z3 = true;
        if (cvFeatureInfo.configType == 0) {
            i = 1;
        } else {
            i = size;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int i6 = 0;
        while (i6 < i) {
            if (!zArr[i6]) {
                zArr2[i6] = z3;
                ArrayList arrayList2 = new ArrayList();
                stack.push(Integer.valueOf(i6));
                while (!stack.empty()) {
                    int intValue = ((Integer) stack.pop()).intValue();
                    if (!zArr[intValue]) {
                        int i7 = i6 + 1;
                        while (i7 < size) {
                            if (intValue == i7 || zArr2[i7]) {
                                str2 = str3;
                                i5 = size;
                                i4 = i;
                                z2 = z3;
                            } else {
                                i5 = size;
                                i4 = i;
                                str2 = str3;
                                if (((double) cacuDist(cvFeatureInfo.featureList.get(intValue), cvFeatureInfo.featureList.get(i7))) < ((double) this.clusterThreshold)) {
                                    stack.push(Integer.valueOf(i7));
                                    z2 = true;
                                    zArr2[i7] = true;
                                } else {
                                    z2 = true;
                                }
                            }
                            i7++;
                            z3 = z2;
                            size = i5;
                            i = i4;
                            str3 = str2;
                        }
                        zArr[intValue] = z3;
                        arrayList2.add(cvFeatureInfo.tagList.get(intValue));
                        size = size;
                        str3 = str3;
                    }
                }
                str = str3;
                i3 = size;
                i2 = i;
                z = z3;
                arrayList.add(arrayList2);
            } else {
                str = str3;
                i3 = size;
                i2 = i;
                z = z3;
            }
            i6++;
            z3 = z;
            size = i3;
            i = i2;
            str3 = str;
        }
        Log.d(str3, "Time of cluster is:  " + (System.currentTimeMillis() - currentTimeMillis) + "  ms");
        StringBuilder sb = new StringBuilder("Num of cluster is:  ");
        sb.append(arrayList.size());
        Log.d(str3, sb.toString());
        return arrayList;
    }

    public float getThreshold() {
        return this.clusterThreshold;
    }

    public void release() {
        CvImageFeature cvImageFeature = this.mCvImageFeature;
        if (cvImageFeature != null) {
            cvImageFeature.release();
        }
    }

    public void setThreshold(float f) {
        if (f > 2.0f || f < 0.0f) {
            Log.e("CvNearDup", "Threshold must between 0 and 2!!!");
        } else {
            this.clusterThreshold = f;
        }
    }

    public float[] cvFeatureExtractor(Bitmap bitmap) {
        return this.mCvImageFeature.cvGetFeature(bitmap);
    }
}
