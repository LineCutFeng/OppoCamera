package com.baidu.platform.comapi.map.c0.e;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.c0.a;
import com.baidu.platform.comapi.map.v;
import java.util.List;

/* compiled from: ClickDetector.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private long f1128a = 0;
    private boolean b = false;
    private a.C0047a c;
    private MapController d;
    private AbstractC0048a e;

    /* compiled from: ClickDetector.java */
    /* renamed from: com.baidu.platform.comapi.map.c0.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0048a {
        boolean a(a aVar);
    }

    public a(AbstractC0048a aVar, MapController mapController) {
        this.e = aVar;
        this.d = mapController;
    }

    private void a(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2 && this.c != null) {
            a.C0047a a2 = a.C0047a.a(motionEvent);
            a.C0047a aVar = new a.C0047a(this.c.f1118a, a2.f1118a);
            a.C0047a aVar2 = new a.C0047a(this.c.b, a2.b);
            int i = (Math.abs(aVar.b()) > 20.0d ? 1 : (Math.abs(aVar.b()) == 20.0d ? 0 : -1));
            boolean z = i < 0 && Math.abs(aVar2.b()) < 20.0d;
            boolean z2 = System.currentTimeMillis() - this.f1128a < 200;
            if (this.d != null) {
                float x = motionEvent.getX(1) - motionEvent.getX(0);
                float y = motionEvent.getY(1) - motionEvent.getY();
                Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                Point point2 = new Point((int) (motionEvent.getRawX() + x), (int) (motionEvent.getRawY() + y));
                this.d.getMapView();
                if (z && z2 && this.b) {
                    List<v> listeners = this.d.getListeners();
                    s mapStatusInner = this.d.getMapStatusInner();
                    if (listeners != null) {
                        for (int i2 = 0; i2 < listeners.size(); i2++) {
                            v vVar = listeners.get(i2);
                            if (vVar != null && vVar.a(point, point2, mapStatusInner)) {
                                return;
                            }
                        }
                    }
                    this.e.a(this);
                }
            }
        }
    }

    private void c(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2) {
            this.c = a.C0047a.a(motionEvent);
            this.b = true;
        }
    }

    public void b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 5) {
                if (action != 6) {
                    if (action != 261) {
                        if (action != 262) {
                            return;
                        }
                    }
                }
                a(motionEvent);
                a();
                return;
            }
            c(motionEvent);
            return;
        }
        this.f1128a = System.currentTimeMillis();
    }

    private void a() {
        this.b = false;
        this.c = null;
        this.f1128a = 0;
    }
}
