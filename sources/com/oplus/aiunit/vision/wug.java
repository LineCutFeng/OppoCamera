package com.oplus.aiunit.vision;

/* compiled from: PhotoSlotAnimPoseCalculator.kt */
/* loaded from: classes9.dex */
public final class wug {

    /* renamed from: a  reason: collision with root package name */
    public final float f11868a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public wug(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f11868a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wug)) {
            return false;
        }
        wug wug = (wug) obj;
        if (Float.compare(this.f11868a, wug.f11868a) == 0 && Float.compare(this.b, wug.b) == 0 && Float.compare(this.c, wug.c) == 0 && Float.compare(this.d, wug.d) == 0 && Float.compare(this.e, wug.e) == 0 && Float.compare(this.f, wug.f) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f11868a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoSlotAnimPose(fromScale=");
        sb.append(this.f11868a);
        sb.append(", toScale=");
        sb.append(this.b);
        sb.append(", fromPositionX=");
        sb.append(this.c);
        sb.append(", fromPositionY=");
        sb.append(this.d);
        sb.append(", toPositionX=");
        sb.append(this.e);
        sb.append(", toPositionY=");
        return tue.b(sb, this.f, ')');
    }
}
