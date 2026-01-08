package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: ScaleRotateDetector.java */
/* loaded from: classes9.dex */
public final class kdj {

    /* renamed from: a  reason: collision with root package name */
    public final a f6272a;
    public final b b;
    public int c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public final PointF i = new PointF();
    public final PointF j = new PointF();
    public final PointF k = new PointF();
    public final dzk l = new dzk(0.5f, 0.05f);
    public final dzk m = new dzk(0.5f, 0.05f);

    /* compiled from: ScaleRotateDetector.java */
    /* loaded from: classes9.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == 4) {
                kdj.this.c(2);
            }
        }
    }

    /* compiled from: ScaleRotateDetector.java */
    /* loaded from: classes9.dex */
    public interface b {
        boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj);

        boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj);

        boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj);
    }

    public kdj(b bVar) {
        this.f6272a = null;
        this.b = null;
        this.b = bVar;
        this.f6272a = new a(Looper.getMainLooper());
    }

    public final void a() {
        PointF pointF = this.k;
        float f = pointF.x;
        PointF pointF2 = this.j;
        this.h = (float) Math.atan2((double) (pointF.y - pointF2.y), (double) (f - pointF2.x));
    }

    public final void b() {
        PointF pointF = this.k;
        float f = pointF.x;
        PointF pointF2 = this.j;
        float f2 = f - pointF2.x;
        float f3 = pointF.y - pointF2.y;
        this.e = this.f;
        this.f = (float) Math.sqrt((double) ((f3 * f3) + (f2 * f2)));
    }

    public final boolean c(int i) {
        float f;
        float f2;
        boolean z;
        float f3;
        PointF pointF = this.i;
        dzk dzk = this.l;
        b bVar = this.b;
        dzk dzk2 = this.m;
        if (i != 1) {
            a aVar = this.f6272a;
            if (i != 2) {
                if (i == 3 && bVar != null) {
                    float f4 = pointF.x;
                    float f5 = pointF.y;
                    float f6 = this.f / this.d;
                    if (f6 < 0.01f) {
                        f3 = 0.01f;
                    } else {
                        f3 = f6;
                    }
                    float degrees = (float) Math.toDegrees((double) (this.h - this.g));
                    dzk.d = degrees;
                    dzk2.d = f3;
                    dzk.a();
                    dzk2.a();
                    boolean j = this.b.j(f4, f5, degrees, f4, f5, f3, this);
                    aVar.removeMessages(4);
                    return j;
                }
            } else if (bVar != null) {
                float f7 = pointF.x;
                float f8 = pointF.y;
                float f9 = this.f / this.d;
                if (f9 < 0.01f) {
                    f2 = 0.01f;
                } else {
                    f2 = f9;
                }
                float degrees2 = (float) Math.toDegrees((double) (this.h - this.g));
                dzk.d = degrees2;
                dzk2.d = f2;
                if (dzk.a() || dzk2.a()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean d = this.b.d(f7, f8, degrees2, f7, f8, f2, this);
                if (z) {
                    aVar.sendEmptyMessage(4);
                }
                return d;
            }
        } else if (bVar != null) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float f12 = this.f / this.d;
            if (f12 < 0.01f) {
                f = 0.01f;
            } else {
                f = f12;
            }
            float degrees3 = (float) Math.toDegrees((double) (this.h - this.g));
            dzk.d = degrees3;
            dzk.c = degrees3;
            dzk2.d = f;
            dzk2.c = f;
            return this.b.i(f10, f11, degrees3, f10, f11, f, this);
        }
        return false;
    }
}
