package com.oplus.aiunit.vision;

import java.util.Arrays;

/* compiled from: HdrTransformProcessParameter.java */
/* loaded from: classes11.dex */
public final class jt9 extends kt1 {
    public float c;
    public int d;
    public int e;
    public int f;
    public float g;
    public int h;
    public float i;
    public int j;
    public int k;
    public int l;
    public float m;
    public int n;
    public int[] o;
    public int[] p;
    public float[] q;
    public int r;
    public float[] s;

    public final int a() {
        return this.e;
    }

    public final float[] b() {
        return this.q;
    }

    public final float c() {
        return this.g;
    }

    public final int d() {
        return this.h;
    }

    public final int e() {
        return this.j;
    }

    public final int[] f() {
        return this.o;
    }

    public final float[] g() {
        return this.s;
    }

    public final int h() {
        return this.r;
    }

    public final int i() {
        return this.n;
    }

    public final int j() {
        return this.f;
    }

    public final int k() {
        return this.k;
    }

    public final int l() {
        return this.l;
    }

    public final float m() {
        return this.m;
    }

    public final int[] n() {
        return this.p;
    }

    public final int o() {
        return this.d;
    }

    public final float p() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HdrTransformProcessParameter{version=");
        sb.append(this.c);
        sb.append(", tmcMode=");
        sb.append(this.d);
        sb.append(", cameraMode=");
        sb.append(this.e);
        sb.append(", luxIndex=");
        sb.append(this.f);
        sb.append(", faceLumaRatio=");
        sb.append(this.g);
        sb.append(", faceNum=");
        sb.append(this.h);
        sb.append(", zoomFactor=");
        sb.append(this.i);
        sb.append(", gammaEnable=");
        sb.append(this.j);
        sb.append(", sharpenEnable=");
        sb.append(this.k);
        sb.append(", sharpenRadius=");
        sb.append(this.l);
        sb.append(", sharpenSigma=");
        sb.append(this.m);
        sb.append(", lutEnable=");
        sb.append(this.n);
        sb.append(", hlgGammaTable=");
        dl2.b(this.o, sb, ", srgbGammaTable=");
        dl2.b(this.p, sb, ", ccmData=");
        zd8.a(this.q, sb, ", lightUpEnable=");
        sb.append(this.r);
        sb.append(", imageCoeff=");
        sb.append(Arrays.toString(this.s));
        sb.append('}');
        return sb.toString();
    }
}
