package com.oplus.gallery.foundation.ui.gesture;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.aiunit.vision.cy8;
import com.oplus.aiunit.vision.jy8;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.l9e;

/* loaded from: classes9.dex */
public class GestureRecognizerView extends View implements l9e, cy8.a {

    /* renamed from: a  reason: collision with root package name */
    public final jy8 f14002a;
    public final RectF b = new RectF();
    public cy8 c;
    public b d;
    public a e;

    /* loaded from: classes9.dex */
    public interface a {
        void a();
    }

    /* loaded from: classes9.dex */
    public interface b {
        boolean a();

        boolean b(float f, float f2, float f3, float f4, kdj kdj);

        boolean c(float f, float f2);

        boolean d();

        void e();

        boolean f(float f, float f2, float f3, float f4);

        void g();
    }

    public GestureRecognizerView(Context context) {
        super(context);
        jy8 jy8 = new jy8(context, this);
        this.f14002a = jy8;
        GestureDetector gestureDetector = jy8.c;
        gestureDetector.setIsLongpressEnabled(false);
        gestureDetector.setOnDoubleTapListener(null);
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        b bVar = this.d;
        if (bVar != null) {
            return bVar.b(f, f2, f3, f6, kdj);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean g() {
        return false;
    }

    public void h() {
        r();
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        b bVar = this.d;
        if (bVar != null) {
            return bVar.f(f, f2, f3, f6);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        b bVar = this.d;
        if (bVar != null) {
            return bVar.a();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.t5n.a
    public boolean n(MotionEvent motionEvent) {
        cy8 cy8 = this.c;
        if (cy8 != null) {
            cy8.K();
            this.c.N();
        }
        b bVar = this.d;
        if (bVar == null) {
            return false;
        }
        motionEvent.getX();
        motionEvent.getY();
        bVar.g();
        return false;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean o() {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        b bVar = this.d;
        if (bVar == null) {
            return false;
        }
        motionEvent.getX();
        motionEvent.getY();
        return bVar.d();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        b bVar = this.d;
        if (bVar != null) {
            return bVar.c(f, f2);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f14002a.a(motionEvent);
    }

    public final void r() {
        a aVar = this.e;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void s() {
        cy8 cy8 = this.c;
        if (cy8 != null) {
            RectF q = cy8.q();
            RectF rectF = this.b;
            if (!q.equals(rectF)) {
                rectF.set(q);
            }
        }
    }

    public void setGLInvalidateRequest(a aVar) {
        this.e = aVar;
    }

    public void setGestureAnimator(cy8 cy8) {
        if (cy8 != null) {
            RectF u = cy8.u();
            RectF t = cy8.t();
            float max = Math.max(t.left, u.left);
            float max2 = Math.max(t.top, u.top);
            float min = Math.min(t.right, u.right);
            float min2 = Math.min(t.bottom, u.bottom);
            if (max > min) {
                min = max;
                max = min;
            }
            if (max2 > min2) {
                max2 = min2;
                min2 = max2;
            }
            this.c = cy8;
            this.b.set(cy8.q());
            this.c.d(this);
            this.c.P(max, max2, min, min2);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.f14002a.c.setIsLongpressEnabled(z);
    }

    public void setSimpleGestureListener(b bVar) {
        this.d = bVar;
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public void c(int i) {
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public void m(int i) {
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public void onAnimationStart(int i) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
