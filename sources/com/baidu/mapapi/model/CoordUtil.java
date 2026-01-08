package com.baidu.mapapi.model;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.mapsdkplatform.comapi.util.b;
import com.baidu.mapsdkplatform.comjni.tools.a;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.List;

/* loaded from: classes.dex */
public class CoordUtil {
    public static LatLng Coordinate_encryptEx(float f, float f2, String str) {
        return b.a(f, f2, str);
    }

    public static LatLng decodeLocation(String str) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return CoordTrans.baiduToGcj(b.a(str));
        }
        return b.a(str);
    }

    public static List<LatLng> decodeLocationList(String str) {
        return b.b(str);
    }

    public static List<List<LatLng>> decodeLocationList2D(String str) {
        return b.c(str);
    }

    public static LatLng decodeNodeLocation(String str) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return CoordTrans.baiduToGcj(b.d(str));
        }
        return b.d(str);
    }

    public static double getDistance(Point point, Point point2) {
        return a.a(point, point2);
    }

    public static int getMCDistanceByOneLatLngAndRadius(LatLng latLng, int i) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return b.a(CoordTrans.gcjToBaidu(latLng), i);
        }
        return b.a(latLng, i);
    }

    public static GeoPoint ll2mc(LatLng latLng) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return b.a(CoordTrans.gcjToBaidu(latLng));
        }
        return b.a(latLng);
    }

    public static GeoPoint ll2mcDirect(LatLng latLng) {
        return b.a(latLng);
    }

    public static Point ll2point(LatLng latLng) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return b.b(CoordTrans.gcjToBaidu(latLng));
        }
        return b.b(latLng);
    }

    public static LatLng mc2ll(GeoPoint geoPoint) {
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return CoordTrans.baiduToGcj(b.a(geoPoint));
        }
        return b.a(geoPoint);
    }

    public static LatLng mc2llDirect(GeoPoint geoPoint) {
        return b.a(geoPoint);
    }
}
