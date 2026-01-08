package com.oplus.aiunit.vision;

/* compiled from: CropRect.java */
/* loaded from: classes10.dex */
public final class uy4 {

    /* renamed from: a  reason: collision with root package name */
    public int f11025a;
    public int b;
    public int c;
    public int d;
    public int e = 0;

    public uy4(int i, int i2, int i3, int i4) {
        this.f11025a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CropRect{mX=");
        sb.append(this.f11025a);
        sb.append(", mY=");
        sb.append(this.b);
        sb.append(", mWidth=");
        sb.append(this.c);
        sb.append(", mHeight=");
        sb.append(this.d);
        sb.append(", mOffset=");
        return kj1.a(sb, this.e, '}');
    }
}
