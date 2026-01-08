package com.oplus.aiunit.vision;

import java.util.Arrays;

/* compiled from: CameraBackBlurParams.java */
/* loaded from: classes11.dex */
public final class mx2 {
    public int A;
    public int[] B;
    public int[][] C;
    public int[][] D;
    public int[][] E;

    /* renamed from: a  reason: collision with root package name */
    public int f7364a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float y;
    public float z;

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraBackBlurParams{sceneMode=");
        sb.append(this.f7364a);
        sb.append(", cameraId=");
        sb.append(this.b);
        sb.append(", objectDistance=");
        sb.append(this.c);
        sb.append(", evRef=");
        sb.append(this.d);
        sb.append(", evMin=");
        sb.append(this.e);
        sb.append(", deviceId=0, foregroundBlurScale=");
        sb.append(this.f);
        sb.append(", shineThres=");
        sb.append(this.g);
        sb.append(", shineLevel=");
        sb.append(this.h);
        sb.append(", spotSharpenAmount=");
        sb.append(this.i);
        sb.append(", spotSharpenRadius=");
        sb.append(this.j);
        sb.append(", refocusMode=");
        sb.append(this.k);
        sb.append(", lightSpotStrength=");
        sb.append(this.l);
        sb.append(", triggerLightSpotBright=");
        sb.append(this.m);
        sb.append(", masterType=");
        sb.append(this.n);
        sb.append(", cameraRoll=");
        sb.append(this.o);
        sb.append(", isBigFaceEnable=");
        sb.append(this.p);
        sb.append(", isPetsEnable=");
        sb.append(this.q);
        sb.append(", isMultisemsegEnable=");
        sb.append(this.r);
        sb.append(", curveVal=");
        sb.append(this.s);
        sb.append(", fAperture=");
        sb.append(this.t);
        sb.append(", oplusBokehVersion=");
        sb.append(this.u);
        sb.append(", isoValue=");
        sb.append(this.v);
        sb.append(", zoomRatio=");
        sb.append(this.w);
        sb.append(", focusRoiType=");
        sb.append(this.x);
        sb.append(", shutter=");
        sb.append(this.y);
        sb.append(", aecLuxIdx=");
        sb.append(this.z);
        sb.append(", faceCount=");
        sb.append(this.A);
        sb.append(", faceAngles=");
        dl2.b(this.B, sb, ", keyPointX=");
        sb.append(Arrays.toString(this.C));
        sb.append(", keyPointY=");
        sb.append(Arrays.toString(this.D));
        sb.append(", keyInter=");
        sb.append(Arrays.toString(this.E));
        sb.append('}');
        return sb.toString();
    }
}
