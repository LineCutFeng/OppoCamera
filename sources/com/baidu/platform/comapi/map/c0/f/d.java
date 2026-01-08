package com.baidu.platform.comapi.map.c0.f;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.c0.a;
import com.baidu.platform.comapi.map.c0.e.b;
import com.baidu.platform.comapi.map.v;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* compiled from: ZoomRotateOpt.java */
/* loaded from: classes.dex */
public class d extends a {
    private GeoPoint b;
    private int c;
    private float d;
    private a.c f;
    private a.c g;
    private b i;
    private Queue<a.c> e = new LinkedList();
    private boolean h = false;
    private boolean j = false;
    private double k = 0.0d;
    private boolean l = false;
    private long m = 0;

    public d(MapController mapController) {
        super(mapController);
    }

    private void b(MapStatus mapStatus) {
        boolean z;
        boolean z2;
        int i;
        b bVar = this.i;
        double abs = Math.abs(new a.c(new a.C0047a(bVar.b.f1118a, bVar.c.f1118a), this.i.b).f1120a);
        b bVar2 = this.i;
        double abs2 = Math.abs(new a.c(new a.C0047a(bVar2.b.b, bVar2.c.b), this.i.b).f1120a);
        double d = this.k;
        boolean z3 = false;
        if (d == 0.0d || d * this.g.b >= 0.0d) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (this.j) {
                mapStatus.rotation = (int) ((((double) this.c) + this.f.f1120a) % 360.0d);
            } else {
                double d2 = this.g.b;
                if ((d2 >= 1.0d || abs <= 60.0d) && (d2 <= 1.0d || Math.abs(abs - 180.0d) <= 60.0d)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                double d3 = this.g.b;
                if ((d3 > 1.0d && abs2 > 60.0d) || (d3 < 1.0d && Math.abs(abs2 - 180.0d) > 60.0d)) {
                    z3 = true;
                }
                if (z2 || z3) {
                    double abs3 = Math.abs(this.f.f1120a);
                    if (MapController.isCompass) {
                        i = 30;
                    } else {
                        i = 10;
                    }
                    if (abs3 > ((double) i)) {
                        this.j = true;
                        this.f1130a.getGestureMonitor().c();
                        this.c = (int) (((double) this.c) - this.f.f1120a);
                        if (MapController.isCompass) {
                            this.l = true;
                            com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.a());
                        }
                    }
                }
            }
            this.k = this.g.b;
        }
    }

    private void c(MapStatus mapStatus) {
        float log = this.d + ((float) (Math.log(this.f.b) / Math.log(2.0d)));
        mapStatus.level = log;
        if (log < 4.0f) {
            log = 4.0f;
        }
        mapStatus.level = log;
        if (log > 22.0f) {
            log = 22.0f;
        }
        mapStatus.level = log;
    }

    @Override // com.baidu.platform.comapi.map.c0.f.a
    public void a(b bVar) {
        MapViewInterface mapView = this.f1130a.getMapView();
        if (mapView != null) {
            MapStatus mapStatus = this.f1130a.getMapStatus();
            a.b a2 = bVar.f1129a.a();
            this.b = mapView.getProjection().fromPixels((int) a2.f1119a, (int) a2.b);
            this.d = this.f1130a.getZoomLevel();
            this.c = mapStatus.rotation;
            this.k = 0.0d;
        }
    }

    @Override // com.baidu.platform.comapi.map.c0.f.a
    public void a(b bVar, MotionEvent motionEvent) {
        this.i = bVar;
        this.f = new a.c(bVar.f1129a, bVar.c);
        this.g = new a.c(bVar.b, bVar.c);
        List<v> listeners = this.f1130a.getListeners();
        if (listeners != null) {
            s mapStatusInner = this.f1130a.getMapStatusInner();
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y = motionEvent.getY(1) - motionEvent.getY(0);
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x), (int) (motionEvent.getRawY() + y));
            for (int i = 0; i < listeners.size(); i++) {
                v vVar = listeners.get(i);
                if (vVar != null && vVar.d(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        MapStatus mapStatus = this.f1130a.getMapStatus();
        if (this.f1130a.isEnableZoom()) {
            c(mapStatus);
        }
        if (this.f1130a.is3DGestureEnable() && this.f1130a.getMapControlMode() != MapController.MapControlMode.STREET) {
            b(mapStatus);
        }
        if (mapStatus.overlooking == 0.0d && this.f1130a.isCanTouchMove()) {
            a(mapStatus);
        }
        this.f1130a.setMapStatus(mapStatus);
        if (this.f1130a.isNaviMode() && this.f1130a.getNaviMapViewListener() != null) {
            this.f1130a.getNaviMapViewListener().onAction(520, null);
        }
        this.f1130a.mapStatusChangeStart();
        if (this.e.size() >= 10) {
            this.e.poll();
        }
        this.e.offer(this.g);
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.d());
        this.m = System.currentTimeMillis();
    }

    private void a(MapStatus mapStatus) {
        MapViewInterface mapView;
        a.b bVar;
        com.baidu.platform.comapi.basestruct.Point pixels;
        a.b bVar2;
        com.baidu.platform.comapi.basestruct.Point pixels2;
        if (this.b == null) {
            return;
        }
        if (Math.abs(this.g.c.f1121a) > 0.0d || Math.abs(this.g.c.b) > 0.0d) {
            a.b a2 = this.i.f1129a.a();
            a.b a3 = this.i.c.a();
            double d = a3.f1119a - a2.f1119a;
            double d2 = a3.b - a2.b;
            double sqrt = Math.sqrt((d2 * d2) + (d * d));
            if ((MapController.isCompass && sqrt < 100.0d) || (mapView = this.f1130a.getMapView()) == null) {
                return;
            }
            if (MapController.isCompass || this.l) {
                this.l = false;
                com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.a());
                MapController mapController = this.f1130a;
                if (mapController == null || mapController.getPointGesturesCenter() == null) {
                    MapController mapController2 = this.f1130a;
                    if (mapController2 == null || mapController2.getLatLngGesturesCenter() == null) {
                        bVar = this.i.c.a();
                    } else {
                        GeoPoint ll2mc = CoordUtil.ll2mc(this.f1130a.getLatLngGesturesCenter());
                        if (ll2mc != null && (pixels = this.f1130a.getMapView().getProjection().toPixels(ll2mc, null)) != null) {
                            Point point = new Point(pixels.getIntX(), pixels.getIntY());
                            this.b = ll2mc;
                            bVar = new a.b((double) point.x, (double) point.y);
                        } else {
                            return;
                        }
                    }
                } else {
                    Point pointGesturesCenter = this.f1130a.getPointGesturesCenter();
                    if (pointGesturesCenter != null) {
                        bVar = new a.b((double) pointGesturesCenter.x, (double) pointGesturesCenter.y);
                    } else {
                        return;
                    }
                }
                if (bVar != null) {
                    this.b = mapView.getProjection().fromPixels((int) bVar.f1119a, (int) bVar.b);
                    return;
                }
                return;
            }
            MapController mapController3 = this.f1130a;
            if (mapController3 == null || mapController3.getPointGesturesCenter() == null) {
                MapController mapController4 = this.f1130a;
                if (mapController4 == null || mapController4.getLatLngGesturesCenter() == null) {
                    MapController mapController5 = this.f1130a;
                    if (mapController5 == null) {
                        return;
                    }
                    if (mapController5.isEnableZoom() || this.f1130a.is3DGestureEnable()) {
                        bVar2 = this.i.c.a();
                    } else {
                        return;
                    }
                } else {
                    GeoPoint ll2mc2 = CoordUtil.ll2mc(this.f1130a.getLatLngGesturesCenter());
                    if (ll2mc2 != null && (pixels2 = this.f1130a.getMapView().getProjection().toPixels(ll2mc2, null)) != null) {
                        Point point2 = new Point(pixels2.getIntX(), pixels2.getIntY());
                        this.b = ll2mc2;
                        bVar2 = new a.b((double) point2.x, (double) point2.y);
                    } else {
                        return;
                    }
                }
            } else {
                Point pointGesturesCenter2 = this.f1130a.getPointGesturesCenter();
                if (pointGesturesCenter2 != null) {
                    this.b = mapView.getProjection().fromPixels(pointGesturesCenter2.x, pointGesturesCenter2.y);
                    bVar2 = new a.b((double) pointGesturesCenter2.x, (double) pointGesturesCenter2.y);
                } else {
                    return;
                }
            }
            if (bVar2 != null) {
                mapStatus.centerPtX = this.b.getLongitude();
                mapStatus.centerPtY = this.b.getLatitude();
                mapStatus.xOffset = (float) (bVar2.f1119a - ((double) (((float) ((this.f1130a.getScreenWidth() / 2) + mapStatus.winRound.left)) + mapStatus.xScreenOffset)));
                mapStatus.yOffset = ((float) (bVar2.b - ((double) (((float) ((this.f1130a.getScreenHeight() / 2) + mapStatus.winRound.top)) + mapStatus.yScreenOffset)))) * -1.0f;
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.c0.f.a
    public void a(b bVar, Pair<a.d, a.d> pair) {
        double d;
        double d2;
        MapViewInterface mapView = this.f1130a.getMapView();
        if (mapView != null) {
            MapStatus mapStatus = this.f1130a.getMapStatus();
            int x = (int) bVar.d.getX();
            int y = (int) bVar.d.getY();
            if (x < 0) {
                x = 0;
            }
            if (y < 0) {
                y = 0;
            }
            GeoPoint fromPixels = mapView.getProjection().fromPixels((int) (((float) ((this.f1130a.getScreenWidth() / 2) + mapStatus.winRound.left)) + mapStatus.xScreenOffset), (int) (((float) ((this.f1130a.getScreenHeight() / 2) + mapStatus.winRound.top)) + mapStatus.yScreenOffset));
            if (fromPixels != null) {
                double longitude = fromPixels.getLongitude();
                d = fromPixels.getLatitude();
                d2 = longitude;
            } else {
                d2 = 0.0d;
                d = 0.0d;
            }
            this.f1130a.MapMsgProc(5, 1, (y << 16) | x, 0, 0, d2, d, 0.0d, 0.0d);
            this.f1130a.getGestureMonitor().c(this.f1130a.getZoomLevel());
            if (System.currentTimeMillis() - this.m <= 100) {
                MapController mapController = this.f1130a;
                if (mapController.mIsInertialAnimation && mapController.isEnableZoom()) {
                    a(this.f1130a.getMapStatus(), bVar, pair);
                }
            }
        }
    }

    private int a() {
        if (!this.j) {
            return 0;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.e);
        if (linkedList.size() < 2) {
            return 0;
        }
        int i = (int) (((a.c) linkedList.get(linkedList.size() - 2)).f1120a * 8.0d);
        if (i >= 180) {
            return 179;
        }
        if (i <= -180) {
            return -179;
        }
        return i;
    }

    private void a(MapStatus mapStatus, int i) {
        if (i != 0) {
            mapStatus.rotation = (mapStatus.rotation + i) % 360;
            this.f1130a.setMapStatusWithAnimation(mapStatus, 600);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.baidu.platform.comapi.map.MapStatus r22, com.baidu.platform.comapi.map.c0.e.b r23, android.util.Pair<com.baidu.platform.comapi.map.c0.a.d, com.baidu.platform.comapi.map.c0.a.d> r24) {
        /*
        // Method dump skipped, instructions count: 517
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.map.c0.f.d.a(com.baidu.platform.comapi.map.MapStatus, com.baidu.platform.comapi.map.c0.e.b, android.util.Pair):void");
    }
}
