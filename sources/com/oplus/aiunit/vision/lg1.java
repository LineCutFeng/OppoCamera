package com.oplus.aiunit.vision;

import android.graphics.RectF;

/* compiled from: AutoRect.java */
/* loaded from: classes11.dex */
public final class lg1 {

    /* renamed from: a  reason: collision with root package name */
    public final float f6752a;
    public final float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public RectF l;

    public lg1() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final RectF a() {
        float f = this.f;
        float f2 = this.f6752a;
        float f3 = this.g;
        float f4 = this.b;
        return new RectF(((f / f2) * 2.0f) - 1.0f, 1.0f - ((f3 / f4) * 2.0f), ((this.h / f2) * 2.0f) - 1.0f, 1.0f - ((this.i / f4) * 2.0f));
    }

    public final boolean b(float f, float f2) {
        if (!h(f, f2)) {
            return false;
        }
        float f3 = this.f + f;
        this.f = f3;
        if (f3 < 0.0f) {
            this.f = 0.0f;
            this.h = (this.i - this.g) * this.c;
        }
        float f4 = this.h + f;
        this.h = f4;
        float f5 = this.f6752a;
        if (f4 > f5) {
            this.h = f5;
            this.f = f5 - ((this.i - this.g) * this.c);
        }
        float f6 = this.g + f2;
        this.g = f6;
        if (f6 < 0.0f) {
            this.g = 0.0f;
            this.i = (this.h - this.f) / this.c;
        }
        float f7 = this.i + f2;
        this.i = f7;
        float f8 = this.b;
        if (f7 > f8) {
            this.i = f8;
            this.g = f8 - (this.h - (this.f / this.c));
        }
        float f9 = this.h;
        float f10 = this.f;
        float f11 = f9 - f10;
        this.j = f11;
        float f12 = this.i;
        float f13 = this.g;
        float f14 = f12 - f13;
        this.k = f14;
        this.d = (f11 / 2.0f) + f10;
        this.e = (f14 / 2.0f) + f13;
        return true;
    }

    public final boolean c(float f, float f2, float f3, float f4, float f5) {
        float f6 = this.c;
        int i = (f > f6 ? 1 : (f == f6 ? 0 : -1));
        float f7 = this.b;
        float f8 = this.f6752a;
        if (i != 0) {
            f2 = 0.0f;
            if (f8 > f7) {
                f4 = f7 * f6;
                f3 = 0.0f;
                f5 = f7;
            } else {
                f5 = f8 / f6;
                f3 = 0.0f;
                f4 = f8;
            }
        }
        this.k = f5 - f3;
        this.j = f4 - f2;
        d(f2, f3, f4, f5);
        return b((f8 / 2.0f) - this.d, (f7 / 2.0f) - this.e);
    }

    public final void d(float f, float f2, float f3, float f4) {
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        float f5 = f3 - f;
        this.j = f5;
        float f6 = f4 - f2;
        this.k = f6;
        this.d = (f5 / 2.0f) + f;
        this.e = (f6 / 2.0f) + f2;
        if (this.l == null) {
            this.l = new RectF();
        }
        if (Float.compare(this.l.left, this.f) != 0 || Float.compare(this.l.right, this.h) != 0 || Float.compare(this.l.bottom, this.i) != 0 || Float.compare(this.l.top, this.g) != 0) {
            RectF rectF = this.l;
            rectF.left = this.f;
            rectF.right = this.h;
            rectF.bottom = this.i;
            rectF.top = this.g;
        }
    }

    public final void e(float f) {
        this.c = f;
        float f2 = this.i;
        float f3 = this.g;
        if (f2 - f3 != 0.0f || this.h - this.f != 0.0f) {
            c(this.f6752a / this.b, this.f, f3, this.h, f2);
        }
    }

    public final void f(float f, float f2) {
        if (this.k >= f2) {
            float f3 = this.j;
            if (f3 >= f) {
                float f4 = this.f6752a;
                if (Float.compare(f3, f4) == 0) {
                    float f5 = f4 - f;
                    i(f5, f5 / this.c);
                } else {
                    float f6 = this.b - f2;
                    i(this.c * f6, f6);
                }
                d(this.f, this.g, this.h, this.i);
            }
        }
    }

    public final boolean g() {
        float f = 0.14999998f * this.j;
        float f2 = this.c;
        float f3 = f / f2;
        float f4 = f / 2.0f;
        float f5 = this.f + f4;
        float f6 = this.h - f4;
        float f7 = f3 / 2.0f;
        float f8 = this.g + f7;
        float f9 = this.i - f7;
        float f10 = f9 - f8;
        if (f10 <= 0.0f || Math.abs(((f6 - f5) / f10) - f2) > 0.001f || this.h < this.f || this.i < this.g) {
            return false;
        }
        d(f5, f8, f6, f9);
        return true;
    }

    public final boolean h(float f, float f2) {
        if (this.f + f < 0.0f || this.h + f > this.f6752a || this.i + f2 > this.b || this.g + f2 < 0.0f) {
            return false;
        }
        return true;
    }

    public final void i(float f, float f2) {
        if (Float.compare(f / f2, this.c) == 0) {
            this.i = this.g + f2;
            this.h = (this.c * f2) + this.f;
            b((this.j - f) / 2.0f, (this.k - f2) / 2.0f);
        } else if (f > f2) {
            this.i = this.g + f2;
            this.h = (this.c * f2) + this.f;
            b((this.j - f) / 2.0f, (this.k - f2) / 2.0f);
        } else {
            this.h = this.f + f;
            this.i = (f / this.c) + this.g;
            b((this.j - f) / 2.0f, (this.k - f2) / 2.0f);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AutoRect{ mLeft=");
        sb.append(this.f);
        sb.append(", mTop=");
        sb.append(this.g);
        sb.append(", mRight=");
        sb.append(this.h);
        sb.append(", mBottom=");
        sb.append(this.i);
        sb.append(", mImgWidth=");
        sb.append(this.f6752a);
        sb.append(", mImgHeight=");
        sb.append(this.b);
        sb.append(", mCurMakeRatio=");
        sb.append(this.c);
        sb.append(", mPointX=");
        sb.append(this.d);
        sb.append(", mPointY=");
        sb.append(this.e);
        sb.append(", mWidth=");
        sb.append(this.j);
        sb.append(", mHeight=");
        sb.append(this.k);
        sb.append(", mLastStepAutoRect=");
        return ou8.a(sb, this.l, '}');
    }

    public lg1(float f, float f2, float f3) {
        this(0.0f, 0.0f, 0.0f, 0.0f, f, f2, f3);
    }

    public lg1(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.f6752a = f5;
        this.b = f6;
        float f8 = f3 - f;
        this.j = f8;
        float f9 = f4 - f2;
        this.k = f9;
        this.d = (f8 / 2.0f) + f;
        this.e = (f9 / 2.0f) + f2;
        this.c = f7;
        d(f, f2, f3, f4);
    }

    public lg1(RectF rectF, float f, float f2, float f3) {
        this.f6752a = f;
        this.b = f2;
        this.c = f3;
        if (rectF != null) {
            float f4 = rectF.right;
            float f5 = rectF.left;
            if (f4 - f5 != 0.0f) {
                float f6 = rectF.bottom;
                float f7 = rectF.top;
                if (f6 - f7 != 0.0f) {
                    float f8 = ((f5 + 1.0f) / 2.0f) * f;
                    float f9 = ((1.0f - f7) / 2.0f) * f2;
                    float f10 = ((f4 + 1.0f) / 2.0f) * f;
                    float f11 = ((1.0f - f6) / 2.0f) * f2;
                    c((f10 - f8) / (f11 - f9), f8, f9, f10, f11);
                    return;
                }
            }
        }
        float f12 = f / 2.0f;
        float f13 = f12 / f3;
        if (f13 > f2) {
            f13 = f12 / 2.0f;
            f12 = f13 * f3;
        }
        c(f3, 0.0f, 0.0f, f12, f13);
    }
}
