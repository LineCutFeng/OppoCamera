package com.baidu.platform.comapi.map.c0;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.IllegalFormatException;

/* compiled from: GestureMonitor.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private float f1124a;
    private StringBuffer b = new StringBuffer();
    private StringBuffer c = new StringBuffer();
    private MapController d;

    /* compiled from: GestureMonitor.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1125a;

        static {
            int[] iArr = new int[b.values().length];
            f1125a = iArr;
            try {
                iArr[b.MOVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1125a[b.FLING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1125a[b.ZOOM_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1125a[b.ZOOM_IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1125a[b.ROTATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1125a[b.DOUBLE_CLICK_ZOOM_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1125a[b.TWO_CLICK_ZOOM_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1125a[b.MOVE_OVERLOOK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: GestureMonitor.java */
    /* loaded from: classes.dex */
    public enum b {
        ZOOM_OUT,
        ZOOM_IN,
        FLING,
        MOVE,
        ROTATE,
        DOUBLE_CLICK_ZOOM_IN,
        TWO_CLICK_ZOOM_OUT,
        MOVE_OVERLOOK
    }

    public c(MapController mapController) {
        this.d = mapController;
    }

    private void d(float f) {
        this.f1124a = f;
    }

    private boolean e(float f) {
        if (f < this.f1124a) {
            return true;
        }
        return false;
    }

    private boolean f(float f) {
        if (f > this.f1124a) {
            return true;
        }
        return false;
    }

    public void a() {
        a(b.FLING);
    }

    public void b(float f) {
        a(b.TWO_CLICK_ZOOM_OUT);
        d(f);
    }

    public void c(float f) {
        if (f(f)) {
            a(b.ZOOM_OUT);
        }
        if (e(f)) {
            a(b.ZOOM_IN);
        }
        d(f);
    }

    public void a(float f) {
        a(b.DOUBLE_CLICK_ZOOM_IN);
        d(f);
    }

    public void d() {
        a(b.MOVE);
    }

    public void b() {
        a(b.MOVE_OVERLOOK);
    }

    private void a(b bVar) {
        MapViewInterface mapView;
        String str;
        MapController mapController = this.d;
        if (mapController != null && (mapView = mapController.getMapView()) != null) {
            GeoPoint mapCenter = mapView.getMapCenter();
            try {
                str = String.format("(%s,%d,%d,%d,%d)", b(bVar), Double.valueOf(mapCenter.getLongitudeE6()), Double.valueOf(mapCenter.getLatitudeE6()), Integer.valueOf((int) mapView.getZoomLevel()), Long.valueOf(System.currentTimeMillis()));
            } catch (IllegalFormatException unused) {
                str = b(bVar);
            }
            StringBuffer stringBuffer = this.b;
            if (stringBuffer != null) {
                stringBuffer.append(str);
                StringBuffer stringBuffer2 = this.c;
                if (stringBuffer2 != null) {
                    stringBuffer2.append(b(bVar));
                }
            }
        }
    }

    private String b(b bVar) {
        switch (a.f1125a[bVar.ordinal()]) {
            case 1:
            case 2:
                return "0";
            case 3:
                return "1";
            case 4:
                return "2";
            case 5:
                return "3";
            case 6:
                return "4";
            case 7:
                return TrackHelper.VALUE_SOURCE_QQ_0;
            case 8:
                return TrackHelper.VALUE_SOURCE_QQ_1;
            default:
                return "";
        }
    }

    public void c() {
        a(b.ROTATE);
    }
}
