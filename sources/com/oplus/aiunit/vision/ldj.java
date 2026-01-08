package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScaleRotateDetector.kt */
/* loaded from: classes8.dex */
public final class ldj {

    /* renamed from: a  reason: collision with root package name */
    public final a f6721a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public final PointF m = new PointF();
    public final PointF n = new PointF();
    public final PointF o = new PointF();
    public final fzk p = new fzk();
    public final fzk q = new fzk();

    /* compiled from: ScaleRotateDetector.kt */
    /* loaded from: classes8.dex */
    public interface a {
        boolean c(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6);

        boolean d(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6);

        boolean e(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6);
    }

    public ldj(Context context, a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f6721a = aVar;
        new Handler(Looper.getMainLooper());
    }

    public final void a() {
        PointF pointF = this.o;
        float f = pointF.x;
        PointF pointF2 = this.n;
        float f2 = f - pointF2.x;
        float f3 = pointF.y - pointF2.y;
        this.g = this.h;
        this.h = (float) Math.sqrt((double) ((f3 * f3) + (f2 * f2)));
    }

    public final void b(int i) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        PointF pointF = this.m;
        PointF pointF2 = this.n;
        float f13 = 0.01f;
        fzk fzk = this.p;
        fzk fzk2 = this.q;
        if (i == 1) {
            if (this.d) {
                f2 = pointF.x;
                f = pointF.y;
            } else {
                f2 = pointF2.x;
                f = pointF2.y;
            }
            if (this.e) {
                f4 = pointF.x;
                f3 = pointF.y;
            } else {
                f4 = pointF2.x;
                f3 = pointF2.y;
            }
            float f14 = this.h / this.f;
            if (f14 >= 0.01f) {
                f13 = f14;
            }
            float f15 = (float) ((((double) (this.k - this.i)) * 180.0d) / 3.141592653589793d);
            fzk.b = f15;
            fzk.f4353a = f15;
            fzk2.b = f13;
            fzk2.f4353a = f13;
            a aVar = this.f6721a;
            if (this.b) {
                f15 = fzk.f4353a;
            }
            aVar.e(f4, f3, f13, this, f2, f, f15);
        } else if (i == 2) {
            if (this.d) {
                f6 = pointF.x;
                f5 = pointF.y;
            } else {
                f6 = pointF2.x;
                f5 = pointF2.y;
            }
            if (this.e) {
                f8 = pointF.x;
                f7 = pointF.y;
            } else {
                f8 = pointF2.x;
                f7 = pointF2.y;
            }
            float f16 = this.h / this.f;
            if (f16 >= 0.01f) {
                f13 = f16;
            }
            float f17 = (float) ((((double) (this.k - this.i)) * 180.0d) / 3.141592653589793d);
            fzk.b = f17;
            fzk2.b = f13;
            if (!fzk.a()) {
                fzk2.a();
            }
            a aVar2 = this.f6721a;
            if (this.c) {
                f13 = fzk2.f4353a;
            }
            if (this.b) {
                f17 = fzk.f4353a;
            }
            aVar2.d(f8, f7, f13, this, f6, f5, f17);
        } else if (i == 3) {
            if (this.d) {
                f10 = pointF.x;
                f9 = pointF.y;
            } else {
                f10 = pointF2.x;
                f9 = pointF2.y;
            }
            if (this.e) {
                f12 = pointF.x;
                f11 = pointF.y;
            } else {
                f12 = pointF2.x;
                f11 = pointF2.y;
            }
            float f18 = this.h / this.f;
            if (f18 >= 0.01f) {
                f13 = f18;
            }
            float f19 = (float) ((((double) (this.k - this.i)) * 180.0d) / 3.141592653589793d);
            fzk.b = f19;
            fzk2.b = f13;
            fzk.a();
            fzk2.a();
            a aVar3 = this.f6721a;
            if (this.c) {
                f13 = fzk2.f4353a;
            }
            if (this.b) {
                f19 = fzk.f4353a;
            }
            aVar3.c(f12, f11, f13, this, f10, f9, f19);
        }
    }
}
