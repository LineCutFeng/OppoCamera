package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.aiunit.vision.ull;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: TouchEventSource.kt */
/* loaded from: classes8.dex */
public final class r44 implements okm {

    /* renamed from: a  reason: collision with root package name */
    public View f9271a;
    public hy8 b;
    public boolean d;
    public final g38 e;
    public final Matrix f;
    public final ull c = new ull();
    public final float[] g = new float[9];

    public r44() {
        g38 g38 = new g38();
        g38.s();
        this.e = g38;
        Matrix matrix = new Matrix();
        matrix.reset();
        this.f = matrix;
    }

    @Override // com.oplus.aiunit.vision.okm
    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            hy8 hy8 = this.b;
            if (hy8 != null) {
                hy8.d.setIsLongpressEnabled(z);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.okm
    public final void b(tsm tsm) {
        Intrinsics.checkNotNullParameter(tsm, "touchEventPort");
        ull ull = this.c;
        ull.getClass();
        Intrinsics.checkNotNullParameter(tsm, "listener");
        pc7 pc7 = ull.f10860a;
        pc7.getClass();
        Intrinsics.checkNotNullParameter(tsm, "listener");
        synchronized (pc7.b) {
            if (pc7.f8428a.contains(tsm)) {
                pc7.b.add(tsm);
            }
            if (pc7.c.contains(tsm)) {
                pc7.b.add(tsm);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.okm
    public final void c() {
        ull ull = this.c;
        ull.getClass();
        for (ull.a aVar : SequencesKt.generateSequence(new jml(ull))) {
            if (aVar instanceof ull.a.c) {
                ull.g();
                ull.f(new aml(aVar));
                ((ull.a.c) aVar).f10863a.recycle();
            } else if (aVar instanceof ull.a.f) {
                ull.f(new bml(aVar));
                ((ull.a.f) aVar).f10866a.recycle();
            } else if (aVar instanceof ull.a.n) {
                ull.f(new cml(aVar));
                ((ull.a.n) aVar).f10874a.recycle();
            } else if (aVar instanceof ull.a.k) {
                ull.f(new dml(aVar));
                ((ull.a.k) aVar).f10871a.recycle();
            } else if (aVar instanceof ull.a.m) {
                ull.f(new eml(aVar));
                ((ull.a.m) aVar).f10873a.recycle();
            } else if (aVar instanceof ull.a.j) {
                ull.f(new fml(aVar));
                ull.a.j jVar = (ull.a.j) aVar;
                MotionEvent motionEvent = jVar.f10870a;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
                jVar.b.recycle();
            } else if (aVar instanceof ull.a.e) {
                ull.f(new gml(aVar));
                ((ull.a.e) aVar).f10865a.recycle();
            } else if (aVar instanceof ull.a.d) {
                ull.f(new hml(aVar));
                ull.a.d dVar = (ull.a.d) aVar;
                MotionEvent motionEvent2 = dVar.f10864a;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                dVar.b.recycle();
            } else if (aVar instanceof ull.a.l) {
                ull.f(new iml(aVar));
                ((ull.a.l) aVar).f10872a.recycle();
            } else if (aVar instanceof ull.a.C0489a) {
                ull.f(new vll(aVar));
                ((ull.a.C0489a) aVar).f10861a.recycle();
            } else if (aVar instanceof ull.a.b) {
                ull.f(new wll(aVar));
                ((ull.a.b) aVar).f10862a.recycle();
            } else if (aVar instanceof ull.a.g) {
                ull.f(new xll(aVar));
            } else if (aVar instanceof ull.a.i) {
                ull.f(new yll(aVar));
            } else if (aVar instanceof ull.a.h) {
                ull.f(new zll(aVar));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.okm
    public final void d(tsm tsm) {
        Intrinsics.checkNotNullParameter(tsm, "touchEventPort");
        ull ull = this.c;
        ull.getClass();
        Intrinsics.checkNotNullParameter(tsm, "listener");
        pc7 pc7 = ull.f10860a;
        pc7.getClass();
        Intrinsics.checkNotNullParameter(tsm, "listener");
        if (!pc7.f8428a.contains(tsm) && !pc7.c.contains(tsm)) {
            synchronized (pc7.f8428a) {
                pc7.f8428a.add(tsm);
            }
        }
    }

    public final void e() {
        View view = this.f9271a;
        if (view != null) {
            view.setOnTouchListener(null);
        }
        hy8 hy8 = this.b;
        if (hy8 != null) {
            long currentTimeMillis = System.currentTimeMillis();
            MotionEvent obtain = MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 3, 0.0f, 0.0f, 0);
            Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
            hy8.f(obtain);
        }
        this.f9271a = null;
    }
}
