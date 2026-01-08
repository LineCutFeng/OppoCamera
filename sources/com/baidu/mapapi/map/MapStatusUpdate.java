package com.baidu.mapapi.map;

import android.graphics.Point;
import android.util.Log;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.b;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* loaded from: classes.dex */
public final class MapStatusUpdate {

    /* renamed from: a  reason: collision with root package name */
    private static final String f671a = "MapStatusUpdate";
    private int b;
    MapStatus c;
    LatLng d;
    LatLngBounds e;
    int f;
    int g;
    float h;
    int i;
    int j;
    float k;
    Point l;
    int m = 0;
    int n = 0;
    int o = 0;
    int p = 0;

    private MapStatusUpdate() {
    }

    public MapStatus a(b bVar, MapStatus mapStatus) {
        Point point;
        if (bVar == null || mapStatus == null) {
            return null;
        }
        Point point2 = mapStatus.targetScreen;
        Point point3 = bVar.X;
        if (point3 != null) {
            if (!(point2 == null || (point = bVar.W) == null || (point.x == point3.x && point.y == point3.y))) {
                point2 = point;
            }
            bVar.X = null;
        } else {
            bVar.W = point2;
        }
        switch (this.b) {
            case 1:
                MapStatus mapStatus2 = this.c;
                if (mapStatus2.targetScreen != null) {
                    return mapStatus2;
                }
                MapStatus mapStatus3 = this.c;
                return new MapStatus(mapStatus3.rotate, mapStatus3.target, mapStatus3.overlook, mapStatus3.zoom, point2, mapStatus3.bound);
            case 2:
                return new MapStatus(mapStatus.rotate, this.d, mapStatus.overlook, mapStatus.zoom, point2, null);
            case 3:
                LatLngBounds latLngBounds = this.e;
                if (latLngBounds == null) {
                    return null;
                }
                GeoPoint ll2mc = CoordUtil.ll2mc(latLngBounds.southwest);
                GeoPoint ll2mc2 = CoordUtil.ll2mc(this.e.northeast);
                double longitudeE6 = ll2mc.getLongitudeE6();
                double latitudeE6 = ll2mc2.getLatitudeE6();
                double longitudeE62 = ll2mc2.getLongitudeE6();
                int latitudeE62 = (int) ll2mc.getLatitudeE6();
                WinRound winRound = mapStatus.c.j;
                return new MapStatus(mapStatus.rotate, this.e.getCenter(), mapStatus.overlook, bVar.a((int) longitudeE6, (int) latitudeE6, (int) longitudeE62, latitudeE62, winRound.right - winRound.left, winRound.bottom - winRound.top), point2, null);
            case 4:
                return new MapStatus(mapStatus.rotate, this.d, mapStatus.overlook, this.h, point2, null);
            case 5:
                GeoPoint a2 = bVar.a((bVar.D() / 2) + this.i, (bVar.q() / 2) + this.j);
                return new MapStatus(mapStatus.rotate, CoordUtil.mc2ll(a2), mapStatus.overlook, mapStatus.zoom, point2, a2.getLongitudeE6(), a2.getLatitudeE6(), null);
            case 6:
                return new MapStatus(mapStatus.rotate, mapStatus.target, mapStatus.overlook, mapStatus.zoom + this.k, point2, mapStatus.b(), mapStatus.c(), null);
            case 7:
                Point point4 = this.l;
                return new MapStatus(mapStatus.rotate, CoordUtil.mc2ll(bVar.a(point4.x, point4.y)), mapStatus.overlook, this.k + mapStatus.zoom, this.l, null);
            case 8:
                return new MapStatus(mapStatus.rotate, mapStatus.target, mapStatus.overlook, this.h, point2, mapStatus.b(), mapStatus.c(), null);
            case 9:
                LatLngBounds latLngBounds2 = this.e;
                if (latLngBounds2 == null) {
                    return null;
                }
                GeoPoint ll2mc3 = CoordUtil.ll2mc(latLngBounds2.southwest);
                GeoPoint ll2mc4 = CoordUtil.ll2mc(this.e.northeast);
                return new MapStatus(mapStatus.rotate, this.e.getCenter(), mapStatus.overlook, bVar.a((int) ll2mc3.getLongitudeE6(), (int) ll2mc4.getLatitudeE6(), (int) ll2mc4.getLongitudeE6(), (int) ll2mc3.getLatitudeE6(), this.f, this.g), point2, null);
            case 10:
                if (this.e == null) {
                    return null;
                }
                int D = (bVar.D() - this.m) - this.o;
                if (D < 0) {
                    D = bVar.D();
                    Log.e(f671a, "Bound paddingLeft or paddingRight too larger, please check");
                }
                int q = (bVar.q() - this.n) - this.p;
                if (q < 0) {
                    q = bVar.q();
                    Log.e(f671a, "Bound paddingTop or paddingBottom too larger, please check");
                }
                float a3 = a(this.e, bVar, D, q);
                LatLng a4 = a(this.e, bVar, a(a3));
                if (a4 == null) {
                    Log.e(f671a, "Bound center error");
                    return null;
                }
                bVar.X = new Point((D / 2) + this.m, (q / 2) + this.n);
                boolean a5 = a(this.e, bVar);
                boolean a6 = a(this.m, this.n, this.o, this.p, bVar);
                if (a5 || a6) {
                    MapStatus mapStatus4 = new MapStatus(0.0f, a4, mapStatus.overlook, a3, bVar.X, null);
                    bVar.a(a(mapStatus4));
                    return mapStatus4;
                } else if (bVar.r() != null) {
                    return bVar.r().c;
                } else {
                    return null;
                }
            case 11:
                if (this.e == null) {
                    return null;
                }
                int D2 = (bVar.D() - this.m) - this.o;
                if (D2 < 0) {
                    D2 = bVar.D();
                    Log.e(f671a, "Bound paddingLeft or paddingRight too larger, please check");
                }
                int q2 = (bVar.q() - this.n) - this.p;
                if (q2 < 0) {
                    q2 = bVar.q();
                    Log.e(f671a, "Bound paddingTop or paddingBottom too larger, please check");
                }
                GeoPoint ll2mc5 = CoordUtil.ll2mc(this.e.southwest);
                GeoPoint ll2mc6 = CoordUtil.ll2mc(this.e.northeast);
                float a7 = bVar.a((int) ll2mc5.getLongitudeE6(), (int) ll2mc6.getLatitudeE6(), (int) ll2mc6.getLongitudeE6(), (int) ll2mc5.getLatitudeE6(), D2, q2);
                bVar.X = new Point((D2 / 2) + this.m, (q2 / 2) + this.n);
                return new MapStatus(0.0f, this.e.getCenter(), mapStatus.overlook, a7, bVar.X, null);
            default:
                return null;
        }
    }

    public MapStatusUpdate(int i) {
        this.b = i;
    }

    private float a(LatLngBounds latLngBounds, b bVar, int i, int i2) {
        GeoPoint ll2mc = CoordUtil.ll2mc(latLngBounds.southwest);
        GeoPoint ll2mc2 = CoordUtil.ll2mc(latLngBounds.northeast);
        int longitudeE6 = (int) ll2mc.getLongitudeE6();
        int latitudeE6 = (int) ll2mc.getLatitudeE6();
        return bVar.a(longitudeE6, (int) ll2mc2.getLatitudeE6(), (int) ll2mc2.getLongitudeE6(), latitudeE6, i, i2);
    }

    private boolean a(LatLngBounds latLngBounds, b bVar) {
        MapStatusUpdate r = bVar.r();
        if (r == null) {
            return true;
        }
        LatLng latLng = latLngBounds.southwest;
        double d = latLng.latitude;
        double d2 = latLng.longitude;
        LatLng latLng2 = latLngBounds.northeast;
        double d3 = latLng2.latitude;
        double d4 = latLng2.longitude;
        LatLngBounds latLngBounds2 = r.e;
        LatLng latLng3 = latLngBounds2.southwest;
        double d5 = latLng3.latitude;
        double d6 = latLng3.longitude;
        LatLng latLng4 = latLngBounds2.northeast;
        return (d == d5 && d2 == d6 && d3 == latLng4.latitude && d4 == latLng4.longitude) ? false : true;
    }

    private boolean a(int i, int i2, int i3, int i4, b bVar) {
        MapStatusUpdate r = bVar.r();
        if (r != null && i == r.m && i2 == r.n && i3 == r.o && i4 == r.p) {
            return false;
        }
        return true;
    }

    private LatLng a(LatLngBounds latLngBounds, b bVar, float f) {
        double d;
        double d2;
        double latitudeE6;
        if (latLngBounds == null || bVar == null) {
            return null;
        }
        GeoPoint ll2mc = CoordUtil.ll2mc(latLngBounds.getCenter());
        int i = this.m;
        double d3 = (double) (((float) i) * f);
        int i2 = this.o;
        double d4 = (double) (((float) i2) * f);
        double d5 = (double) (((float) this.n) * f);
        double d6 = (double) (((float) this.p) * f);
        if (i > i2) {
            d = ll2mc.getLongitudeE6() - ((d3 - d4) / 2.0d);
        } else if (i < i2) {
            d = ll2mc.getLongitudeE6() + ((d4 - d3) / 2.0d);
        } else {
            d = ll2mc.getLongitudeE6();
        }
        int i3 = this.n;
        int i4 = this.p;
        if (i3 < i4) {
            latitudeE6 = ll2mc.getLatitudeE6() - ((d6 - d5) / 2.0d);
        } else if (i3 > i4) {
            latitudeE6 = ll2mc.getLatitudeE6();
            d5 -= d6;
        } else {
            d2 = ll2mc.getLatitudeE6();
            return CoordUtil.mc2ll(new GeoPoint(d2, d));
        }
        d2 = (d5 / 2.0d) + latitudeE6;
        return CoordUtil.mc2ll(new GeoPoint(d2, d));
    }

    private MapStatusUpdate a(MapStatus mapStatus) {
        MapStatusUpdate mapStatusUpdate = new MapStatusUpdate();
        synchronized (this) {
            mapStatusUpdate.c = mapStatus;
            mapStatusUpdate.e = this.e;
            mapStatusUpdate.m = this.m;
            mapStatusUpdate.n = this.n;
            mapStatusUpdate.o = this.o;
            mapStatusUpdate.p = this.p;
        }
        return mapStatusUpdate;
    }

    private float a(float f) {
        return (float) (Math.pow(2.0d, (double) (18.0f - f)) / ((double) SysOSUtil.getDensityDpi()));
    }
}
