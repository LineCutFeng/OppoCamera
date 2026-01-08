package com.oplus.gallery.foundation.ui.rotateclip;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.heytap.mcssdk.constant.MessageConstant$CommandId;
import com.oplus.aiunit.vision.by8;
import com.oplus.aiunit.vision.cy8;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l5j;
import com.oplus.aiunit.vision.m5j;
import com.oplus.aiunit.vision.n5j;
import com.oplus.aiunit.vision.o5j;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.oq6;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.p5j;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.zl2;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class RotateClipFrameView extends ClipFrameView {
    public final int A;
    public final int B;
    public final float D;
    public final float E;
    public final int Q;
    public ValueAnimator T;
    public int b0;
    public c d0;
    public a e0;
    public final Paint t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final Paint x;
    public final int y;
    public final int z;
    public final RectF s = new RectF();
    public int S = 0;
    public boolean U = false;
    public boolean V = false;
    public boolean W = false;
    public boolean a0 = false;
    public boolean c0 = true;
    public final int P = getResources().getDimensionPixelSize(R$dimen.common_rotate_clip_center_line_stroke_width);
    public final int C = getResources().getDimensionPixelSize(R$dimen.common_rotate_clip_corner_line_width);
    public final float[] F = new float[16];
    public final float[] G = new float[16];
    public final float[] H = new float[64];
    public final float[] O = new float[4];
    public final float[] R = new float[48];

    /* loaded from: classes9.dex */
    public interface a {
    }

    /* loaded from: classes9.dex */
    public interface b {
    }

    /* loaded from: classes9.dex */
    public interface c {
    }

    public RotateClipFrameView(Context context, l5j l5j) {
        super(context, l5j);
        Paint paint = new Paint();
        this.v = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        int i = R$color.common_C12;
        paint.setColor(context.getColor(i));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.common_rotate_clip_3x3_grid_line_stroke_width);
        this.z = dimensionPixelSize;
        paint.setStrokeWidth((float) dimensionPixelSize);
        paint.setAlpha(127);
        Paint paint2 = new Paint();
        this.t = paint2;
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(context.getColor(i));
        paint2.setAlpha(127);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.common_rotate_clip_frame_line_stroke_width);
        this.y = dimensionPixelSize2;
        paint2.setStrokeWidth((float) dimensionPixelSize2);
        float dimensionPixelSize3 = (float) getResources().getDimensionPixelSize(R$dimen.common_rotate_clip_corner_line_shadow_radius);
        this.E = dimensionPixelSize3;
        Paint paint3 = new Paint();
        this.u = paint3;
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(context.getColor(R$color.common_white));
        paint3.setShadowLayer(dimensionPixelSize3, 0.0f, 0.0f, this.b0);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R$dimen.common_rotate_clip_corner_line_stroke_width) + dimensionPixelSize2;
        this.Q = dimensionPixelSize4;
        paint3.setStrokeWidth((float) dimensionPixelSize4);
        paint3.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint4 = new Paint();
        this.w = paint4;
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(context.getColor(i));
        paint4.setAlpha(255);
        int dimensionPixelSize5 = getResources().getDimensionPixelSize(R$dimen.common_rotate_clip_highlight_frame_line_stroke_width) + dimensionPixelSize2;
        this.B = dimensionPixelSize5;
        paint4.setStrokeWidth((float) dimensionPixelSize5);
        Paint paint5 = new Paint();
        this.x = paint5;
        paint5.setAntiAlias(true);
        paint5.setStyle(Paint.Style.FILL);
        paint5.setColor(context.getColor(R$color.common_C13));
        int dimensionPixelSize6 = getResources().getDimensionPixelSize(R$dimen.common_rotate_clip_9x9_grid_line_stroke_width);
        this.A = dimensionPixelSize6;
        paint5.setStrokeWidth((float) dimensionPixelSize6);
        paint5.setAlpha(0);
        this.D = l5j.b;
    }

    public final boolean A(float f, float f2) {
        int i;
        int i2;
        if (getGLogSwitch()) {
            kg8.d("RotateClipFrameView", "detectMotionEvent, x = " + f + ", y = " + f2);
        }
        float f3 = getClipRect().left;
        float f4 = (float) this.C;
        float f5 = f3 - f4;
        float f6 = getClipRect().left + f4;
        float f7 = getClipRect().right - f4;
        float f8 = getClipRect().right + f4;
        float f9 = getClipRect().top - f4;
        float f10 = getClipRect().top + f4;
        float f11 = getClipRect().bottom - f4;
        float f12 = getClipRect().bottom + f4;
        if (getGLogSwitch()) {
            StringBuilder a2 = d0f.a("detectMotionEvent, leftStart = ", f5, ", leftEnd = ", f6, ", rightStart = ");
            zl2.a(a2, f7, ", rightEnd = ", f8, ", topStart = ");
            zl2.a(a2, f9, ", topEnd = ", f10, ", bottomStart = ");
            a2.append(f11);
            a2.append(", bottomEnd = ");
            a2.append(f12);
            kg8.d("RotateClipFrameView", a2.toString());
        }
        int i3 = (f > f5 ? 1 : (f == f5 ? 0 : -1));
        if (i3 > 0 && f < f6 && f2 > f9 && f2 < f12) {
            i = 1;
        } else if (f <= f7 || f >= f8 || f2 <= f9 || f2 >= f12) {
            i = 0;
        } else {
            i = 4;
        }
        if (f2 > f9 && f2 < f10 && i3 > 0 && f < f8) {
            i2 = 2;
        } else if (f2 <= f11 || f2 >= f12 || i3 <= 0 || f >= f8) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.S = i2 | i;
        a aVar = this.e0;
        if (aVar != null) {
            aVar.getClass();
        }
        if (getGLogSwitch()) {
            kg8.d("RotateClipFrameView", "detectMotionEvent, mMotionActions = " + this.S);
        }
        C(this.S, getClipRect());
        if (this.S != 0) {
            return true;
        }
        return false;
    }

    public final void B(RectF rectF) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        int i;
        int i2;
        float f;
        float f2;
        if (!rectF.isEmpty()) {
            int i3 = this.y;
            float f3 = ((float) i3) / 2.0f;
            float f4 = rectF.left + f3;
            float f5 = rectF.top + f3;
            float f6 = rectF.right - f3;
            float f7 = rectF.bottom - f3;
            int i4 = 0;
            while (true) {
                fArr = this.F;
                if (i4 >= 2) {
                    break;
                }
                float f8 = ((f6 - f4) * ((float) i4)) + f4;
                int i5 = i4 * 4;
                fArr[i5 + 0] = f8;
                fArr[i5 + 1] = f5 - f3;
                fArr[i5 + 2] = f8;
                fArr[i5 + 3] = f7 + f3;
                i4++;
            }
            for (int i6 = 0; i6 < 2; i6++) {
                float f9 = ((f7 - f5) * ((float) i6)) + f5;
                int i7 = (i6 * 4) + 8;
                fArr[i7 + 0] = f4 - f3;
                fArr[i7 + 1] = f9;
                fArr[i7 + 2] = f6 + f3;
                fArr[i7 + 3] = f9;
            }
            float f10 = f6 - f4;
            float f11 = f10 / 3.0f;
            float f12 = ((float) this.z) / 2.0f;
            int i8 = 1;
            while (true) {
                fArr2 = this.G;
                if (i8 >= 3) {
                    break;
                }
                float f13 = (((float) i8) * f11) + f4;
                int i9 = (i8 - 1) * 4;
                fArr2[i9 + 0] = f13;
                fArr2[i9 + 1] = f5 + f12;
                fArr2[i9 + 2] = f13;
                fArr2[i9 + 3] = f7 - f12;
                i8++;
            }
            float f14 = f7 - f5;
            float f15 = f14 / 3.0f;
            for (int i10 = 1; i10 < 3; i10++) {
                float f16 = (((float) i10) * f15) + f5;
                int i11 = ((i10 - 1) * 4) + 8;
                fArr2[i11 + 0] = f4 + f12;
                fArr2[i11 + 1] = f16;
                fArr2[i11 + 2] = f6 - f12;
                fArr2[i11 + 3] = f16;
            }
            float f17 = f10 / 9.0f;
            float f18 = ((float) this.A) / 2.0f;
            int i12 = 1;
            while (true) {
                fArr3 = this.H;
                if (i12 >= 9) {
                    break;
                }
                float f19 = (((float) i12) * f17) + f4;
                int i13 = (i12 - 1) * 4;
                fArr3[i13 + 0] = f19;
                fArr3[i13 + 1] = f5 + f18;
                fArr3[i13 + 2] = f19;
                fArr3[i13 + 3] = f7 - f18;
                i12++;
            }
            float f20 = f14 / 9.0f;
            for (int i14 = 1; i14 < 9; i14++) {
                float f21 = (((float) i14) * f20) + f5;
                int i15 = ((i14 - 1) * 4) + 32;
                fArr3[i15 + 0] = f4 + f18;
                fArr3[i15 + 1] = f21;
                fArr3[i15 + 2] = f6 - f18;
                fArr3[i15 + 3] = f21;
            }
            float f22 = (float) this.C;
            float f23 = ((float) this.Q) / 2.0f;
            float f24 = (rectF.left - f23) + ((float) i3);
            float f25 = (rectF.top - f23) + ((float) i3);
            float f26 = (rectF.right + f23) - ((float) i3);
            float f27 = (rectF.bottom + f23) - ((float) i3);
            int i16 = 0;
            while (true) {
                fArr4 = this.R;
                i = 2;
                if (i16 >= 2) {
                    break;
                }
                float f28 = ((f26 - f24) * ((float) i16)) + f24;
                int i17 = i16 * 4;
                fArr4[i17 + 0] = f28;
                fArr4[i17 + 1] = f25;
                fArr4[i17 + 2] = f28;
                fArr4[i17 + 3] = f25 + f22;
                i16++;
            }
            int i18 = 0;
            while (i18 < i) {
                float f29 = ((f26 - f24) * ((float) i18)) + f24;
                int i19 = (i18 * 4) + 8;
                fArr4[i19 + 0] = f29;
                fArr4[i19 + 1] = f27 - f22;
                fArr4[i19 + 2] = f29;
                fArr4[i19 + 3] = f27;
                i18++;
                i = 2;
            }
            int i20 = 0;
            while (i20 < i) {
                float f30 = ((f27 - f25) * ((float) i20)) + f25;
                int i21 = (i20 * 4) + 16;
                fArr4[i21 + 0] = f24;
                fArr4[i21 + 1] = f30;
                fArr4[i21 + 2] = f24 + f22;
                fArr4[i21 + 3] = f30;
                i20++;
                i = 2;
            }
            int i22 = 0;
            while (i22 < i) {
                float f31 = ((f27 - f25) * ((float) i22)) + f25;
                int i23 = (i22 * 4) + 24;
                fArr4[i23 + 0] = f26 - f22;
                fArr4[i23 + 1] = f31;
                fArr4[i23 + 2] = f26;
                fArr4[i23 + 3] = f31;
                i22++;
                i = 2;
            }
            int i24 = 0;
            while (true) {
                i2 = this.P;
                if (i24 >= 2) {
                    break;
                }
                float f32 = (f27 + f25) / 2.0f;
                if (i24 == 0) {
                    f2 = f24;
                } else {
                    f2 = f26;
                }
                int i25 = (i24 * 4) + 32;
                fArr4[i25 + 0] = f2;
                fArr4[i25 + 1] = f32 - ((float) (i2 / 2));
                fArr4[i25 + 2] = f2;
                fArr4[i25 + 3] = f32 + ((float) (i2 / 2));
                i24++;
            }
            int i26 = 0;
            for (int i27 = 2; i26 < i27; i27 = 2) {
                if (i26 == 0) {
                    f = f25;
                } else {
                    f = f27;
                }
                float f33 = (f24 + f26) / 2.0f;
                int i28 = (i26 * 4) + 40;
                fArr4[i28 + 0] = f33 - ((float) (i2 / 2));
                fArr4[i28 + 1] = f;
                fArr4[i28 + 2] = f33 + ((float) (i2 / 2));
                fArr4[i28 + 3] = f;
                i26++;
            }
        }
    }

    public final void C(int i, RectF rectF) {
        if (!rectF.isEmpty()) {
            float f = ((float) this.B) / 2.0f;
            float f2 = (float) this.y;
            float f3 = (rectF.left - f) + f2;
            float f4 = (rectF.top - f) + f2;
            float f5 = (rectF.right + f) - f2;
            float f6 = (rectF.bottom + f) - f2;
            float[] fArr = this.O;
            if (i == 1) {
                fArr[0] = f3;
                fArr[1] = f4;
                fArr[2] = f3;
                fArr[3] = f6;
            } else if (i == 2) {
                fArr[0] = f3;
                fArr[1] = f4;
                fArr[2] = f5;
                fArr[3] = f4;
            } else if (i == 4) {
                fArr[0] = f5;
                fArr[1] = f4;
                fArr[2] = f5;
                fArr[3] = f6;
            } else if (i != 8) {
                fArr[0] = -1.0f;
                fArr[1] = -1.0f;
                fArr[2] = -1.0f;
                fArr[3] = -1.0f;
            } else {
                fArr[0] = f3;
                fArr[1] = f6;
                fArr[2] = f5;
                fArr[3] = f6;
            }
        }
    }

    public final RectF getClipFrameRect() {
        return getClipRect();
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView
    public int getClipHorizontalMargin() {
        return getConfig().c;
    }

    public float getClipRatioData() {
        return getClipRatio();
    }

    public boolean getRestoreState() {
        boolean z;
        cy8 cy8 = this.c;
        if (cy8 != null) {
            boolean C = cy8.C();
            boolean z2 = cy8.z();
            if (C || z2) {
                z = true;
            } else {
                z = false;
            }
            if (getGLogSwitch()) {
                kg8.d("RotateClipFrameView", String.format("[updateResetTextState] should show reset text ? %s, isTransformChanged = %s, isClipRectChanged = %s", Boolean.valueOf(z), Boolean.valueOf(C), Boolean.valueOf(z2)));
            }
            if (z != this.V) {
                this.V = z;
                postInvalidateOnAnimation();
            }
        }
        return this.V;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        this.W = true;
        super.i(f, f2, f3, f4, f5, f6, kdj);
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        super.j(f, f2, f3, f4, f5, f6, kdj);
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView, com.oplus.aiunit.vision.cy8.b
    public final void k(int i, int i2, RectF rectF, RectF rectF2) {
        x(i, i2, rectF, rectF2);
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.cy8.a
    public final void m(int i) {
        c cVar = this.d0;
        if (cVar != null) {
            kg8.d("EditorRotateClipUIController", "onRestoreChange");
            oq6.this.E0();
        }
        if (!isInTouchMode()) {
            setChangeMaskClip(false);
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        a aVar;
        boolean z3;
        setChangeMaskClip(true);
        cy8 cy8 = this.c;
        if (cy8 != null) {
            if ((this.S & 15) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                cy8.a0(getClipRect());
            } else {
                cy8.K();
                this.c.N();
                this.c.L();
            }
            kg8.A("RotateClipFrameView", "[onUp] is transfrom changed = " + this.c.C());
        }
        if ((this.S & 15) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (aVar = this.e0) != null) {
            getClipRect();
            kg8.e("EditorRotateClipUIController", "onClipOperateEnd", null);
            oq6 oq6 = oq6.this;
            oq6.E0();
            oq6.S.a();
        }
        if ((this.S & 16) == 16) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Paint paint = this.x;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (paint.getAlpha() != 0) {
                ValueAnimator ofInt = ValueAnimator.ofInt(127, 0);
                this.T = ofInt;
                ofInt.setDuration(200L);
                this.T.addListener(new o5j(this));
                this.T.addUpdateListener(new p5j(this));
                this.T.start();
            }
        }
        kg8.e("RotateClipFrameView", "hide3x3GridLine, delayTime = 200", null);
        cy8 cy82 = this.c;
        if (cy82 != null) {
            kg8.f("GestureAnimator", null, new Function0() { // from class: com.oplus.aiunit.vision.vx8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f11452a = 200;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return String.format("[hideGridLineDelay] delay %dms to hide grid", Long.valueOf(this.f11452a));
                }
            });
            by8 by8 = cy82.D;
            by8.removeMessages(12289);
            by8.removeMessages(MessageConstant$CommandId.COMMAND_BASE);
            by8.sendEmptyMessageDelayed(12289, 200);
        }
        float[] fArr = this.O;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        fArr[2] = -1.0f;
        fArr[3] = -1.0f;
        this.W = false;
        this.U = false;
        this.S = 0;
        c cVar = this.d0;
        if (cVar != null) {
            kg8.d("EditorRotateClipUIController", "onRestoreChange");
            oq6.this.E0();
        }
        invalidate();
        super.n(motionEvent);
        return false;
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ogj.r(this);
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        boolean z;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.W = false;
        if (!getTouchableRect().contains(x, y)) {
            return false;
        }
        setChangeMaskClip(false);
        if (y > getTouchableRect().bottom) {
            return false;
        }
        this.U = true;
        A(x, y);
        if ((this.S & 16) == 16) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Paint paint = this.x;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (paint.getAlpha() != 127) {
                ValueAnimator ofInt = ValueAnimator.ofInt(0, 127);
                this.T = ofInt;
                ofInt.setDuration(200L);
                this.T.addListener(new m5j(this));
                this.T.addUpdateListener(new n5j(this));
                this.T.start();
            }
        } else {
            kg8.e("RotateClipFrameView", "showGrid3x3Line, delayTime = 0", null);
            cy8 cy8 = this.c;
            if (cy8 != null) {
                cy8.U();
            }
        }
        GestureRecognizerView.b bVar = this.d;
        if (bVar != null) {
            bVar.d();
        }
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.t;
        int alpha = Color.alpha(getBackgroundColor());
        int alpha2 = (int) ((((float) (255 - alpha)) * (((float) (255 - paint.getAlpha())) / 255.0f)) + ((float) alpha));
        int red = Color.red(getBackgroundColor());
        int green = Color.green(getBackgroundColor());
        int blue = Color.blue(getBackgroundColor());
        canvas.save();
        canvas.clipRect(getStencilRect());
        canvas.drawARGB(alpha2, red, green, blue);
        canvas.restore();
        if (getEnableChangeMaskClip()) {
            getStencilClipMaskRect().set(getStencilClipRect());
        }
        canvas.save();
        canvas.clipRect(getStencilClipMaskRect());
        canvas.drawColor(getBackgroundMaskColor(), PorterDuff.Mode.DST_OUT);
        canvas.restore();
        canvas.save();
        canvas.clipRect(getStencilClipRect());
        canvas.drawColor(getBackgroundMaskColor(), PorterDuff.Mode.CLEAR);
        canvas.restore();
        canvas.drawLines(this.F, paint);
        canvas.drawLines(this.H, this.x);
        canvas.drawLines(this.G, this.v);
        canvas.drawLines(this.O, this.w);
        int argb = Color.argb((((float) ((int) this.c.y.c)) / 255.0f) * 0.5f, 0.0f, 0.0f, 0.0f);
        this.b0 = argb;
        Paint paint2 = this.u;
        paint2.setShadowLayer(this.E, 0.0f, 0.0f, argb);
        canvas.drawLines(this.R, paint2);
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.c0 = false;
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (!this.W) {
            if ((this.S & 15) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                cy8 cy8 = this.c;
                if (cy8 != null) {
                    float f3 = getConfig().f6627a;
                    RectF u = cy8.u();
                    RectF t = cy8.t();
                    RectF rectF = this.s;
                    if (!rectF.setIntersect(u, t)) {
                        rectF.set(u);
                    }
                    int i = (getClipRatioData() > 0.0f ? 1 : (getClipRatioData() == 0.0f ? 0 : -1));
                    float f4 = this.D;
                    if (i == 0) {
                        if ((this.S & 1) == 1) {
                            getClipRect().left -= f;
                            getClipRect().left = ((Float) tgc.f(Float.valueOf(getClipRect().left), Float.valueOf(rectF.left), Float.valueOf(getClipRect().right - f4))).floatValue();
                        }
                        if ((this.S & 4) == 4) {
                            getClipRect().right -= f;
                            getClipRect().right = ((Float) tgc.f(Float.valueOf(getClipRect().right), Float.valueOf(getClipRect().left + f4), Float.valueOf(rectF.right))).floatValue();
                        }
                        if ((this.S & 2) == 2) {
                            getClipRect().top -= f2;
                            getClipRect().top = ((Float) tgc.f(Float.valueOf(getClipRect().top), Float.valueOf(rectF.top), Float.valueOf(getClipRect().bottom - f3))).floatValue();
                        }
                        if ((this.S & 8) == 8) {
                            getClipRect().bottom -= f2;
                            getClipRect().bottom = ((Float) tgc.f(Float.valueOf(getClipRect().bottom), Float.valueOf(getClipRect().top + f3), Float.valueOf(rectF.bottom))).floatValue();
                        }
                    } else {
                        float clipRatioData = getClipRatioData();
                        int i2 = this.S;
                        if ((i2 & 3) == 3) {
                            float[] j = w90.j(getClipRect().right, getClipRect().bottom, getClipRect().left, getClipRect().top, getClipRect().left - f, getClipRect().top - f2);
                            if (j != null) {
                                getClipRect().left = j[0];
                                getClipRect().top = j[1];
                                float f5 = getClipRect().left;
                                float f6 = rectF.left;
                                if (f5 >= f6) {
                                    f6 = getClipRect().left;
                                }
                                float f7 = getClipRect().right;
                                float f8 = rectF.right;
                                if (f7 <= f8) {
                                    f8 = getClipRect().right;
                                }
                                float f9 = getClipRect().top;
                                float f10 = rectF.top;
                                if (f9 >= f10) {
                                    f10 = getClipRect().top;
                                }
                                float f11 = getClipRect().bottom;
                                float f12 = rectF.bottom;
                                if (f11 <= f12) {
                                    f12 = getClipRect().bottom;
                                }
                                float j2 = oya.j(clipRatioData, 1.0f, f8 - f6, f12 - f10, 2);
                                float f13 = f3 * clipRatioData;
                                float f14 = clipRatioData * j2;
                                float f15 = j2 * 1.0f;
                                float width = getClipRect().width();
                                float height = getClipRect().height();
                                if (width > f14 || height > f15) {
                                    getClipRect().left = getClipRect().right - f14;
                                    getClipRect().top = getClipRect().bottom - f15;
                                }
                                if (width < f13 || height < f3) {
                                    getClipRect().left = getClipRect().right - f13;
                                    getClipRect().top = getClipRect().bottom - f3;
                                }
                            }
                        } else if ((i2 & 9) == 9) {
                            float[] j3 = w90.j(getClipRect().right, getClipRect().top, getClipRect().left, getClipRect().bottom, getClipRect().left - f, getClipRect().bottom - f2);
                            if (j3 != null) {
                                getClipRect().left = j3[0];
                                getClipRect().bottom = j3[1];
                                float f16 = getClipRect().left;
                                float f17 = rectF.left;
                                if (f16 >= f17) {
                                    f17 = getClipRect().left;
                                }
                                float f18 = getClipRect().right;
                                float f19 = rectF.right;
                                if (f18 <= f19) {
                                    f19 = getClipRect().right;
                                }
                                float f20 = getClipRect().top;
                                float f21 = rectF.top;
                                if (f20 >= f21) {
                                    f21 = getClipRect().top;
                                }
                                float f22 = getClipRect().bottom;
                                float f23 = rectF.bottom;
                                if (f22 <= f23) {
                                    f23 = getClipRect().bottom;
                                }
                                float j4 = oya.j(clipRatioData, 1.0f, f19 - f17, f23 - f21, 2);
                                float f24 = f3 * clipRatioData;
                                float f25 = clipRatioData * j4;
                                float f26 = j4 * 1.0f;
                                float width2 = getClipRect().width();
                                float height2 = getClipRect().height();
                                if (width2 > f25 || height2 > f26) {
                                    getClipRect().left = getClipRect().right - f25;
                                    getClipRect().bottom = getClipRect().top + f26;
                                }
                                if (width2 < f24 || height2 < f3) {
                                    getClipRect().left = getClipRect().right - f24;
                                    getClipRect().bottom = getClipRect().top + f3;
                                }
                            }
                        } else if ((i2 & 12) == 12) {
                            float[] j5 = w90.j(getClipRect().left, getClipRect().top, getClipRect().right, getClipRect().bottom, getClipRect().right - f, getClipRect().bottom - f2);
                            if (j5 != null) {
                                getClipRect().right = j5[0];
                                getClipRect().bottom = j5[1];
                                float f27 = getClipRect().left;
                                float f28 = rectF.left;
                                if (f27 >= f28) {
                                    f28 = getClipRect().left;
                                }
                                float f29 = getClipRect().right;
                                float f30 = rectF.right;
                                if (f29 <= f30) {
                                    f30 = getClipRect().right;
                                }
                                float f31 = getClipRect().top;
                                float f32 = rectF.top;
                                if (f31 >= f32) {
                                    f32 = getClipRect().top;
                                }
                                float f33 = getClipRect().bottom;
                                float f34 = rectF.bottom;
                                if (f33 <= f34) {
                                    f34 = getClipRect().bottom;
                                }
                                float j6 = oya.j(clipRatioData, 1.0f, f30 - f28, f34 - f32, 2);
                                float f35 = f3 * clipRatioData;
                                float f36 = clipRatioData * j6;
                                float f37 = j6 * 1.0f;
                                float width3 = getClipRect().width();
                                float height3 = getClipRect().height();
                                if (width3 > f36 || height3 > f37) {
                                    getClipRect().right = getClipRect().left + f36;
                                    getClipRect().bottom = getClipRect().top + f37;
                                }
                                if (width3 < f35 || height3 < f3) {
                                    getClipRect().right = getClipRect().left + f35;
                                    getClipRect().bottom = getClipRect().top + f3;
                                }
                            }
                        } else if ((i2 & 6) == 6) {
                            float[] j7 = w90.j(getClipRect().left, getClipRect().bottom, getClipRect().right, getClipRect().top, getClipRect().right - f, getClipRect().top - f2);
                            if (j7 != null) {
                                getClipRect().right = j7[0];
                                getClipRect().top = j7[1];
                                float f38 = getClipRect().left;
                                float f39 = rectF.left;
                                if (f38 >= f39) {
                                    f39 = getClipRect().left;
                                }
                                float f40 = getClipRect().right;
                                float f41 = rectF.right;
                                if (f40 <= f41) {
                                    f41 = getClipRect().right;
                                }
                                float f42 = getClipRect().top;
                                float f43 = rectF.top;
                                if (f42 >= f43) {
                                    f43 = getClipRect().top;
                                }
                                float f44 = getClipRect().bottom;
                                float f45 = rectF.bottom;
                                if (f44 <= f45) {
                                    f45 = getClipRect().bottom;
                                }
                                float j8 = oya.j(clipRatioData, 1.0f, f41 - f39, f45 - f43, 2);
                                float f46 = f3 * clipRatioData;
                                float f47 = clipRatioData * j8;
                                float f48 = j8 * 1.0f;
                                float width4 = getClipRect().width();
                                float height4 = getClipRect().height();
                                if (width4 > f47 || height4 > f48) {
                                    getClipRect().right = getClipRect().left + f47;
                                    getClipRect().top = getClipRect().bottom - f48;
                                }
                                if (width4 < f46 || height4 < f3) {
                                    getClipRect().right = getClipRect().left + f46;
                                    getClipRect().top = getClipRect().bottom - f3;
                                }
                            }
                        } else if ((i2 & 1) == 1) {
                            getClipRect().left -= f;
                            getClipRect().left = ((Float) tgc.f(Float.valueOf(getClipRect().left), Float.valueOf(rectF.left), Float.valueOf(getClipRect().right - f4))).floatValue();
                            float width5 = getClipRect().width() / clipRatioData;
                            getClipRect().width();
                            float height5 = width5 - getClipRect().height();
                            if (width5 > rectF.height()) {
                                getClipRect().right -= f;
                            } else if (width5 < f3) {
                                getClipRect().left += f;
                            } else {
                                float f49 = height5 / 2.0f;
                                getClipRect().top -= f49;
                                getClipRect().bottom += f49;
                            }
                        } else if ((i2 & 4) == 4) {
                            getClipRect().right -= f;
                            getClipRect().right = ((Float) tgc.f(Float.valueOf(getClipRect().right), Float.valueOf(getClipRect().left + f4), Float.valueOf(rectF.right))).floatValue();
                            float width6 = getClipRect().width() / clipRatioData;
                            getClipRect().width();
                            float height6 = width6 - getClipRect().height();
                            if (width6 > rectF.height()) {
                                getClipRect().left -= f;
                            } else if (width6 < f3) {
                                getClipRect().right += f;
                            } else {
                                float f50 = height6 / 2.0f;
                                getClipRect().top -= f50;
                                getClipRect().bottom += f50;
                            }
                        } else if ((i2 & 2) == 2) {
                            getClipRect().top -= f2;
                            getClipRect().top = ((Float) tgc.f(Float.valueOf(getClipRect().top), Float.valueOf(rectF.top), Float.valueOf(getClipRect().bottom - f3))).floatValue();
                            float height7 = getClipRect().height() * clipRatioData;
                            float width7 = height7 - getClipRect().width();
                            getClipRect().height();
                            if (height7 > rectF.width()) {
                                getClipRect().bottom -= f2;
                            } else if (height7 < f4) {
                                getClipRect().top += f2;
                            } else {
                                float f51 = width7 / 2.0f;
                                getClipRect().left -= f51;
                                getClipRect().right += f51;
                            }
                        } else if ((i2 & 8) == 8) {
                            getClipRect().bottom -= f2;
                            getClipRect().bottom = ((Float) tgc.f(Float.valueOf(getClipRect().bottom), Float.valueOf(getClipRect().top + f3), Float.valueOf(rectF.bottom))).floatValue();
                            float height8 = getClipRect().height() * clipRatioData;
                            float width8 = height8 - getClipRect().width();
                            getClipRect().height();
                            if (height8 > rectF.width()) {
                                getClipRect().top -= f2;
                            } else if (height8 < f4) {
                                getClipRect().bottom += f2;
                            } else {
                                float f52 = width8 / 2.0f;
                                getClipRect().left -= f52;
                                getClipRect().right += f52;
                            }
                        }
                    }
                    getStencilClipRect().set(getClipRect());
                }
                C(this.S, getClipRect());
                B(getClipRect());
                a aVar = this.e0;
                if (aVar != null) {
                    ((oq6.a) aVar).b(getClipRect());
                }
                invalidate();
            } else {
                GestureRecognizerView.b bVar = this.d;
                if (bVar != null) {
                    bVar.c(f, f2);
                }
            }
        } else {
            super.onScroll(motionEvent, motionEvent2, f, f2);
        }
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && !getClipRect().contains(motionEvent.getX(), motionEvent.getY()) && !A(motionEvent.getX(), motionEvent.getY())) {
            this.a0 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.a0 = false;
        }
        if (this.a0 || this.f14002a.a(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setClipOperationListener(a aVar) {
        this.e0 = aVar;
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView
    public void setGestureAnimator(cy8 cy8) {
        super.setGestureAnimator(cy8);
        setDisplayRect(cy8.t());
        x(0, 255, cy8.u(), cy8.u());
        this.c.d(this);
        cy8 cy82 = this.c;
        cy82.getClass();
        kg8.d("GestureAnimator", "[setOnClipRectAnimatedListener] listener = " + this);
        cy82.C = this;
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView
    public void setGestureDisplayRect(@NonNull RectF rectF) {
        this.c.Q(rectF, this.c0, 1);
    }

    public void setRestoreStateListener(c cVar) {
        this.d0 = cVar;
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView
    public final boolean t() {
        return this.U;
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView
    public final void u(@NonNull RectF rectF) {
        a aVar = this.e0;
        if (aVar != null) {
            ((oq6.a) aVar).b(rectF);
        }
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView
    public final void v(@NonNull RectF rectF) {
        B(rectF);
    }

    @Override // com.oplus.gallery.foundation.ui.rotateclip.ClipFrameView
    public final void z(int i) {
        int i2 = (int) (((float) i) * 0.5f);
        this.v.setAlpha(i2);
        this.t.setAlpha(i2);
        this.u.setAlpha(i);
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.cy8.a
    public final void c(int i) {
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView, com.oplus.aiunit.vision.cy8.a
    public final void onAnimationStart(int i) {
    }

    public void setCanShowResetText(boolean z) {
    }

    public void setOnMaskColorChangeListener(b bVar) {
    }
}
