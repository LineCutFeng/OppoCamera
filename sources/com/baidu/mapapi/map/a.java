package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Bundle;
import android.util.LruCache;
import com.baidu.mapapi.map.BackgroundDrawMapView;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.oplus.aiunit.vision.z51;

/* compiled from: BackgroundDrawBaseRouteLayer.java */
/* loaded from: classes.dex */
class a extends b<Bundle> implements IBackgroundDrawBaseRouteLayer {

    /* renamed from: a  reason: collision with root package name */
    private c f745a;
    private Path b;
    private Point c;
    private Paint d;
    private int e = Color.parseColor("#EFEEE9");
    private int f = Color.parseColor("#9B9B9B");
    private int g = Color.parseColor("#9B9B9B");
    private final LruCache<String, b> h = new LruCache<>(2097152);

    /* compiled from: BackgroundDrawBaseRouteLayer.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final float f746a;
        private final float b;

        public b(float f, float f2) {
            this.f746a = f;
            this.b = f2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f746a == bVar.f746a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Float.hashCode(this.b) + Float.hashCode(this.f746a);
        }
    }

    /* compiled from: BackgroundDrawBaseRouteLayer.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private Bundle f747a;

        private c() {
        }

        public void a(Bundle bundle) {
            this.f747a = bundle;
        }

        public int[] b() {
            Bundle bundle = this.f747a;
            if (bundle == null) {
                return null;
            }
            return bundle.getIntArray("allPtX");
        }

        public int[] c() {
            Bundle bundle = this.f747a;
            if (bundle == null) {
                return null;
            }
            return bundle.getIntArray("allPtY");
        }

        public boolean d() {
            Bundle bundle = this.f747a;
            if (bundle != null && bundle.getInt("bIsClosedRegion", 0) == 1) {
                return true;
            }
            return false;
        }

        public boolean e() {
            if (this.f747a != null) {
                return true;
            }
            return false;
        }

        public void f() {
            this.f747a = null;
        }

        public double a() {
            Bundle bundle = this.f747a;
            if (bundle == null) {
                return 0.0d;
            }
            return bundle.getDouble("ulWidth", 0.0d);
        }
    }

    public a(Context context) {
        super(context);
    }

    private b a(int i, int i2, MapStatus mapStatus) {
        String b2 = z51.b(i, ",", i2);
        LruCache<String, b> lruCache = this.h;
        b bVar = lruCache != null ? lruCache.get(b2) : null;
        if (bVar == null) {
            toScreenLocation(i, i2, this.c);
            Point point = this.c;
            bVar = new b((float) point.x, (float) point.y);
            if (lruCache != null) {
                lruCache.put(b2, bVar);
            }
        }
        return bVar;
    }

    private void b(BackgroundDrawMapView.CanvasProxy canvasProxy) {
        int size;
        c cVar;
        MapController mapController;
        MapStatus mapStatus;
        int length;
        Bundle bundle = (Bundle) this.mEntity;
        if (!(bundle == null || (size = bundle.size()) <= 0 || (cVar = this.f745a) == null || (mapController = this.mController) == null || (mapStatus = mapController.getMapStatus()) == null)) {
            this.h.evictAll();
            char c2 = 0;
            int i = 0;
            while (i < size && getLife() != 2) {
                cVar.a(bundle.getBundle(String.valueOf(i)));
                if (cVar.e()) {
                    float a2 = (float) cVar.a();
                    boolean d = cVar.d();
                    if (d || a2 > 0.0f) {
                        if (d) {
                            a2 = 0.0f;
                        }
                        int[] b2 = cVar.b();
                        int[] c3 = cVar.c();
                        if (b2 != null && c3 != null && (length = b2.length) >= 2 && length == c3.length) {
                            this.b.reset();
                            b a3 = a(b2[c2], c3[c2], mapStatus);
                            this.b.moveTo(a3.f746a, a3.b);
                            for (int i2 = 1; i2 < length; i2++) {
                                if (getLife() != 2) {
                                    b a4 = a(b2[i2], c3[i2], mapStatus);
                                    this.b.lineTo(a4.f746a, a4.b);
                                } else {
                                    return;
                                }
                            }
                            this.d.setStrokeWidth(a2);
                            this.d.setColor(this.f);
                            this.d.setStyle(Paint.Style.STROKE);
                            if (d) {
                                this.d.setColor(this.g);
                                this.d.setStyle(Paint.Style.FILL);
                            }
                            canvasProxy.drawPath(this.b, this.d);
                            cVar.f();
                            i++;
                            c2 = 0;
                        }
                    }
                }
                i++;
                c2 = 0;
            }
        }
    }

    @Override // com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onCreate() {
        super.onCreate();
        this.f745a = new c();
        this.c = new Point(-1, -1);
        this.b = new Path();
        this.d = new Paint();
    }

    @Override // com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDraw(BackgroundDrawMapView.CanvasProxy canvasProxy) {
        MapStatus mapStatus;
        MapStatus.WinRound winRound;
        int i;
        float f;
        int min;
        MapController mapController = this.mController;
        if (mapController != null && (mapStatus = mapController.getMapStatus()) != null && (winRound = mapStatus.winRound) != null) {
            int abs = Math.abs(winRound.right - winRound.left);
            int abs2 = Math.abs(winRound.bottom - winRound.top);
            if (abs2 > 0 && abs > 0 && this.mWidth > 0 && this.mHeight > 0) {
                canvasProxy.save();
                canvasProxy.translate(((float) (this.mWidth - abs)) / 2.0f, ((float) (this.mHeight - abs2)) / 2.0f);
                int i2 = this.mWidth;
                if (!(i2 == abs || (i = this.mHeight) == abs2)) {
                    if (i2 >= abs && i >= abs2) {
                        min = Math.min(i2 / abs, i / abs2);
                    } else if (i2 > abs || i > abs2) {
                        if (i2 <= abs) {
                            f = ((float) i) / ((float) abs2);
                        } else {
                            f = ((float) i2) / ((float) abs);
                        }
                        canvasProxy.scale(f, f, ((float) this.mWidth) / 2.0f, ((float) this.mHeight) / 2.0f);
                    } else {
                        min = Math.min(abs / i2, abs2 / i);
                    }
                    f = (float) min;
                    canvasProxy.scale(f, f, ((float) this.mWidth) / 2.0f, ((float) this.mHeight) / 2.0f);
                }
                a(canvasProxy);
                b(canvasProxy);
                canvasProxy.restore();
            }
        }
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawBaseRouteLayer
    public void setBackgroundColor(int i) {
        this.e = this.mContext.getResources().getColor(i);
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawBaseRouteLayer
    public void setRouteColor(int i) {
        setRouteLineColor(i);
        setRouteSurfaceColor(i);
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawBaseRouteLayer
    public void setRouteLineColor(int i) {
        this.f = this.mContext.getResources().getColor(i);
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawBaseRouteLayer
    public void setRouteSurfaceColor(int i) {
        this.g = this.mContext.getResources().getColor(i);
    }

    private void a(BackgroundDrawMapView.CanvasProxy canvasProxy) {
        canvasProxy.drawColor(this.e);
    }
}
