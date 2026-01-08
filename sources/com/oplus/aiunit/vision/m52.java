package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.gallery.basebiz.R$color;

/* compiled from: BitmapScreenNail.java */
/* loaded from: classes10.dex */
public class m52 implements egj {
    public static final int k;

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f7046a;
    public q52 b;
    public dsa c;
    public int d;
    public int e;
    public int f;
    public long g = -1;
    public final boolean h = true;
    public final Resources i = zt4.f13129a.getResources();
    public final boolean j;

    static {
        float f;
        if (ValueAnimator.areAnimatorsEnabled()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        k = (int) (f * 180.0f);
        m6m.e(m6m.b());
    }

    public m52(dsa dsa, boolean z) {
        this.j = true;
        this.e = dsa.f();
        this.f = dsa.e();
        Bitmap bitmap = dsa.f;
        this.f7046a = bitmap;
        if (bitmap == null) {
            kg8.o("BitmapScreenNail", "bitmap is null !", null);
        }
        this.c = dsa;
        this.j = z;
        f(0);
    }

    @Override // com.oplus.aiunit.vision.egj
    public void a(uf8 uf8, int i, int i2, int i3, int i4) {
        if (this.c == null) {
            if (this.g == -1) {
                this.g = -2;
            }
            if (this.h) {
                uf8.L((float) i, (float) i2, (float) i3, (float) i4, this.d);
                return;
            }
            return;
        }
        if (this.b == null) {
            q52 q52 = new q52(this.f7046a);
            this.b = q52;
            dsa dsa = this.c;
            if (q52.u()) {
                q52.t();
            }
            q52.I = dsa;
            this.b.v = this.j;
        }
        if (this.g == -2) {
            if (!this.h) {
                this.g = -3;
            } else {
                this.g = t28.f10190a;
            }
        }
        if (!e()) {
            this.b.l(uf8, i, i2, i3, i4);
        } else if (this.h) {
            q52 q522 = this.b;
            int i5 = this.d;
            float d = d();
            if (q522.c != null) {
                u18.a(uf8, q522);
            }
            uf8.D(q522, i5, d, i, i2, i3, i4);
        } else {
            this.b.l(uf8, i, i2, i3, i4);
        }
    }

    @Override // com.oplus.aiunit.vision.egj
    public void b(uf8 uf8, RectF rectF, RectF rectF2) {
        if (this.c != null) {
            if (this.b == null) {
                q52 q52 = new q52(this.f7046a);
                this.b = q52;
                dsa dsa = this.c;
                if (q52.u()) {
                    q52.t();
                }
                q52.I = dsa;
                this.b.v = this.j;
            }
            this.b.m(uf8, rectF, rectF2);
        } else if (this.h) {
            uf8.L(rectF2.left, rectF2.top, rectF2.width(), rectF2.height(), this.d);
        }
    }

    public final float d() {
        return ((Float) tgc.f(Float.valueOf(1.0f - (((float) (t28.f10190a - this.g)) / ((float) k))), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
    }

    public final boolean e() {
        if (this.g < 0) {
            return false;
        }
        if (t28.f10190a - this.g < ((long) k)) {
            return true;
        }
        this.g = -3;
        return false;
    }

    public final void f(int i) {
        Resources resources = this.i;
        if (i == 0) {
            this.d = resources.getColor(R$color.base_reverse_placeholder_color, null);
        } else if (i != 1) {
            this.d = resources.getColor(R$color.base_placeholder_color, null);
        } else {
            this.d = resources.getColor(R$color.base_placeholder_color, null);
        }
    }

    @Override // com.oplus.aiunit.vision.egj
    public final Bitmap getBitmap() {
        return this.f7046a;
    }

    @Override // com.oplus.aiunit.vision.egj
    public final int getHeight() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.egj
    public final int getWidth() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.egj
    public void recycle() {
        q52 q52 = this.b;
        if (q52 != null) {
            q52.o();
            this.b = null;
        }
        Bitmap bitmap = this.f7046a;
        if (bitmap != null) {
            w42.g(bitmap);
            this.f7046a = null;
        }
        dsa dsa = this.c;
        if (dsa != null) {
            dsa.h();
            this.c = null;
        }
    }

    @Override // com.oplus.aiunit.vision.egj
    public void c() {
    }
}
