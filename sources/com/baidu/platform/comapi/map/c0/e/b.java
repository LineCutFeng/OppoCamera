package com.baidu.platform.comapi.map.c0.e;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.c0.a;
import com.baidu.platform.comapi.map.c0.d;

/* compiled from: MoveDetector.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public a.C0047a f1129a;
    public a.C0047a b;
    public a.C0047a c;
    public MotionEvent d;
    private a f;
    public d e = new d();
    private boolean g = false;

    /* compiled from: MoveDetector.java */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(b bVar);

        boolean a(b bVar, MotionEvent motionEvent);

        boolean b(b bVar);
    }

    public b(a aVar) {
        this.f = aVar;
    }

    private void a() {
        this.e.b();
        this.f1129a = null;
        this.b = null;
        this.c = null;
        this.g = true;
        this.f.b(this);
    }

    private void c(MotionEvent motionEvent) {
        a.C0047a a2 = a.C0047a.a(motionEvent);
        a.C0047a aVar = this.c;
        if (aVar == null) {
            aVar = a2;
        }
        this.b = aVar;
        this.c = a2;
        if (this.f1129a == null) {
            this.f1129a = a2;
        }
    }

    public void b(MotionEvent motionEvent) {
        this.d = motionEvent;
        int action = motionEvent.getAction();
        if (action != 2) {
            if (action != 6) {
                if (action != 261) {
                    if (action != 262) {
                        return;
                    }
                } else if (!this.g) {
                    a();
                    return;
                } else {
                    return;
                }
            }
            if (this.g) {
                b();
            }
        } else if (this.g) {
            a(motionEvent);
        } else if (motionEvent.getPointerCount() == 2) {
            a();
        }
    }

    private void a(MotionEvent motionEvent) {
        this.e.a(motionEvent);
        Pair<a.d, a.d> c = this.e.c();
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        if (Math.abs(((a.d) c.first).f1121a) > 0.0d || Math.abs(((a.d) c.first).b) > 0.0d || Math.abs(((a.d) c.second).f1121a) > 0.0d || Math.abs(((a.d) c.second).b) > 0.0d) {
            c(motionEvent);
            this.f.a(this, motionEvent);
        }
    }

    private void b() {
        this.e.a();
        this.g = false;
        this.f.a(this);
    }
}
