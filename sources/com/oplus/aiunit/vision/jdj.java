package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: ScaleRotateDetector.java */
/* loaded from: classes10.dex */
public final class jdj {

    /* renamed from: a  reason: collision with root package name */
    public final a f5850a;
    public final b b;
    public int c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final PointF h = new PointF();
    public final PointF i = new PointF();
    public final PointF j = new PointF();
    public final dzk k = new dzk(0.5f, 0.05f);
    public final dzk l = new dzk(0.5f, 0.05f);

    /* compiled from: ScaleRotateDetector.java */
    /* loaded from: classes10.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == 4) {
                jdj.this.c(2);
            }
        }
    }

    /* compiled from: ScaleRotateDetector.java */
    /* loaded from: classes10.dex */
    public interface b {
        boolean a(float f, float f2, jdj jdj);

        void b(jdj jdj);

        void c(jdj jdj);
    }

    public jdj(b bVar) {
        this.f5850a = null;
        this.b = null;
        this.b = bVar;
        this.f5850a = new a(Looper.getMainLooper());
    }

    public final void a() {
        PointF pointF = this.j;
        float f = pointF.x;
        PointF pointF2 = this.i;
        this.g = (float) Math.atan2((double) (pointF.y - pointF2.y), (double) (f - pointF2.x));
    }

    public final void b() {
        PointF pointF = this.j;
        float f = pointF.x;
        PointF pointF2 = this.i;
        float f2 = f - pointF2.x;
        float f3 = pointF.y - pointF2.y;
        this.e = (float) Math.sqrt((double) ((f3 * f3) + (f2 * f2)));
    }

    public final boolean c(int i) {
        PointF pointF = this.h;
        float f = 0.01f;
        boolean z = false;
        dzk dzk = this.k;
        b bVar = this.b;
        dzk dzk2 = this.l;
        if (i != 1) {
            a aVar = this.f5850a;
            if (i != 2) {
                if (i == 3 && bVar != null) {
                    float f2 = pointF.x;
                    float f3 = this.e / this.d;
                    if (f3 >= 0.01f) {
                        f = f3;
                    }
                    dzk.d = (float) Math.toDegrees((double) (this.g - this.f));
                    dzk2.d = f;
                    dzk.a();
                    dzk2.a();
                    bVar.b(this);
                    aVar.removeMessages(4);
                    return true;
                }
            } else if (bVar != null) {
                float f4 = pointF.x;
                float f5 = pointF.y;
                float f6 = this.e / this.d;
                if (f6 >= 0.01f) {
                    f = f6;
                }
                dzk.d = (float) Math.toDegrees((double) (this.g - this.f));
                dzk2.d = f;
                if (dzk.a() || dzk2.a()) {
                    z = true;
                }
                boolean a2 = bVar.a(f4, f5, this);
                if (z) {
                    aVar.sendEmptyMessage(4);
                }
                return a2;
            }
        } else if (bVar != null) {
            float f7 = pointF.x;
            float f8 = this.e / this.d;
            if (f8 >= 0.01f) {
                f = f8;
            }
            float degrees = (float) Math.toDegrees((double) (this.g - this.f));
            dzk.d = degrees;
            dzk.c = degrees;
            dzk2.d = f;
            dzk2.c = f;
            bVar.c(this);
            return true;
        }
        return false;
    }
}
