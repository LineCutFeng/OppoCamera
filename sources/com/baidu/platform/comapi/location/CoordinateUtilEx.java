package com.baidu.platform.comapi.location;

import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CoordinateUtilEx {
    public static Point Coordinate_encryptEx(float f, float f2, String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("")) {
            str = CoordinateType.BD09LL;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1395470197:
                if (str.equals(CoordinateType.BD09LL)) {
                    c = 0;
                    break;
                }
                break;
            case -1395470175:
                if (str.equals(CoordinateType.BD09MC)) {
                    c = 1;
                    break;
                }
                break;
            case 98175376:
                if (str.equals(CoordinateType.GCJ02)) {
                    c = 2;
                    break;
                }
                break;
            case 113079775:
                if (str.equals(CoordinateType.WGS84)) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return CoordinateUtil.bd09llTobd09mc((double) f, (double) f2);
            case 1:
                return new Point((double) f, (double) f2);
            case 2:
                return CoordinateUtil.gcj02Tobd09mc((double) f, (double) f2);
            case 3:
                return CoordinateUtil.wgs84Tobd09mc((double) f, (double) f2);
            default:
                return null;
        }
    }

    public static ArrayList<Point> Coordinate_encryptExArray(ArrayList<Point> arrayList, String str) {
        int i;
        Point point;
        String str2 = str;
        Point point2 = null;
        if (str2 == null) {
            return null;
        }
        if (str2.equals("")) {
            str2 = CoordinateType.BD09LL;
        }
        if (!(str2.equals(CoordinateType.BD09LL) || str2.equals(CoordinateType.BD09MC) || str2.equals(CoordinateType.GCJ02) || str2.equals(CoordinateType.WGS84))) {
            return null;
        }
        int size = arrayList.size();
        float[] fArr = new float[size];
        float[] fArr2 = new float[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            fArr[i2] = ((float) arrayList.get(i2).getIntX()) / 100000.0f;
            fArr2[i2] = ((float) arrayList.get(i2).getIntY()) / 100000.0f;
        }
        ArrayList<Point> arrayList2 = new ArrayList<>();
        int i3 = 0;
        while (i3 < size) {
            char c = 65535;
            switch (str2.hashCode()) {
                case -1395470197:
                    if (str2.equals(CoordinateType.BD09LL)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1395470175:
                    if (str2.equals(CoordinateType.BD09MC)) {
                        c = 1;
                        break;
                    }
                    break;
                case 98175376:
                    if (str2.equals(CoordinateType.GCJ02)) {
                        c = 2;
                        break;
                    }
                    break;
                case 113079775:
                    if (str2.equals(CoordinateType.WGS84)) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    i = size;
                    point = CoordinateUtil.bd09llTobd09mc((double) fArr[i3], (double) fArr2[i3]);
                    break;
                case 1:
                    i = size;
                    point = new Point((double) fArr[i3], (double) fArr2[i3]);
                    break;
                case 2:
                    point = CoordinateUtil.gcj02Tobd09mc((double) fArr[i3], (double) fArr2[i3]);
                    i = size;
                    break;
                case 3:
                    point = CoordinateUtil.wgs84Tobd09mc((double) fArr[i3], (double) fArr2[i3]);
                    i = size;
                    break;
                default:
                    point = point2;
                    i = size;
                    break;
            }
            if (point != null) {
                arrayList2.add(point);
            }
            i3++;
            size = i;
            point2 = null;
        }
        return arrayList2;
    }

    public static double getDistanceByMc(Point point, Point point2) {
        return CoordinateUtil.getDistanceByMc(point.getDoubleX(), point.getDoubleY(), point2.getDoubleX(), point2.getDoubleY());
    }

    @Deprecated
    public static ComplexPt getGeoComplexPointFromString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return CoordinateUtil.geoStringToComplexPt(str);
    }

    @Deprecated
    public static ComplexPt getGeoComplexPtBoundFromString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return CoordinateUtil.geoStringToComplexPtBound(str);
    }

    public static Point getGeoPointFromString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return CoordinateUtil.geoStringToPoint(str);
    }

    public static Point getIntermediatePointByMC(Point point, Point point2, double d) {
        return CoordinateUtil.getIntermediatePointByMC(point.getDoubleX(), point.getDoubleY(), point2.getDoubleX(), point2.getDoubleY(), d);
    }

    public static String getStringFromGeoPoint(Point point) {
        return CoordinateUtil.pointToGeoString(point);
    }

    public static double getDistanceByMc(GeoPoint geoPoint, GeoPoint geoPoint2) {
        return CoordinateUtil.getDistanceByMc(geoPoint.getLongitude(), geoPoint.getLatitude(), geoPoint2.getLongitude(), geoPoint2.getLatitude());
    }

    public static Point getIntermediatePointByMC(GeoPoint geoPoint, GeoPoint geoPoint2, double d) {
        return CoordinateUtil.getIntermediatePointByMC(geoPoint.getLongitude(), geoPoint.getLatitude(), geoPoint2.getLongitude(), geoPoint2.getLatitude(), d);
    }
}
