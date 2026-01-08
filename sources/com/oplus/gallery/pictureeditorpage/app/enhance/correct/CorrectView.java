package com.oplus.gallery.pictureeditorpage.app.enhance.correct;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LightingColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.animation.AccelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.cjl;
import com.oplus.aiunit.vision.dil;
import com.oplus.aiunit.vision.f8d;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pil;
import com.oplus.aiunit.vision.sum;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class CorrectView extends GestureRecognizerView {
    public PointF[] F;
    public PointF[] H;
    public pil S;
    public a T;
    public Paint g;
    public Paint h;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z = 1;
    public boolean A = true;
    public int V = -1;
    public int W = -1;
    public int a0 = 0;
    public int b0 = 0;
    public float k = getContext().getResources().getDimension(R$dimen.picture3d_enhance_text_correct_magnifier_radius);
    public float l = getContext().getResources().getDimension(R$dimen.picture3d_enhance_text_correct_magnifier_distance);
    public float m = getContext().getResources().getDimension(R$dimen.picture3d_enhance_text_correct_magnifier_bound_width);
    public float n = (float) getContext().getResources().getDimensionPixelSize(R$dimen.picture3d_enhance_text_correct_line_stroke_width);
    public float o = (float) getContext().getResources().getDimensionPixelSize(R$dimen.picture3d_enhance_text_correct_line_outer_stroke_width);
    public PointF G = new PointF();
    public PointF O = new PointF();
    public Matrix f = new Matrix();
    public Rect P = new Rect();
    public RectF Q = new RectF();
    public PorterDuffXfermode R = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    public Bitmap C = BitmapFactory.decodeResource(getResources(), R$drawable.picture3d_text_correct_anchor_icon);
    public Bitmap D = BitmapFactory.decodeResource(getResources(), R$drawable.picture3d_text_correct_handle_icon);
    public Bitmap E = BitmapFactory.decodeResource(getResources(), R$drawable.picture3d_text_magnifier_img);
    public int p = getResources().getColor(R$color.picture3d_enhance_text_line_color, null);
    public int q = getResources().getColor(R$color.picture3d_enhance_text_line_outer_color, null);
    public int r = getResources().getColor(R$color.picture3d_enhance_text_line_warning_color, null);
    public int s = getResources().getColor(R$color.picture3d_enhance_text_anchor_warning_color, null);
    public int t = getResources().getColor(R$color.picture3d_enhance_text_img_bg_color, null);
    public LightingColorFilter B = new LightingColorFilter(this.s, 0);
    public Path U = new Path();
    public Paint i = new Paint(5);
    public Paint j = new Paint(5);

    /* loaded from: classes10.dex */
    public interface a {
        void g(boolean z);
    }

    public CorrectView(Context context) {
        super(context);
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        PointF[] pointFArr = new PointF[2];
        this.H = pointFArr;
        pointFArr[0] = new PointF();
        this.H[1] = new PointF();
        new AccelerateInterpolator();
        this.u = this.C.getWidth() / 2;
        this.v = this.C.getWidth();
        this.w = this.C.getWidth();
        this.x = getContext().getResources().getDimensionPixelSize(R$dimen.picture3d_enhance_text_anchor_touch_bias);
        this.y = getContext().getResources().getDimensionPixelSize(R$dimen.picture3d_enhance_text_anchor_coordinate_bias);
        Paint paint = new Paint(5);
        this.g = paint;
        paint.setColor(this.p);
        this.g.setStyle(Paint.Style.STROKE);
        this.g.setStrokeWidth(this.n);
        Paint paint2 = new Paint(5);
        this.h = paint2;
        paint2.setColor(this.q);
        this.h.setStyle(Paint.Style.STROKE);
        this.h.setStrokeWidth(this.o);
    }

    public static float E(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF2.x;
        float f2 = pointF.x;
        float f3 = pointF3.y;
        float f4 = pointF.y;
        float f5 = f3 - f4;
        float f6 = pointF2.y - f4;
        return f8d.a(pointF3.x, f2, f6, f5 * (f - f2));
    }

    private float[] getAnchorArray() {
        float[] fArr = new float[8];
        if (this.F != null) {
            for (int i = 0; i < 4; i++) {
                int i2 = i * 2;
                PointF pointF = this.F[i];
                fArr[i2] = pointF.x;
                fArr[i2 + 1] = pointF.y;
            }
        }
        return fArr;
    }

    private void setAnchorArray(float[] fArr) {
        if (fArr == null || fArr.length != 8) {
            kg8.I("CorrectView", "setAnchorArray, anchorArray illegal");
            this.F = new PointF[]{new PointF(0.0f, 0.0f), new PointF(1.0f, 0.0f), new PointF(1.0f, 1.0f), new PointF(0.0f, 1.0f)};
            return;
        }
        this.F = new PointF[4];
        for (int i = 0; i < 4; i++) {
            int i2 = i * 2;
            this.F[i] = new PointF(fArr[i2], fArr[i2 + 1]);
        }
        invalidate();
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0134 A[LOOP:1: B:21:0x004e->B:33:0x0134, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x011a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void setTouchType(android.graphics.PointF r19) {
        /*
        // Method dump skipped, instructions count: 354
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.enhance.correct.CorrectView.setTouchType(android.graphics.PointF):void");
    }

    public static boolean u(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        float E = E(pointF2, pointF3, pointF);
        float E2 = E(pointF3, pointF4, pointF);
        float E3 = E(pointF4, pointF2, pointF);
        if ((E <= 0.0f || E2 <= 0.0f || E3 <= 0.0f) && (E >= 0.0f || E2 >= 0.0f || E3 >= 0.0f)) {
            return false;
        }
        return true;
    }

    public static float x(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF3.y;
        float f2 = pointF2.y;
        float f3 = f - f2;
        float f4 = pointF2.x;
        float f5 = pointF3.x;
        float f6 = f4 - f5;
        float f7 = (pointF.y * f6) + (pointF.x * f3) + ((f5 * f2) - (f4 * f));
        return (f7 * f7) / ((f6 * f6) + (f3 * f3));
    }

    public final void A() {
        this.V = -1;
        this.W = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.z = 1;
        setAnchorArray(dil.a(this.S.d.c));
        a aVar = this.T;
        if (aVar != null) {
            aVar.g(false);
        }
        invalidate();
    }

    public final PointF B(PointF pointF) {
        PointF pointF2 = new PointF();
        float f = pointF.x;
        RectF rectF = this.b;
        pointF2.x = (rectF.width() * f) + rectF.left;
        pointF2.y = (rectF.height() * pointF.y) + rectF.top;
        return pointF2;
    }

    public final PointF C(PointF pointF) {
        PointF pointF2 = new PointF();
        float f = pointF.x;
        RectF rectF = this.b;
        pointF2.x = (f - rectF.left) / rectF.width();
        pointF2.y = (pointF.y - rectF.top) / rectF.height();
        return pointF2;
    }

    public final void D(PointF pointF, float f, float f2) {
        float[] fArr = {pointF.x, pointF.y};
        float[] fArr2 = new float[2];
        this.f.reset();
        this.f.setTranslate(f, f2);
        this.f.mapPoints(fArr2, fArr);
        float f3 = fArr2[1];
        if (f3 < 0.0f) {
            fArr2[1] = 0.0f;
        } else if (f3 > 1.0f) {
            fArr2[1] = 1.0f;
        }
        float f4 = fArr2[0];
        if (f4 < 0.0f) {
            fArr2[0] = 0.0f;
        } else if (f4 > 1.0f) {
            fArr2[0] = 1.0f;
        }
        pointF.set(fArr2[0], fArr2[1]);
    }

    public pil getUpdateImagePack() {
        PointF[] pointFArr = this.F;
        if (pointFArr == null) {
            return this.S;
        }
        if (E(pointFArr[0], pointFArr[1], pointFArr[2]) < 0.0f) {
            int length = this.F.length;
            for (int i = 0; i < length / 2; i++) {
                PointF[] pointFArr2 = this.F;
                PointF pointF = pointFArr2[i];
                float f = pointF.x;
                float f2 = pointF.y;
                PointF pointF2 = pointFArr2[(length - 1) - i];
                pointF.x = pointF2.x;
                pointF.y = pointF2.y;
                pointF2.x = f;
                pointF2.y = f2;
            }
        }
        float[] fArr = new float[8];
        for (int i2 = 0; i2 < 4; i2++) {
            PointF pointF3 = this.F[i2];
            float f3 = pointF3.x;
            float[] fArr2 = {f3, pointF3.y};
            int i3 = i2 * 2;
            fArr[i3] = f3;
            fArr[i3 + 1] = fArr2[1];
        }
        cjl cjl = this.S.d;
        cjl.getClass();
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        cjl.c = fArr;
        return this.S;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ogj.r(this);
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        PointF[] pointFArr = this.F;
        if (pointFArr != null && pointFArr.length == 4) {
            RectF rectF = this.b;
            int saveLayer = canvas.saveLayer(rectF, null);
            PointF B = B(this.F[0]);
            PointF B2 = B(this.F[1]);
            PointF B3 = B(this.F[2]);
            PointF B4 = B(this.F[3]);
            canvas.clipRect(rectF);
            this.U.reset();
            this.U.moveTo(B.x, B.y);
            this.U.lineTo(B2.x, B2.y);
            this.U.lineTo(B3.x, B3.y);
            this.U.lineTo(B4.x, B4.y);
            canvas.clipOutPath(this.U);
            canvas.drawColor(this.t);
            canvas.restoreToCount(saveLayer);
        }
        PointF[] pointFArr2 = this.F;
        if (pointFArr2 != null && pointFArr2.length == 4) {
            PointF B5 = B(pointFArr2[0]);
            PointF B6 = B(this.F[1]);
            PointF B7 = B(this.F[2]);
            PointF B8 = B(this.F[3]);
            if (this.b0 != 0) {
                this.g.setColor(this.r);
            } else {
                this.g.setColor(this.p);
            }
            this.g.setStrokeWidth(this.n);
            canvas.drawLine(B5.x, B5.y, B6.x, B6.y, this.h);
            canvas.drawLine(B5.x, B5.y, B6.x, B6.y, this.g);
            canvas.drawLine(B6.x, B6.y, B7.x, B7.y, this.h);
            canvas.drawLine(B6.x, B6.y, B7.x, B7.y, this.g);
            canvas.drawLine(B7.x, B7.y, B8.x, B8.y, this.h);
            canvas.drawLine(B7.x, B7.y, B8.x, B8.y, this.g);
            canvas.drawLine(B8.x, B8.y, B5.x, B5.y, this.h);
            canvas.drawLine(B8.x, B8.y, B5.x, B5.y, this.g);
        }
        PointF[] pointFArr3 = this.F;
        float f2 = 2.0f;
        if (pointFArr3 != null && pointFArr3.length == 4) {
            if (this.b0 != 0) {
                this.i.setColorFilter(this.B);
            } else {
                this.i.setColorFilter(null);
            }
            int width = (int) (((float) this.D.getWidth()) / 2.0f);
            int height = (int) (((float) this.D.getHeight()) / 2.0f);
            int i = 0;
            while (i < 4) {
                PointF B9 = B(this.F[i]);
                i++;
                PointF B10 = B(this.F[i % 4]);
                float degrees = (float) Math.toDegrees(Math.atan((double) ((B10.y - B9.y) / (B10.x - B9.x))));
                if (Float.isNaN(degrees)) {
                    degrees = 90.0f;
                }
                float f3 = (B9.x + B10.x) / f2;
                float f4 = (B9.y + B10.y) / f2;
                canvas.rotate(degrees, f3, f4);
                canvas.drawBitmap(this.D, f3 - ((float) width), f4 - ((float) height), this.i);
                canvas.rotate(-degrees, f3, f4);
                f2 = 2.0f;
            }
        }
        PointF[] pointFArr4 = this.F;
        if (pointFArr4 != null && pointFArr4.length == 4) {
            if (this.b0 != 0) {
                this.i.setColorFilter(this.B);
            } else {
                this.i.setColorFilter(null);
            }
            for (int i2 = 0; i2 < 4; i2++) {
                PointF B11 = B(this.F[i2]);
                Bitmap bitmap = this.C;
                float f5 = B11.x;
                float f6 = (float) this.u;
                canvas.drawBitmap(bitmap, f5 - f6, B11.y - f6, this.i);
            }
        }
        if (this.a0 == 1) {
            PointF B12 = B(this.F[this.V]);
            float f7 = B12.x;
            float f8 = B12.y - this.l;
            float f9 = this.k;
            if (f8 - f9 < 0.0f) {
                float f10 = f9 - f8;
                if (this.A) {
                    f = f7 + f10;
                } else {
                    f = f7 - f10;
                }
                if (f - f9 < 0.0f) {
                    f7 += f10;
                    this.A = true;
                } else if (f + f9 > ((float) getWidth())) {
                    f7 = B12.x - f10;
                    this.A = false;
                } else {
                    f8 = f9;
                    f7 = f;
                }
                f8 = f9;
            }
            RectF rectF2 = this.Q;
            float f11 = this.k;
            float f12 = this.m;
            rectF2.set((f7 - f11) + f12, (f8 - f11) + f12, (f7 + f11) - f12, (f11 + f8) - f12);
            float width2 = this.Q.width() / 4.0f;
            float f13 = B12.x;
            float f14 = B12.y;
            float[] fArr = {f13 + width2, f14 + width2};
            float[] w = w(new float[]{f13 - width2, f14 - width2}, this.S.d.d);
            float[] w2 = w(fArr, this.S.d.d);
            this.P.set((int) w[0], (int) w[1], (int) w2[0], (int) w2[1]);
            int saveLayer2 = canvas.saveLayer(this.Q, this.j);
            this.j.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.drawCircle(f7, f8, this.Q.width() / 2.0f, this.j);
            this.j.setXfermode(this.R);
            canvas.drawBitmap(this.S.d.d, this.P, this.Q, this.j);
            this.j.setXfermode(null);
            canvas.restoreToCount(saveLayer2);
            this.P.set(0, 0, this.E.getWidth(), this.E.getHeight());
            RectF rectF3 = this.Q;
            float f15 = this.k;
            rectF3.set(f7 - f15, f8 - f15, f7 + f15, f8 + f15);
            canvas.drawBitmap(this.E, this.P, this.Q, this.j);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ogj.s(this, i, i2, i3, i4);
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x01c9  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x01d2  */
    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
        // Method dump skipped, instructions count: 768
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.enhance.correct.CorrectView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setImagePack(pil pil) {
        this.S = pil;
        setAnchorArray(dil.a(pil.d.c));
    }

    public void setRestoreChangeListener(a aVar) {
        this.T = aVar;
    }

    public final boolean t(PointF pointF, PointF pointF2, PointF pointF3) {
        int x = (int) x(pointF, pointF2, pointF3);
        sum.a("inLine distance square: ", x, "CorrectView", null);
        int i = this.y;
        if (x <= i * i) {
            return true;
        }
        return false;
    }

    public final boolean v() {
        PointF[] pointFArr = this.F;
        if (pointFArr == null) {
            return false;
        }
        PointF pointF = pointFArr[3];
        PointF pointF2 = pointFArr[2];
        PointF pointF3 = pointFArr[1];
        PointF pointF4 = pointFArr[0];
        float E = E(pointF, pointF2, pointF3);
        float E2 = E(pointF2, pointF3, pointF4);
        float E3 = E(pointF3, pointF4, pointF);
        float E4 = E(pointF4, pointF, pointF2);
        if ((E <= 0.0f || E2 <= 0.0f || E3 <= 0.0f || E4 <= 0.0f) && (E >= 0.0f || E2 >= 0.0f || E3 >= 0.0f || E4 >= 0.0f)) {
            return false;
        }
        return true;
    }

    public final float[] w(float[] fArr, Bitmap bitmap) {
        float f = fArr[0];
        RectF rectF = this.b;
        float[] fArr2 = {(f - rectF.left) / rectF.width(), (fArr[1] - rectF.top) / rectF.height()};
        return new float[]{fArr2[0] * ((float) bitmap.getWidth()), fArr2[1] * ((float) bitmap.getHeight())};
    }

    public final boolean y(PointF pointF, PointF pointF2, int i) {
        float f = pointF.x - pointF2.x;
        float f2 = pointF.y - pointF2.y;
        if ((f2 * f2) + (f * f) <= ((float) (i * i))) {
            return true;
        }
        return false;
    }

    public final void z() {
        int i = this.b0;
        if (i == 1) {
            this.F[this.V].set(this.G);
        } else if (i == 2) {
            this.F[this.W].set(this.H[0]);
            this.F[(this.W + 1) % 4].set(this.H[1]);
        } else {
            a aVar = this.T;
            if (!(aVar == null || this.a0 == 0)) {
                aVar.g(true);
            }
        }
        this.V = -1;
        this.W = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.z = 1;
    }
}
