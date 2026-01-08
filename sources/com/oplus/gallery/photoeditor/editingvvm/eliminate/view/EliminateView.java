package com.oplus.gallery.photoeditor.editingvvm.eliminate.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m9a;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v17;
import com.oplus.aiunit.vision.w90;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.photoeditor.R$color;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class EliminateView extends GestureRecognizerView2 implements m9a {
    public u17 l;
    public u17.a m;
    public final Paint o;
    public v17 q;
    public float e = -0.1f;
    public float f = -0.1f;
    public boolean g = false;
    public boolean h = true;
    public final boolean i = ((Boolean) ps7.b0.getValue()).booleanValue();
    public Matrix j = new Matrix();
    public final RectF k = new RectF();
    public final Path n = new Path();
    public final PointF p = new PointF();
    public boolean r = true;
    public final int d = ViewConfiguration.get(getContext()).getScaledTouchSlop();

    public EliminateView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.o = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(context.getColor(R$color.picture3d_eliminate_paint_color));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        postInvalidateOnAnimation();
    }

    @Override // com.oplus.aiunit.vision.m9a
    public final void c() {
        if (s6o.j()) {
            invalidate();
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        if (bi8.g0()) {
            kg8.e("EliminateView", "onScaleRotate, angle = " + f3 + ", scale = " + f6, null);
        }
        return super.d(f, f2, f3, f4, f5, f6, kdj);
    }

    public boolean getTouchable() {
        return this.r;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        StringBuilder a2 = d0f.a("onScaleRotateBegin, angle: ", f3, ", scale: ", f6, ", mIsClickEvent: ");
        a2.append(this.h);
        a2.append(", mEntry: ");
        a2.append(this.l);
        kg8.e("EliminateView", a2.toString(), null);
        this.g = true;
        boolean z = this.h;
        Path path = this.n;
        if (!z) {
            u17 u17 = this.l;
            if (u17 != null) {
                v17 v17 = this.q;
                if (v17 != null) {
                    v17.Y(u17);
                }
                path.reset();
                invalidate();
                this.l = null;
            }
        } else if (!path.isEmpty()) {
            path.reset();
            invalidate();
            this.l = null;
        }
        return super.i(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        kg8.e("EliminateView", "onScaleRotateEnd, angle : " + f3 + ", scale : " + f6, null);
        this.g = false;
        return super.j(f, f2, f3, f4, f5, f6, kdj);
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        u17 u17;
        StringBuilder sb = new StringBuilder("onUp, mIsClickEvent = ");
        sb.append(this.h);
        sb.append(", mEntry = ");
        sb.append(this.l);
        sb.append(" mCurringDrawingImageOutBound: ");
        RectF rectF = this.k;
        sb.append(rectF.toString());
        kg8.e("EliminateView", sb.toString(), null);
        if (!(this.h || (u17 = this.l) == null || this.q == null)) {
            u17.a(GestureRecognizerView2.m(motionEvent.getX(), motionEvent.getY(), rectF));
            this.q.Y(this.l);
        }
        this.n.reset();
        this.l = null;
        this.g = false;
        this.h = false;
        invalidate();
        super.n(motionEvent);
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        s();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RectF rectF = this.k;
        if (!rectF.contains(x, y)) {
            kg8.e("EliminateView", "onDown mDrawingOutBound is out mCurringDrawingImageOutBound: " + rectF.toString() + " touchX:" + x + " touchY:" + y, null);
            return true;
        }
        this.e = x;
        this.f = y;
        this.h = true;
        this.g = false;
        PointF o = w90.o(this.j, x, y);
        PointF pointF = this.p;
        pointF.set(o);
        Path path = this.n;
        path.reset();
        path.moveTo(pointF.x, pointF.y);
        setStrokeSize(this.m);
        u17 u17 = new u17(this.m, rectF);
        this.l = u17;
        u17.a(GestureRecognizerView2.m(x, y, rectF));
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s();
        canvas.clipRect(this.k);
        canvas.save();
        canvas.concat(this.j);
        Path path = this.n;
        if (!path.isEmpty()) {
            canvas.drawPath(path, this.o);
        }
        canvas.restore();
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        boolean z2;
        long eventTime = motionEvent2.getEventTime() - motionEvent2.getDownTime();
        if (eventTime > 100) {
            z = true;
        } else {
            z = false;
        }
        if (bi8.g0()) {
            StringBuilder a2 = ddo.a("onScroll, scrollDetected = ", z, ", mIsRotateScaleEvent = ");
            a2.append(this.g);
            a2.append(", mIsClickEvent = ");
            k3c.a(a2, this.h, "EliminateView", null);
        }
        if (z && this.g) {
            super.onScroll(motionEvent, motionEvent2, f, f2);
        } else if (!this.h) {
            RectF rectF = this.k;
            Path path = this.n;
            if (!this.i || eventTime <= 5000) {
                if (bi8.g0()) {
                    kg8.e("EliminateView", "onScroll, mEntry.addPoint normal mEntry:" + this.l, null);
                }
                if (this.l != null) {
                    float x = motionEvent2.getX();
                    float y = motionEvent2.getY();
                    PointF o = w90.o(this.j, x, y);
                    PointF pointF = this.p;
                    float f3 = pointF.x;
                    float f4 = pointF.y;
                    path.quadTo(f3, f4, (o.x + f3) / 2.0f, (o.y + f4) / 2.0f);
                    this.l.a(GestureRecognizerView2.m(x, y, rectF));
                    pointF.set(o);
                    invalidate();
                }
            } else {
                kg8.e("EliminateView", "onScroll, mIsLowPerformPlatform and scroll time out, abort", null);
                u17 u17 = this.l;
                if (u17 != null) {
                    u17.a(GestureRecognizerView2.m(motionEvent2.getX(), motionEvent2.getY(), rectF));
                    v17 v17 = this.q;
                    if (v17 != null) {
                        v17.Y(this.l);
                    }
                    path.reset();
                    invalidate();
                    this.l = null;
                }
                return true;
            }
        } else if (z) {
            float f5 = this.e;
            float f6 = this.f;
            float x2 = motionEvent2.getX();
            float y2 = motionEvent2.getY();
            float abs = Math.abs(x2 - f5);
            float abs2 = Math.abs(y2 - f6);
            float f7 = (float) this.d;
            if (abs > f7 || abs2 > f7) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                this.h = false;
            }
        }
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getTouchable()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2
    public final void r(@NonNull mth mth) {
        Intrinsics.checkNotNullParameter(mth, "properties");
        s();
    }

    public final void s() {
        RectF currentDrawingOutBound = getCurrentDrawingOutBound();
        RectF rectF = this.k;
        if (!rectF.equals(currentDrawingOutBound)) {
            rectF.set(currentDrawingOutBound);
            this.j = getAnimationProperties().d.b().affine();
        }
    }

    @Override // com.oplus.aiunit.vision.m9a
    public void setEliminatePathListener(v17 v17) {
        this.q = v17;
    }

    @Override // com.oplus.aiunit.vision.m9a
    public void setStrokeSize(u17.a aVar) {
        this.m = aVar;
        kg8.d("EliminateView", "[setStrokeSize] size:" + aVar.b);
        float max = Math.max(w90.p((float) aVar.b, this.j), 0.03f);
        kg8.d("EliminateView", "setStrokeSize :" + max);
        this.o.setStrokeWidth(max);
    }

    @Override // com.oplus.aiunit.vision.m9a
    public void setTouchable(boolean z) {
        this.r = z;
    }

    @Override // com.oplus.aiunit.vision.m9a
    public final void k() {
    }
}
