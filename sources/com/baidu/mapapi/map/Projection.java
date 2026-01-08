package com.baidu.mapapi.map;

import android.graphics.Point;
import android.graphics.PointF;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.b;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* loaded from: classes.dex */
public final class Projection {

    /* renamed from: a  reason: collision with root package name */
    private b f706a;

    public Projection(b bVar) {
        this.f706a = bVar;
    }

    public LatLng fromScreenLocation(Point point) {
        b bVar;
        if (point == null || (bVar = this.f706a) == null) {
            return null;
        }
        return CoordUtil.mc2ll(bVar.a(point.x, point.y));
    }

    public Point geoPoint3toScreenLocation(LatLng latLng, int i) {
        if (latLng == null || this.f706a == null || i < 0) {
            return null;
        }
        return this.f706a.a(CoordUtil.ll2mc(latLng), i);
    }

    public float metersToEquatorPixels(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        return (float) (((double) f) / this.f706a.E());
    }

    public PointF toOpenGLLocation(LatLng latLng, MapStatus mapStatus) {
        if (latLng == null || mapStatus == null) {
            return null;
        }
        GeoPoint ll2mc = CoordUtil.ll2mc(latLng);
        s sVar = mapStatus.c;
        return new PointF((float) (ll2mc.getLongitudeE6() - sVar.d), (float) (ll2mc.getLatitudeE6() - sVar.e));
    }

    public PointF toOpenGLNormalization(LatLng latLng, MapStatus mapStatus) {
        if (latLng == null || mapStatus == null) {
            return null;
        }
        GeoPoint ll2mc = CoordUtil.ll2mc(latLng);
        s.a aVar = mapStatus.c.k;
        return new PointF((float) ((((ll2mc.getLongitudeE6() - ((double) aVar.f932a)) * 2.0d) / ((double) Math.abs(aVar.b - aVar.f932a))) - 1.0d), (float) ((((ll2mc.getLatitudeE6() - ((double) aVar.d)) * 2.0d) / ((double) Math.abs(aVar.c - aVar.d))) - 1.0d));
    }

    public Point toScreenLocation(LatLng latLng) {
        if (latLng == null || this.f706a == null) {
            return null;
        }
        return this.f706a.a(CoordUtil.ll2mc(latLng));
    }
}
