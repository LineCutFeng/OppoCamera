package com.baidu.platform.comapi.map;

import android.os.Bundle;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.oplusos.vfxsdk.doodleengine.Paint;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Overlay {
    public String id = System.currentTimeMillis() + "_" + hashCode();
    public long mLayerID;
    public int mType;

    public static void putColorInfoIntoBundle(int i, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat(Paint.M_RED, ((float) ((i >> 16) & 255)) / 255.0f);
        bundle2.putFloat(Paint.M_GREEN, ((float) ((i >> 8) & 255)) / 255.0f);
        bundle2.putFloat(Paint.M_BLUE, ((float) (i & 255)) / 255.0f);
        bundle2.putFloat("alpha", ((float) (i >>> 24)) / 255.0f);
        bundle.putBundle("color", bundle2);
    }

    public static void putPointsInfoIntoBundle(List<GeoPoint> list, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i = 0; i < size; i++) {
            GeoPoint a2 = l.a(list.get(i));
            dArr[i] = a2.getLongitude();
            dArr2[i] = a2.getLatitude();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }
}
