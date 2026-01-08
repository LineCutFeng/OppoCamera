package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;

/* compiled from: HdrTransformProcessParameter.java */
/* loaded from: classes11.dex */
public final class kt9 extends nq1 {
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = 0;
    public int g = 0;
    public int h = 32857;
    public Bitmap i = null;
    public Bitmap j = null;
    public HardwareBuffer k = null;
    public HardwareBuffer l = null;
    public HardwareBuffer m = null;
    public final int n = 2;
    public int o = -1;
    public int p = 0;
    public float q = 0.0f;
    public int r = 0;
    public float s = 0.0f;
    public int[] t = null;
    public int[] u = null;
    public int v = 0;
    public float w = 1.0f;
    public float[] x = null;
    public float[] y = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    public kt9() {
        super(2);
    }

    public final int A() {
        return this.e;
    }

    public final int B() {
        return this.d;
    }

    public final int C() {
        return this.b;
    }

    public final int D() {
        return this.v;
    }

    public final float E() {
        return this.w;
    }

    public final int[] F() {
        return this.u;
    }

    public final int G() {
        return this.h;
    }

    public final int H() {
        return this.g;
    }

    public final int I() {
        return this.f;
    }

    public final float J() {
        return this.s;
    }

    public final void K(Bitmap bitmap) {
        this.i = bitmap;
    }

    public final void L(HardwareBuffer hardwareBuffer) {
        this.k = hardwareBuffer;
    }

    public final void M(Bitmap bitmap) {
        this.j = bitmap;
    }

    public final void N(HardwareBuffer hardwareBuffer) {
        this.l = hardwareBuffer;
    }

    public final void O(HardwareBuffer hardwareBuffer) {
        this.m = hardwareBuffer;
    }

    public final int m() {
        return this.o;
    }

    public final float[] n() {
        return this.y;
    }

    public final float o() {
        return this.q;
    }

    public final int p() {
        return this.r;
    }

    public final int[] q() {
        return this.t;
    }

    public final float[] r() {
        return this.x;
    }

    public final int s() {
        return this.n;
    }

    public final Bitmap t() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HdrTransformProcessParameter{mProcessType: ");
        sb.append(this.b);
        sb.append(", mInputTextureId: ");
        sb.append(this.c);
        sb.append(", mOutputTextureId: ");
        sb.append(this.d);
        sb.append(", mOutputSubTextureId: ");
        sb.append(this.e);
        sb.append(", mTextureWidth: ");
        sb.append(this.f);
        sb.append(", mTextureHeight: ");
        sb.append(this.g);
        sb.append(", mTextureFormat: 0x");
        sb.append(Integer.toHexString(this.h));
        sb.append(", mInSampleSize: ");
        sb.append(this.n);
        sb.append(", mInputBitmap: ");
        sb.append(this.i);
        sb.append(", mOutputBitmap: ");
        sb.append(this.j);
        sb.append(", mLuxIndex: ");
        sb.append(this.p);
        sb.append(", mFaceLumaRatio: ");
        sb.append(this.q);
        sb.append(", mFaceNum: ");
        sb.append(this.r);
        sb.append(", mZoomFactor: ");
        return tue.b(sb, this.s, '}');
    }

    public final HardwareBuffer u() {
        return this.k;
    }

    public final int v() {
        return this.c;
    }

    public final int w() {
        return this.p;
    }

    public final Bitmap x() {
        return this.j;
    }

    public final HardwareBuffer y() {
        return this.l;
    }

    public final HardwareBuffer z() {
        return this.m;
    }
}
