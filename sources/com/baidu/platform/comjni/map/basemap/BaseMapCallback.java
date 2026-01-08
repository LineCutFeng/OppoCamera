package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class BaseMapCallback {

    /* renamed from: a  reason: collision with root package name */
    private static final ConcurrentHashMap<Long, a> f1179a = new ConcurrentHashMap<>(2);
    private static final ConcurrentHashMap<Long, MapSDKLayerDataInterface> b = new ConcurrentHashMap<>(2);

    public static void release(long j) {
        f1179a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
    }

    public static int reqLayerData(Bundle bundle, long j, int i) {
        ConcurrentHashMap<Long, a> concurrentHashMap = f1179a;
        if (concurrentHashMap.isEmpty()) {
            return 0;
        }
        for (Map.Entry<Long, a> entry : concurrentHashMap.entrySet()) {
            a value = entry.getValue();
            if (value != null && value.hasLayer(j)) {
                return value.mapLayerDataReq(bundle, j, i);
            }
        }
        for (Map.Entry<Long, MapSDKLayerDataInterface> entry2 : b.entrySet()) {
            MapSDKLayerDataInterface value2 = entry2.getValue();
            if (value2 != null && value2.hasLayer(j)) {
                return value2.mapLayerDataReq(bundle, j, i);
            }
        }
        return 0;
    }

    public static boolean setMapCallback(long j, a aVar) {
        if (aVar == null || j == 0) {
            return false;
        }
        f1179a.put(Long.valueOf(j), aVar);
        return true;
    }

    public static boolean setMapSDKCallback(long j, MapSDKLayerDataInterface mapSDKLayerDataInterface) {
        if (mapSDKLayerDataInterface == null || j == 0) {
            return false;
        }
        b.put(Long.valueOf(j), mapSDKLayerDataInterface);
        return true;
    }
}
