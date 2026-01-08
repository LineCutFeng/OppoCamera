package com.baidu.mapapi.utils;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.oplus.aiunit.vision.z51;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class SpatialRelationUtil {
    private static Point a(List<Point> list, Point point) {
        Point point2 = null;
        if (list != null && point != null && list.size() != 0) {
            if (list.size() >= 2) {
                Point point3 = list.get(0);
                int size = list.size();
                int i = 1;
                while (true) {
                    int i2 = size - 1;
                    if (i > i2) {
                        break;
                    }
                    Point point4 = list.get(i);
                    if ((i == i2 && point4.equals(point)) || point3.equals(point)) {
                        return point;
                    }
                    point2 = a(point.doubleX, point.doubleY, point3.doubleX, point3.doubleY, point4.doubleX, point4.doubleY);
                    i++;
                    size = size;
                    point3 = point4;
                }
            } else {
                return null;
            }
        }
        return point2;
    }

    public static LatLng getNearestDistancePointFromLine(List<LatLng> list, LatLng latLng) {
        if (!(list == null || list.size() == 0 || latLng == null)) {
            ArrayList arrayList = new ArrayList();
            Iterator<LatLng> it = list.iterator();
            while (it != null && it.hasNext()) {
                LatLng next = it.next();
                arrayList.add(new Point(next.longitude, next.latitude));
                if (next.equals(latLng)) {
                    return next;
                }
            }
            Point a2 = a(arrayList, new Point(latLng.longitude, latLng.latitude));
            if (a2 != null) {
                return new LatLng(a2.doubleY, a2.doubleX);
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005e, code lost:
        if (((r2.longitude - r12.get(r3).longitude) * (r2.longitude - r12.get(r1).longitude)) <= 0.0d) goto L_0x0085;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.baidu.mapapi.model.LatLng getNearestPointFromLine(java.util.List<com.baidu.mapapi.model.LatLng> r12, com.baidu.mapapi.model.LatLng r13) {
        /*
            r0 = 0
            if (r12 == 0) goto L_0x0097
            int r1 = r12.size()
            if (r1 == 0) goto L_0x0097
            if (r13 != 0) goto L_0x000d
            goto L_0x0097
        L_0x000d:
            r1 = 0
        L_0x000e:
            int r2 = r12.size()
            int r2 = r2 + -1
            if (r1 >= r2) goto L_0x0097
            java.lang.Object r2 = r12.get(r1)
            com.baidu.mapapi.model.LatLng r2 = (com.baidu.mapapi.model.LatLng) r2
            int r3 = r1 + 1
            java.lang.Object r4 = r12.get(r3)
            com.baidu.mapapi.model.LatLng r4 = (com.baidu.mapapi.model.LatLng) r4
            com.baidu.mapapi.model.LatLng r2 = a(r2, r4, r13)
            double r4 = r2.latitude
            java.lang.Object r6 = r12.get(r1)
            com.baidu.mapapi.model.LatLng r6 = (com.baidu.mapapi.model.LatLng) r6
            double r6 = r6.latitude
            double r4 = r4 - r6
            double r6 = r2.latitude
            java.lang.Object r8 = r12.get(r3)
            com.baidu.mapapi.model.LatLng r8 = (com.baidu.mapapi.model.LatLng) r8
            double r8 = r8.latitude
            double r6 = r6 - r8
            double r6 = r6 * r4
            r4 = 0
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0061
            double r6 = r2.longitude
            java.lang.Object r8 = r12.get(r1)
            com.baidu.mapapi.model.LatLng r8 = (com.baidu.mapapi.model.LatLng) r8
            double r8 = r8.longitude
            double r6 = r6 - r8
            double r8 = r2.longitude
            java.lang.Object r10 = r12.get(r3)
            com.baidu.mapapi.model.LatLng r10 = (com.baidu.mapapi.model.LatLng) r10
            double r10 = r10.longitude
            double r8 = r8 - r10
            double r8 = r8 * r6
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 > 0) goto L_0x0061
            goto L_0x0085
        L_0x0061:
            java.lang.Object r2 = r12.get(r1)
            com.baidu.mapapi.model.LatLng r2 = (com.baidu.mapapi.model.LatLng) r2
            double r4 = com.baidu.mapapi.utils.DistanceUtil.getDistance(r13, r2)
            java.lang.Object r2 = r12.get(r3)
            com.baidu.mapapi.model.LatLng r2 = (com.baidu.mapapi.model.LatLng) r2
            double r6 = com.baidu.mapapi.utils.DistanceUtil.getDistance(r13, r2)
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L_0x007e
            java.lang.Object r1 = r12.get(r1)
            goto L_0x0082
        L_0x007e:
            java.lang.Object r1 = r12.get(r3)
        L_0x0082:
            r2 = r1
            com.baidu.mapapi.model.LatLng r2 = (com.baidu.mapapi.model.LatLng) r2
        L_0x0085:
            if (r0 == 0) goto L_0x0093
            double r4 = com.baidu.mapapi.utils.DistanceUtil.getDistance(r13, r2)
            double r6 = com.baidu.mapapi.utils.DistanceUtil.getDistance(r13, r0)
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto L_0x0094
        L_0x0093:
            r0 = r2
        L_0x0094:
            r1 = r3
            goto L_0x000e
        L_0x0097:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapapi.utils.SpatialRelationUtil.getNearestPointFromLine(java.util.List, com.baidu.mapapi.model.LatLng):com.baidu.mapapi.model.LatLng");
    }

    public static boolean isCircleContainsPoint(LatLng latLng, int i, LatLng latLng2) {
        if (latLng == null || i == 0 || latLng2 == null || DistanceUtil.getDistance(latLng, latLng2) > ((double) i)) {
            return false;
        }
        return true;
    }

    public static boolean isPolygonContainsPoint(List<LatLng> list, LatLng latLng) {
        int i;
        if (list == null || list.size() == 0 || latLng == null) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (latLng.longitude == list.get(i2).longitude && latLng.latitude == list.get(i2).latitude) {
                return true;
            }
        }
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            LatLng latLng2 = list.get(i3);
            i3++;
            LatLng latLng3 = list.get(i3 % size);
            double d = latLng2.latitude;
            double d2 = latLng3.latitude;
            if (d != d2 && latLng.latitude >= Math.min(d, d2) && latLng.latitude < Math.max(latLng2.latitude, latLng3.latitude)) {
                double d3 = latLng.latitude;
                double d4 = latLng2.latitude;
                double d5 = latLng3.longitude;
                i = size;
                double d6 = latLng2.longitude;
                double d7 = (((d5 - d6) * (d3 - d4)) / (latLng3.latitude - d4)) + d6;
                double d8 = latLng.longitude;
                if (d7 == d8) {
                    return true;
                }
                if (d7 < d8) {
                    i4++;
                }
            } else {
                i = size;
            }
            size = i;
        }
        if (i4 % 2 == 1) {
            return true;
        }
        return false;
    }

    private static Point a(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d5 - d3;
        double d8 = d6 - d4;
        double a2 = z51.a(d2, d4, d8, (d - d3) * d7);
        if (a2 <= 0.0d) {
            return new Point(d3, d4);
        }
        double d9 = (d8 * d8) + (d7 * d7);
        if (a2 >= d9) {
            return new Point(d5, d6);
        }
        double d10 = a2 / d9;
        return new Point((d7 * d10) + d3, (d8 * d10) + d4);
    }

    private static LatLng a(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        GeoPoint ll2mc = CoordUtil.ll2mc(latLng);
        GeoPoint ll2mc2 = CoordUtil.ll2mc(latLng2);
        GeoPoint ll2mc3 = CoordUtil.ll2mc(latLng3);
        double sqrt = Math.sqrt(((ll2mc2.getLatitudeE6() - ll2mc.getLatitudeE6()) * (ll2mc2.getLatitudeE6() - ll2mc.getLatitudeE6())) + ((ll2mc2.getLongitudeE6() - ll2mc.getLongitudeE6()) * (ll2mc2.getLongitudeE6() - ll2mc.getLongitudeE6())));
        double latitudeE6 = (((ll2mc3.getLatitudeE6() - ll2mc.getLatitudeE6()) * (ll2mc2.getLatitudeE6() - ll2mc.getLatitudeE6())) + ((ll2mc3.getLongitudeE6() - ll2mc.getLongitudeE6()) * (ll2mc2.getLongitudeE6() - ll2mc.getLongitudeE6()))) / (sqrt * sqrt);
        return CoordUtil.mc2ll(new GeoPoint(((ll2mc2.getLatitudeE6() - ll2mc.getLatitudeE6()) * latitudeE6) + ll2mc.getLatitudeE6(), ((ll2mc2.getLongitudeE6() - ll2mc.getLongitudeE6()) * latitudeE6) + ll2mc.getLongitudeE6()));
    }
}
