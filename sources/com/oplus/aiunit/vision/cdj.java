package com.oplus.aiunit.vision;

/* compiled from: OLiveEditUIConfig.kt */
/* loaded from: classes10.dex */
public final class cdj {

    /* renamed from: a  reason: collision with root package name */
    public final float f2741a;
    public final float b;

    public cdj(float f, float f2) {
        this.f2741a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cdj)) {
            return false;
        }
        cdj cdj = (cdj) obj;
        if (Float.compare(this.f2741a, cdj.f2741a) == 0 && Float.compare(this.b, cdj.b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f2741a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Scale(scaleX=");
        sb.append(this.f2741a);
        sb.append(", scaleY=");
        return tue.b(sb, this.b, ')');
    }
}
