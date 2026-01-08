package com.oplus.faceapi.filter;

import android.util.Log;
import com.oplus.facedetectionapi.model.FaceInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class FaceFilterGroup implements IFaceFilter {
    private static final boolean DEBUG = true;
    private static final String TAG = "FaceFilterGroup";
    private List<IFaceFilter> mFaceFilters = new ArrayList();

    public void addFilter(IFaceFilter iFaceFilter) {
        if (iFaceFilter == null) {
            Log.w(TAG, "addFilter filter is null !");
        } else {
            this.mFaceFilters.add(iFaceFilter);
        }
    }

    @Override // com.oplus.faceapi.filter.IFaceFilter
    public boolean onFliter(FaceInfo faceInfo, int i, int i2) {
        List<IFaceFilter> list = this.mFaceFilters;
        if (list == null || list.size() == 0) {
            Log.w(TAG, "onFilter mFaceFilters is empty !");
            return true;
        }
        for (IFaceFilter iFaceFilter : this.mFaceFilters) {
            if (!iFaceFilter.onFliter(faceInfo, i, i2)) {
                return false;
            }
        }
        return true;
    }

    public void removeFilter(IFaceFilter iFaceFilter) {
        if (iFaceFilter == null) {
            Log.w(TAG, "removeFilter filter is null !");
        } else {
            this.mFaceFilters.add(iFaceFilter);
        }
    }
}
