package com.baidu.platform.comapi.map.c0;

import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.c0.e.a;

/* compiled from: GestureController.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private MapController f1122a;
    private com.baidu.platform.comapi.map.c0.e.b b;
    private com.baidu.platform.comapi.map.c0.e.a c;
    a.AbstractC0048a d = new a();

    /* compiled from: GestureController.java */
    /* loaded from: classes.dex */
    public class a implements a.AbstractC0048a {
        public a() {
        }

        @Override // com.baidu.platform.comapi.map.c0.e.a.AbstractC0048a
        public boolean a(com.baidu.platform.comapi.map.c0.e.a aVar) {
            if (!b.this.f1122a.isTwoTouchClickZoomEnabled()) {
                return false;
            }
            b.this.f1122a.setActingTwoClickZoom(true);
            b.this.f1122a.getGestureMonitor().b(b.this.f1122a.getZoomLevel() - 1.0f);
            b.this.f1122a.mapStatusChangeStart();
            b.this.f1122a.MapMsgProc(8193, 4, 0);
            if (b.this.f1122a.isNaviMode() && b.this.f1122a.getNaviMapViewListener() != null) {
                b.this.f1122a.getNaviMapViewListener().onAction(521, null);
            }
            return true;
        }
    }

    public b(MapController mapController) {
        this.f1122a = mapController;
        this.b = new com.baidu.platform.comapi.map.c0.e.b(new com.baidu.platform.comapi.map.c0.f.b(mapController));
        this.c = new com.baidu.platform.comapi.map.c0.e.a(this.d, mapController);
    }

    public void a(MotionEvent motionEvent) {
        this.b.b(motionEvent);
        this.c.b(motionEvent);
    }
}
