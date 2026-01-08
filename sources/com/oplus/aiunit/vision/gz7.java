package com.oplus.aiunit.vision;

/* compiled from: FilterItem.kt */
/* loaded from: classes10.dex */
public final class gz7 {

    /* renamed from: a  reason: collision with root package name */
    public final float f4863a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final int f;
    public final int g;
    public int h;
    public final int i = -1;
    public final int j = -1;

    public gz7(float f, float f2, float f3, float f4, int i, int i2, int i3, int i4) {
        this.f4863a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gz7)) {
            return false;
        }
        gz7 gz7 = (gz7) obj;
        if (Float.compare(this.f4863a, gz7.f4863a) == 0 && Float.compare(this.b, gz7.b) == 0 && Float.compare(this.c, gz7.c) == 0 && Float.compare(this.d, gz7.d) == 0 && this.e == gz7.e && this.f == gz7.f && this.g == gz7.g && this.h == gz7.h && this.i == gz7.i && this.j == gz7.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + l65.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f4863a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilterItem(minValue=");
        sb.append(this.f4863a);
        sb.append(", maxValue=");
        sb.append(this.b);
        sb.append(", middleValue=");
        sb.append(this.c);
        sb.append(", currentValue=");
        sb.append(this.d);
        sb.append(", minProgress=");
        sb.append(this.e);
        sb.append(", maxProgress=");
        sb.append(this.f);
        sb.append(", middleProgress=");
        sb.append(this.g);
        sb.append(", currentProgress=");
        sb.append(this.h);
        sb.append(", viewId=");
        sb.append(this.i);
        sb.append(", textId=");
        return kj1.a(sb, this.j, ')');
    }
}
